package com.example.consuming_rest;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// any properties not bound to this type should be ignored
// @JsonProperty -> if we have some property whose name does not watch with json doc
@JsonIgnoreProperties(ignoreUnknown = true)
public record Quote(String type, Value value) { }