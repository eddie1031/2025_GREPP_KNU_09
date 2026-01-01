package io.eddie.servicec.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class TestServiceImpl implements TestService {

    @Override
    public String call(Long latency) {

        try {

            log.info("Business Logic called!");

            Thread.sleep(latency);

            log.info("Business Logic complete!");

            return "success value service-c";

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

}
