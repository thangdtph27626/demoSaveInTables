package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = UserContent.class, name = "user"),
        @JsonSubTypes.Type(value = ProductContent.class, name = "product"),
        @JsonSubTypes.Type(value = OrderContent.class, name = "order")
})
public abstract  class BaseContent {
}
