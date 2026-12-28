package com.toolshop.utilities.testdata;


import com.toolshop.utilities.config.ConfigReader;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Loads automated test cases from the API test workbook and resolves their placeholders.
 *
 * <p>The workbook is read once per JVM run and cached. Only rows whose Automation column is
 * {@code Yes} are loaded. Columns are located by header name, so column order in the sheet
 * does not matter.
 *
 * <p>The workbook path is read from the {@code api.testdata.path} key in
 * {@code config.properties}.
 *
 * <p>Usage:
 * <pre>{@code
 * List<TestCaseRow> rows = ExcelTestCases.forParameterGroup("REG_POSITIVE");
 * String body = ExcelTestCases.resolve(rows.get(0).requestBodyOrParams());
 * }</pre>
 */
public final class UiExcelTestCases {

    /** Header of the Test Case ID column. */
    private static final String COL_TC_ID = "Test Case ID";

    /** Header of the Scenario ID column. */
    private static final String COL_SCENARIO_ID = "Scenario ID";

    /** Header of the Operation ID column. */
    private static final String COL_OPERATION_ID = "Operation ID";

    /** Header of the Test Case Title column. */
    private static final String COL_TITLE = "Test Case Title";


    /** Header of the request body or query parameters column. */
    private static final String COL_TEST_DATA = "Test Data";


    /** Header of the parameter group column. */
    private static final String COL_PARAM_GROUP = "Parameter Group";

    /** Header of the automation flag column. */
    private static final String COL_AUTOMATION = "Automation";
    private static final String COL_STATUS = "Status";

    /** Name of the worksheet that holds the test cases. */
    private static final String SHEET = ConfigReader.get("excel.sheet.cases");

    private static final Pattern LENGTH_TOKEN = Pattern.compile("<len:(\\d+)>");
    private static final Pattern DATE_TOKEN   = Pattern.compile("<today((?:[+-]\\d+[ymd])+)>");
    private static final Pattern DATE_PART    = Pattern.compile("([+-])(\\d+)([ymd])");

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    // Symbols avoid ':' and ';' because the test splits Test Data on those characters
    private static final String SYMBOLS = "!@#$%^&*";
    private static final Pattern PASSWORD_TOKEN = Pattern.compile("<pwd:(\\d+)>");
    private static final SecureRandom RANDOM = new SecureRandom();

    /**
     * All automated rows, loaded on first use and reused for the rest of the JVM run.
     * Null until the workbook has been read.
     */
    private static List<UiTestCaseRow> cache;

    /** Not instantiable; this class only has static members. */
    private UiExcelTestCases() {
    }

    /**
     * Returns all automated rows that belong to the given parameter group.
     *
     * <p>The first call reads the workbook. Later calls filter the cached rows. Group names
     * are matched ignoring case. The returned list is unmodifiable.
     *
     * @param group the parameter group name, e.g. {@code REG_POSITIVE}
     * @return the matching rows in sheet order; empty if the group has no automated rows
     * @throws UncheckedIOException  if the workbook cannot be opened or read
     * @throws IllegalStateException if a required column header is missing
     */
    public static synchronized List<UiTestCaseRow> forParameterGroup( String group) {
        if (cache == null) cache = readAutomated(Path.of(ConfigReader.get("ui.testdata.path")));
        return cache.stream()
                .filter(r -> r.parameterGroup().equalsIgnoreCase(group))
                .toList();
    }

    /**
     * Reads every row marked for automation from the Test Cases sheet.
     *
     * <p>Rows are skipped when the Test Case ID is blank, or when the Automation cell is not
     * {@code Yes} (case-insensitive). A blank Expected Status becomes {@code 0}. A value such as
     * {@code 201.0} is truncated to {@code 201}.
     *
     * @param file the workbook file to read; opened read-only
     * @return the automated rows in sheet order
     * @throws UncheckedIOException  if the workbook cannot be opened or read
     * @throws IllegalStateException if a required column header is missing
     * @throws NumberFormatException if an Expected Status value is not numeric (e.g. {@code N/A})
     */
    private static List<UiTestCaseRow> readAutomated(Path file) {
        try (Workbook wb = WorkbookFactory.create(file.toFile(), null, true)) {
            Sheet sheet = wb.getSheet(SHEET);
            DataFormatter fmt = new DataFormatter();

            Map<String, Integer> col = new HashMap<>();
            for (Cell h : sheet.getRow(0)) col.put(h.getStringCellValue().trim(), h.getColumnIndex());

            List<UiTestCaseRow> rows = new ArrayList<>();
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                String tcId = get(fmt, row, col, COL_TC_ID);
                if (tcId.isBlank()) continue;

                // Only rows marked for automation (assumes "Yes"; adjust to your values)
                if (!"Yes".equalsIgnoreCase(get(fmt, row, col, COL_AUTOMATION))) continue;


                rows.add(new UiTestCaseRow(
                        tcId,
                        get(fmt, row, col, COL_SCENARIO_ID),
                        get(fmt, row, col, COL_TITLE),
                        get(fmt, row, col, COL_TEST_DATA),
                        get(fmt, row, col, COL_PARAM_GROUP)));
            }
            return rows;
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read test data workbook", e);
        }
    }

    /**
     * Returns the trimmed display text of a cell, located by its column header.
     *
     * <p>Empty cells return an empty string.
     *
     * @param fmt  the formatter that converts the cell to text
     * @param row  the row to read from
     * @param col  the map from header name to column index
     * @param name the header name of the column to read
     * @return the cell text without leading or trailing whitespace
     * @throws IllegalStateException if the header is not present in {@code col}
     */
    private static String get(DataFormatter fmt, Row row, Map<String, Integer> col, String name) {
        Integer idx = col.get(name);
        if (idx == null) throw new IllegalStateException("Missing column: " + name);
        return fmt.formatCellValue(row.getCell(idx)).trim();
    }

    /**
     * Replaces all runtime placeholders in a request body or parameter string.
     *
     * <p>Supported placeholders, applied in this order:
     * <ul>
     *   <li>{@code {timestamp}}: the current time in milliseconds.</li>
     *   <li>{@code {password}}: a newly generated password that meets common policy rules.</li>
     *   <li>{@code <today...>}: a date relative to today, formatted as {@code yyyy-MM-dd}.
     *       Offsets use {@code y}, {@code m} or {@code d}, for example {@code <today-18y+1d>}.</li>
     *   <li>{@code <len:N>}: a string of exactly {@code N} letters {@code a}.</li>
     * </ul>
     *
     * <p>The input is not modified. Each call computes fresh values.
     *
     * @param template the text containing placeholders; may be {@code null} or blank
     * @return the resolved text, or an empty string if the input is {@code null} or blank
     */
    public static String resolve(String template) {
        if (template == null || template.isBlank()) {
            return "";
        }

        String result = template
                .replace("{timestamp}", String.valueOf(System.currentTimeMillis()))
                .replace("{password}", generatePassword());

        result = resolveDateTokens(result);
        result = resolveLengthTokens(result);
        result = resolvePasswordTokens(result);
        return result;
    }

    /**
     * Generates a password that satisfies common policy rules (upper, lower, digit, symbol)
     * and is unlikely to appear in a breach list.
     *
     * @return a new random password
     */
    private static String generatePassword() {
        return "Aa1!" + UUID.randomUUID();
    }

    /**
     * Replaces each {@code <today...>} token with a date relative to today.
     *
     * @param text the text to process
     * @return the text with every date token replaced by a {@code yyyy-MM-dd} date
     */
    private static String resolveDateTokens(String text) {
        Matcher tokens = DATE_TOKEN.matcher(text);
        StringBuilder sb = new StringBuilder();
        while (tokens.find()) {
            LocalDate date = LocalDate.now();
            Matcher parts = DATE_PART.matcher(tokens.group(1));
            while (parts.find()) {
                int amount = Integer.parseInt(parts.group(2));
                if (parts.group(1).equals("-")) {
                    amount = -amount;
                }
                date = switch (parts.group(3)) {
                    case "y" -> date.plusYears(amount);
                    case "m" -> date.plusMonths(amount);
                    default  -> date.plusDays(amount);
                };
            }
            tokens.appendReplacement(sb, Matcher.quoteReplacement(date.toString()));
        }
        tokens.appendTail(sb);
        return sb.toString();
    }

    /**
     * Replaces each {@code <len:N>} token with a string of N letters {@code a}.
     *
     * @param text the text to process
     * @return the text with every length token replaced
     */
    private static String resolveLengthTokens(String text) {
        Matcher m = LENGTH_TOKEN.matcher(text);
        StringBuilder sb = new StringBuilder();
        while (m.find()) {
            int length = Integer.parseInt(m.group(1));
            m.appendReplacement(sb, Matcher.quoteReplacement("a".repeat(length)));
        }
        m.appendTail(sb);
        return sb.toString();
    }

    /**
     * Generates a random password of the given length that contains at least one
     * uppercase letter, one lowercase letter, one digit, and one symbol.
     *
     * @param length the required length; must be at least 4
     * @return a new random password
     */
    static String generatePassword(int length) {
        if (length < 4) {
            throw new IllegalArgumentException("Password length must be at least 4, was " + length);
        }
        String all = UPPER + LOWER + DIGITS + SYMBOLS;

        List<Character> chars = new ArrayList<>();
        chars.add(pick(UPPER));
        chars.add(pick(LOWER));
        chars.add(pick(DIGITS));
        chars.add(pick(SYMBOLS));
        for (int i = 4; i < length; i++) {
            chars.add(pick(all));
        }
        Collections.shuffle(chars, RANDOM);

        StringBuilder sb = new StringBuilder(length);
        chars.forEach(sb::append);
        return sb.toString();
    }

    private static char pick(String set) {
        return set.charAt(RANDOM.nextInt(set.length()));
    }

    /**
     * Replaces each {@code <pwd:N>} token with a generated password of N characters.
     *
     * @param text the text to process
     * @return the text with every password token replaced
     */
    private static String resolvePasswordTokens(String text) {
        Matcher m = PASSWORD_TOKEN.matcher(text);
        StringBuilder sb = new StringBuilder();
        while (m.find()) {
            int length = Integer.parseInt(m.group(1));
            m.appendReplacement(sb, Matcher.quoteReplacement(generatePassword(length)));
        }
        m.appendTail(sb);
        return sb.toString();
    }

    /**
     * Writes a status value into the Status column of the row that matches the test case ID.
     *
     * <p>The workbook is read into memory, the cell is updated, and the file is written back
     * only after serialization succeeds. Synchronized so parallel tests do not write at once.
     *
     * @param tc     the test case being executed; its Test Case ID selects the row
     * @param status the status to write, for example {@code PASSED} or {@code FAILED}
     * @throws UncheckedIOException  if the workbook cannot be read or written, for example because it is open in Excel
     * @throws IllegalStateException if the test case or the Status column is not found
     */
    public static synchronized void writeStatus(UiTestCaseRow tc, String status) {
        Path source = Path.of(ConfigReader.get("ui.testdata.path"));
        Path target = Path.of(ConfigReader.get("ui.results.path"));

        try {
            if (!Files.exists(target)) {
                Files.createDirectories(target.getParent());
                Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
                //System.out.println("Created results file from master: " + target);
            }

            byte[] original = Files.readAllBytes(target);
            byte[] updated;

            try (Workbook wb = WorkbookFactory.create(new ByteArrayInputStream(original))) {
                Sheet sheet = wb.getSheet(SHEET);
                DataFormatter fmt = new DataFormatter();

                Map<String, Integer> col = new HashMap<>();
                for (Cell h : sheet.getRow(0)) {
                    col.put(h.getStringCellValue().trim(), h.getColumnIndex());
                }
                if (!col.containsKey(COL_TC_ID)) throw new IllegalStateException("Missing column: " + COL_TC_ID);
                if (!col.containsKey(COL_STATUS)) throw new IllegalStateException("Missing column: " + COL_STATUS);

                Row targetRow = null;
                for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                    Row row = sheet.getRow(i);
                    if (row != null && get(fmt, row, col, COL_TC_ID).equals(tc.tcId())) {
                        targetRow = row;
                        break;
                    }
                }
                if (targetRow == null) {
                    throw new IllegalStateException("Test case not found in workbook: " + tc.tcId());
                }

                targetRow.getCell(col.get(COL_STATUS), Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
                        .setCellValue(status);

                ByteArrayOutputStream buffer = new ByteArrayOutputStream();
                wb.write(buffer);
                updated = buffer.toByteArray();
            }

            // Only touch the file on disk after the workbook has been fully serialized
            Files.write(target, updated);
            System.out.println("Writing " + tc.tcId() + " -> " + status
                    + " to " + target.toAbsolutePath());
        } catch (IOException e) {
                throw new UncheckedIOException(
                    "Cannot write status to " + source + ". Is the file open in Excel?", e);
        }
    }

}
