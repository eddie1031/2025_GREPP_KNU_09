package io.eddie.serviceb.service;

import io.eddie.serviceb.clients.ServiceCClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class TestServiceImpl implements TestService {

    private final ServiceCClient serviceCClient;

    @Override
    public String call(Long latency) {

        try {

            log.info("Business Logic called!");

            Thread.sleep(latency);

            String result = serviceCClient.call1(latency);

            log.info("Other Service called and returned value = {}", result);

            log.info("Business Logic complete!");

            return "success value = " + result;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

}
