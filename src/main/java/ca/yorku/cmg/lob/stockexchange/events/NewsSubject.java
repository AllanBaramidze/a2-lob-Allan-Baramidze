package ca.yorku.cmg.lob.stockexchange.events;

import java.util.ArrayList;

import ca.yorku.cmg.lob.stockexchange.tradingagent.INewsObserver;

/**
 * Subject of the Observer pattern: keeps a list of {@linkplain INewsObserver} objects and notifies them of news {@linkplain Event}s.
 */
public abstract class NewsSubject {

	private ArrayList<INewsObserver> observers = new ArrayList<INewsObserver>();

	/**
	 * Registers an observer to receive news events.
	 * @param o The {@linkplain INewsObserver} to register.
	 */
	public void registerObserver(INewsObserver o) {
		if (!observers.contains(o)) {
			observers.add(o);
		}
	}

	/**
	 * Removes an observer so it no longer receives news events.
	 * @param o The {@linkplain INewsObserver} to remove.
	 */
	public void unregisterObserver(INewsObserver o) {
		observers.remove(o);
	}

	/**
	 * Sends an event to every registered observer, in the order they registered.
	 * @param e The {@linkplain Event} to send.
	 */
	protected void notifyObservers(Event e) {
		for (INewsObserver o : observers) {
			o.update(e);
		}
	}

}
