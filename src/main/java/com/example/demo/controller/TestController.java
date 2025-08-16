package com.example.demo.controller;

import com.example.demo.model.BaseContent;
import com.example.demo.model.DataWrapper;
import com.example.demo.service.DataWrapperService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/test")
public class TestController {

    private static final Logger log = LoggerFactory.getLogger(TestController.class);

    @Autowired
    private DataWrapperService serviceRegistry;

    @PostMapping("/save")
    public ResponseEntity<String> saveData(@RequestBody List<DataWrapper> dataList) {
        serviceRegistry.saveAll(dataList);

        return ResponseEntity.ok("Data saved successfully");
    }

    // [
    //  {
    //    "id": "P01",
    //    "content": {
    //      "type": "product",
    //      "product": "Laptop"
    //    }
    //  }
    //]
    @GetMapping("")
    public ResponseEntity<List<DataWrapper>> getData() {
        List<DataWrapper> result = serviceRegistry.getAll();
        return ResponseEntity.ok(result);
    }

}
