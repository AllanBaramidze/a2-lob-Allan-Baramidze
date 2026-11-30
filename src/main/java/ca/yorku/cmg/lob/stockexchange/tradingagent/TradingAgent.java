package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.Event;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

/**
 * An trading agent that receives news and reacts by submitting ask or bid orders.
 */
public abstract class TradingAgent implements INewsObserver {
	protected Trader t;
	protected StockExchange exc;
	protected NewsBoard news;
	protected ITradingStrategy strategy;

	/**
	 * Constructor
	 * @param t The {@linkplain Trader} object associated with the agent.
	 * @param e The {@linkplain StockExchange} object at which the agent has an account and trades in. 
	 * @param n The {@linkplain NewsBoard} object that generates news events. The agent registers with it to receive news.
	 */
	public TradingAgent(Trader t, StockExchange e, NewsBoard n) {
		this.t=t;
		this.exc = e;
		this.news = n;
		if (n != null) {
			n.registerObserver(this);
		}
	}

	/**
	 * Receives a news {@linkplain Event} pushed by the {@linkplain NewsBoard} and examines whether to act on it.
	 * @param e The {@linkplain Event} that occurred.
	 */
	@Override
	public void update(Event e) {
		examineEvent(e);
	}
	
	/**
	 * Method to be called as time advances to {@code time}. In response the TradingAgent will poll the NewsBoard for events.
	 * @param time The time to advance to.
	 */
	public void timeAdvancedTo(long time) {
		pollForEvents(time);
	}

	/**
	 * Examine if an event is relevant for the Agent, i.e., if the Agent has a position on it.
	 * @param e The {@linkplain Event} object in question
	 */
	private void examineEvent(Event e) {
		int positionInSecurity = exc.getAccounts().getTraderAccount(t).getPosition(e.getSecrity().getTicker());
		if (positionInSecurity > 0) {
			actOnEvent(e,positionInSecurity,exc.getPrice(e.getSecrity().getTicker()));
		}
	}

	
	/**
	 * Check into the {@linkplain NewsBoard} if there are any events at time {@code time}. If there is one (it assumes only one event at a time), send it for examination.
	 * @param time The time for which to poll for events. Unit is days.
	 */
	private void pollForEvents(long time) {
		Event e = news.getEventAt(time);
		if (e!=null) {
			examineEvent(e);
		}

	}
	
	
	/**
	 * Act in response to a news {@linkplain Event} by delegating to the agent's {@linkplain ITradingStrategy}.
	 * @param e The {@linkplain Event} in question
	 * @param pos The position (number of units) of the trader to the ticker that is mentioned in the Event.
	 * @param price The current price of the relevant ticker.
	 */
	protected void actOnEvent(Event e, int pos, int price) {
		if (strategy != null) {
			strategy.actOnEvent(e, pos, price);
		}
	}

	/**
	 * Sets the trading strategy the agent uses to react to news.
	 * @param strategy The {@linkplain ITradingStrategy} to use.
	 */
	public void setStrategy(ITradingStrategy strategy) {
		this.strategy = strategy;
	}

	/**
	 * Returns the trading strategy the agent uses to react to news.
	 * @return The current {@linkplain ITradingStrategy}.
	 */
	public ITradingStrategy getStrategy() {
		return strategy;
	}

}
