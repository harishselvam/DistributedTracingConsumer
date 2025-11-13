package com.distributed.tracing.DistributedTracingConsumer.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ConsumerService {

    public String returnName() {
        log.info("Request reached to service layer");
        return "Harish";
    }
}
