package kr.co.bitmin.controller;

import java.util.List;
import java.util.Map;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;

@Controller
public class RootController {
	
	private final RestTemplate restTemplate = new RestTemplate();
	
	@GetMapping("/")
	String index() {
		return "index";
	}
	
	@GetMapping("/api/prices")
    @ResponseBody //html이 아닌 json으로 받아오게함
    public List<Map<String, Object>> getPrices() {
        String url = "https://api.upbit.com/v1/ticker?markets=KRW-BTC,KRW-ETH,KRW-XRP";

        ResponseEntity<List<Map<String, Object>>> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<List<Map<String, Object>>>() {}
                );

        return response.getBody();
    }
	
	@GetMapping("/login")
	String login() {
		return "login";
	}
}
