package com.toolshop.api.models.response.category;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * The tree response has the same shape as CategoryResponse at every level,
 * so it only adds a name for the tree endpoint's response type.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CategoryTreeResponse extends CategoryResponse {
}