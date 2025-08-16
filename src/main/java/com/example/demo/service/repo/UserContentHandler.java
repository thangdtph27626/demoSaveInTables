package com.example.demo.service.repo;

import com.example.demo.model.UserContent;
import com.example.demo.service.ContentHandler;
import org.springframework.stereotype.Service;

@Service
public class UserContentHandler implements ContentHandler<UserContent> {

    @Override
    public void save(String id, UserContent content) {
        System.out.println("UserContent: " + content.getUser());
    }

    @Override
    public UserContent get(String id) {
        return new UserContent();
    }

}