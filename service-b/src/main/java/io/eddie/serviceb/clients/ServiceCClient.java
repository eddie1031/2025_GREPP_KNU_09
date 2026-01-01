package io.eddie.serviceb.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "service-c")
public interface ServiceCClient {

    @GetMapping("/call1")
    String call1(@RequestParam Long latency);

}
