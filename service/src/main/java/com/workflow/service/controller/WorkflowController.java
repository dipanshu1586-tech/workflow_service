package com.workflow.service.controller;

import com.workflow.service.model.DocumentMetadata;
import com.workflow.service.services.ResultStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("api/v1/workflow")
public class WorkflowController {

    @Autowired
    ResultStorageService resultStorageService;

    @PostMapping(value = "/documents")
    public ResponseEntity<DocumentMetadata> receiveDocumentMetadata(@RequestBody DocumentMetadata doc) {
        resultStorageService.saveData(doc);
        System.out.println("Received metadata: " + doc);
        return ResponseEntity.ok(doc);
    }
}
