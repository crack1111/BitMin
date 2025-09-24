package kr.co.bitmin.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RestTemplate;

@Controller
public class CoinController {
	private final RestTemplate restTemplate = new RestTemplate();

	@GetMapping("/coins")
	public String coinList(Model model) {
		String url = "https://api.upbit.com/v1/market/all?isDetails=true";
		ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(url, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<Map<String, Object>>>() {
				});
		
		List<Map<String, Object>> allCoins = response.getBody();

	    List<Map<String, Object>> krwCoins = allCoins.stream()
	    		.filter(c -> c.get("market").toString().startsWith("KRW-"))
		        .collect(Collectors.toList());
	    
		model.addAttribute("coins", krwCoins);
		return "coinlist";
	}

	@GetMapping("/coins/{market}")
    public String coinDetail(@PathVariable String market, Model model) {
		String tickerUrl = "https://api.upbit.com/v1/ticker?markets=" + market;
	    ResponseEntity<List<Map<String, Object>>> tickerResponse =
	            restTemplate.exchange(tickerUrl, HttpMethod.GET, null,
	                    new ParameterizedTypeReference<List<Map<String, Object>>>() {});

	    Map<String, Object> coin = tickerResponse.getBody().get(0);

	    model.addAttribute("coin", coin); 
	    model.addAttribute("market", market);   
	    return "coindetail";
    }
}
