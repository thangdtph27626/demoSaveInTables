package com.example.demo.service;

import com.example.demo.model.BaseContent;
import com.example.demo.model.BaseRes;
import com.example.demo.model.DataWrapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class DataWrapperService {
    private final ContentHandlerRegistry registry;

    public DataWrapperService(ContentHandlerRegistry registry) {
        this.registry = registry;
    }

    // Save List
    public void saveAll(List<DataWrapper> dataList) {
        for (DataWrapper wrapper : dataList) {
            String type = wrapper.getId(); // ví dụ "U01", "P01"
            ContentHandler<BaseContent> handler = registry.getHandler(type);
            handler.save(wrapper.getId(), wrapper.getContent());
        }
    }

    // Get List
    public List<DataWrapper> getAll() {
        List<BaseRes> ids = Arrays.asList(
                new BaseRes("U01", "user"),
                new BaseRes("P01", "user"),
                new BaseRes("OM", "user")
        );
        List<DataWrapper> result = new ArrayList<>();
        for (BaseRes id : ids) {
            ContentHandler<BaseContent> handler = registry.getHandler(id.getId());
            BaseContent content;

            if (handler != null) {
                content = handler.get(id.getId());
            } else {
                content = null;
            }
            DataWrapper wrapper = new DataWrapper();
            wrapper.setId(id.getId());
            wrapper.setContent(content);
            result.add(wrapper);
        }
        return result;
    }
}
