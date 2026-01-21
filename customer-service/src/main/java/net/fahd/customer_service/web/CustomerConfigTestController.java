package net.fahd.customer_service.web;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RefreshScope
public class CustomerConfigTestController {
    @Value("${global.params.a}")
    private String a;
    @Value("${global.params.b}")
    private String b;
    @Value("${customer.params.x}")
    private String x;
    @Value("${customer.params.y}")
    private String y;

    @GetMapping("/testconfig")
    public Map<String, String> getMap() {
       return Map.of("a",a,"b",b,"x",x,"y",y);
    }
}
