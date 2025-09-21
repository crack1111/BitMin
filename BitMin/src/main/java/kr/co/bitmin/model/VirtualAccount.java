package kr.co.bitmin.model;
import java.time.LocalDateTime;

public class VirtualAccount {
	private Long id;
	private Long userId;
	private double krwBalance;
	private LocalDateTime created;

	public VirtualAccount(Long userId, double krwBalance, LocalDateTime created) {
		this.userId = userId;
		this.krwBalance = krwBalance;
		this.created = created;
	}

	public VirtualAccount() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public double getKrwBalance() {
		return krwBalance;
	}

	public void setKrwBalance(double krwBalance) {
		this.krwBalance = krwBalance;
	}

	public LocalDateTime getCreated() {
		return created;
	}

	public void setCreated(LocalDateTime created) {
		this.created = created;
	}
}
