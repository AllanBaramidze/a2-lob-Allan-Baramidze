package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

/**
 * Concrete factory that builds {@linkplain TradingAgent} objects of a given type and assigns them a trading strategy.
 */
public class TradingAgentFactory extends AbstractTradingAgentFactory {

	@Override
	public TradingAgent createAgent(String type, String style, Trader t, StockExchange e, NewsBoard n) {
		TradingAgent agent;
		if (type.equals("Institutional")) {
			agent = new TradingAgentInstitutional(t, e, n);
		} else if (type.equals("Retail")) {
			agent = new TradingAgentRetail(t, e, n);
		} else {
			throw new IllegalArgumentException("Unknown trading agent type: " + type);
		}

		if (style.equals("Conservative")) {
			agent.setStrategy(new TradingStrategyConservative(t, e));
		} else if (style.equals("Aggressive")) {
			agent.setStrategy(new TradingStrategyAggressive(t, e));
		} else {
			throw new IllegalArgumentException("Unknown trading style: " + style);
		}

		return agent;
	}

}
