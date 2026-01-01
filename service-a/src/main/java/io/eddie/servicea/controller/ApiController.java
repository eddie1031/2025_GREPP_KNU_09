package io.eddie.servicea.controller;

import io.eddie.servicea.dto.ServiceType;
import io.eddie.servicea.service.TestService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
public class ApiController {

    private final TestService testService;

    @GetMapping("/call1")
    public String call1(
            @RequestParam(defaultValue = "0") Long latency
    ) {
        return testService.call(latency, ServiceType.B);
    }

    @GetMapping("/call2")
    public String call2(
            @RequestParam(defaultValue = "0") Long latency
    ) {
        return testService.call(latency, ServiceType.C);
    }


}
