package com.workflow.service.services;

import com.workflow.service.entity.LabResultEntity;
import com.workflow.service.mapper.DocumentMapper;
import com.workflow.service.model.DocumentMetadata;
import com.workflow.service.repository.LabResultRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ResultStorageService {

    private final LabResultRepository labResultRepository;
    private final DocumentMapper documentMapper;

    public void saveData(DocumentMetadata doc){
        LabResultEntity result = documentMapper.toLabResult(doc.getOrderDetails());
        labResultRepository.save(result);
    }
}
