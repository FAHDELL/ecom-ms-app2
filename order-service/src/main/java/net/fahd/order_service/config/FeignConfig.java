package net.fahd.order_service.config;

/*
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.codec.Decoder;
import org.springframework.beans.factory.ObjectFactory;
import org.springframework.boot.autoconfigure.http.HttpMessageConverters;
import org.springframework.cloud.openfeign.support.ResponseEntityDecoder;
import org.springframework.cloud.openfeign.support.SpringDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.hateoas.config.EnableHypermediaSupport;
import org.springframework.hateoas.mediatype.hal.Jackson2HalModule;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
*/

import org.springframework.context.annotation.Configuration;

//@Configuration
//@EnableHypermediaSupport(type = EnableHypermediaSupport.HypermediaType.HAL)
public class FeignConfig {

//    @Bean
//    public Decoder feignDecoder() {
//        ObjectMapper mapper = new ObjectMapper();
//        // Ignore les propriétés inconnues pour éviter les crashs
//        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
//        // Enregistre le module HAL pour comprendre le format de Spring Data Rest
//        mapper.registerModule(new Jackson2HalModule());
//
//        MappingJackson2HttpMessageConverter converter = new MappingJackson2HttpMessageConverter(mapper);
//        ObjectFactory<HttpMessageConverters> objectFactory = () -> new HttpMessageConverters(converter);
//
//        return new ResponseEntityDecoder(new SpringDecoder(objectFactory));
//    }
}
