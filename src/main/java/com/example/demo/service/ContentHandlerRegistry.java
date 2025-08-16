package com.example.demo.service;

import com.example.demo.model.BaseContent;
import com.example.demo.service.repo.ProductContentHandler;
import com.example.demo.service.repo.UserContentHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ContentHandlerRegistry {
    private final Map<String, ContentHandler<? extends BaseContent>> handlerMap = new HashMap<>();

    @Autowired
    public ContentHandlerRegistry(List<ContentHandler<? extends BaseContent>> handlers) {
        // ánh xạ type -> handler
        handlerMap.put("U01", getHandlerByType(handlers, UserContentHandler.class));
        handlerMap.put("P01", getHandlerByType(handlers, ProductContentHandler.class));
    }

    @SuppressWarnings("unchecked")
    private <T extends BaseContent> ContentHandler<T> getHandlerByType(
            List<ContentHandler<? extends BaseContent>> handlers,
            Class<? extends ContentHandler> clazz) {
        return (ContentHandler<T>) handlers.stream()
                .filter(clazz::isInstance)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Handler not found: " + clazz));
    }

    @SuppressWarnings("unchecked")
    public <T extends BaseContent> ContentHandler<T> getHandler(String type) {
        return (ContentHandler<T>) handlerMap.get(type);
    }
}
