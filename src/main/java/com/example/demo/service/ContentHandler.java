package com.example.demo.service;

import com.example.demo.model.BaseContent;

public interface ContentHandler<T extends BaseContent> {
    void save(String id, T content);
    T get(String id);
}