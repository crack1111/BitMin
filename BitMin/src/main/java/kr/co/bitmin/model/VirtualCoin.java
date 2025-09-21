package kr.co.bitmin.model;

public class VirtualCoin {
	private Long id;
	private Long accountId;
	private String symbol;
	private double amount;

	public VirtualCoin(Long accountId, String symbol, double amount) {
		this.accountId = accountId;
		this.symbol = symbol;
		this.amount = amount;
	}

	public VirtualCoin() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getAccountId() {
		return accountId;
	}

	public void setAccountId(Long accountId) {
		this.accountId = accountId;
	}

	public String getSymbol() {
		return symbol;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}
}
