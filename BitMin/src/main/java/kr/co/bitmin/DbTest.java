package kr.co.bitmin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class DbTest {

	@Autowired
	private JdbcTemplate jdbcTemplate;
 //1
	@PostConstruct
	public void testConnection() {
	    try {
	        Integer result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
	        System.out.println("NeonDB 연결 성공: " + result);
	    } catch (Exception e) {
	        System.out.println("NeonDB 연결 실패: " + e.getMessage());
	    }
	}

}

