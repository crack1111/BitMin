package kr.co.bitmin.model;
import java.time.LocalDateTime;

public class TradeOrder {
	private Long id;
	private Long accountId;
	private String symbol;
	private String side; 
	private double price;
	private double quantity;
	private String status;
	private LocalDateTime created;

	public TradeOrder(Long accountId, String symbol, String side, double price, double quantity, String status,
			LocalDateTime created) {
		this.accountId = accountId;
		this.symbol = symbol;
		this.side = side;
		this.price = price;
		this.quantity = quantity;
		this.status = status;
		this.created = created;
	}

	public TradeOrder() {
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

	public String getSide() {
		return side;
	}

	public void setSide(String side) {
		this.side = side;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public double getQuantity() {
		return quantity;
	}

	public void setQuantity(double quantity) {
		this.quantity = quantity;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDateTime getCreated() {
		return created;
	}

	public void setCreated(LocalDateTime created) {
		this.created = created;
	}
}
