package com.workflow.service.mapper;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.workflow.service.entity.LabResultEntity;
import com.workflow.service.model.OrderDetailsRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel="spring")
public interface DocumentMapper {

    @Mapping(source = "requestId", target = "requestId")
    @Mapping(source = "subRequestId", target = "subRequestId")
    LabResultEntity toLabResult(OrderDetailsRequest orderDetailsRequest);
}
