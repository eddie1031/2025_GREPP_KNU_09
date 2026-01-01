package io.eddie.servicea.service;

import io.eddie.servicea.dto.ServiceType;

public interface TestService {
    String call(Long latency, ServiceType serviceType);
}
