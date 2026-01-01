package io.eddie.servicea.service;

import io.eddie.servicea.clients.ServiceBClient;
import io.eddie.servicea.clients.ServiceCClient;
import io.eddie.servicea.dto.ServiceType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class TestServiceImpl implements TestService {

    private final ServiceBClient serviceBClient;
    private final ServiceCClient serviceCClient;

    @Override
    public String call(Long latency, ServiceType serviceType) {

        try {

            log.info("Business Logic called!");

            Thread.sleep(latency);

            String result = switch (serviceType) {
                case B -> serviceBClient.call1(latency);
                case C -> serviceCClient.call1(latency);
            };

            log.info("Other Service called and returned value = {}", result);

            log.info("Business Logic complete!");

            return "success value = " + result;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

}
