document.addEventListener('DOMContentLoaded', () => {
	const symbol = "UPBIT:" + market.replace(/^.*-/, "") + "KRW";

	    new TradingView.widget({
	        "width": "100%",
	        "height": 600,
	        "symbol": symbol,       // 동적 심볼
	        "interval": "5",
	        "timezone": "Asia/Seoul",
	        "theme": "dark",
	        "style": "1",
	        "locale": "kr",
	        "toolbar_bg": "#f1f3f6",
	        "enable_publishing": false,
	        "allow_symbol_change": true,
	        "container_id": "tradingview_chart"
	    });
    });

    function buyCoin() { alert('매수 기능 구현 필요'); }
    function sellCoin() { alert('매도 기능 구현 필요'); }