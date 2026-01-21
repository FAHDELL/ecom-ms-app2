package net.fahd.billing.web;

import net.fahd.billing.config.MyConsulConfig;
import net.fahd.billing.config.MyVaultConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;


@RestController
@RefreshScope
public class ConsulConfigController {

    //methode static consul
    @Value("${token.accessTokenTimeout}")
    private  Long accessTokenTimeout ;
    @Value("${token.refreshTokenTimeout}")
    private  Long refreshTokenTimeout;

    @GetMapping("/myconfig")
    public Map<String, Object> myConfig(){
        return  Map.of("accessTokenTimeout",accessTokenTimeout,"refreshTokenTimeout",refreshTokenTimeout);
    }

    //methode dynamic consul
    @Autowired
    private MyConsulConfig myConsulConfig;

    @GetMapping("/myconsulconfig")
    public MyConsulConfig myConfigTest(){
        return myConsulConfig;
    }

    @Autowired
    private MyVaultConfig myVaultConfig;

    @GetMapping("/myvaultconfig")
    public MyVaultConfig getMyVaultConfig(){
        return myVaultConfig;
    }
}
