package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

/**
 * A trading agent acting on behalf of an institutional trader.
 */
public class TradingAgentInstitutional extends TradingAgent {

	public TradingAgentInstitutional(Trader t, StockExchange e, NewsBoard n) {
		super(t, e, n);
	}

}
