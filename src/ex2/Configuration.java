//package ex2;
//
//import java.util.*;
//
//public class Configuration {
//	public int interval;
//
//	public int duration;
//
//	public int departure;
//
//	public void load(Properties props) throws ConfigurationException {
//		String valueString;
//		int value;
//
//		valueString = props.getProperty("interval");
//		if (valueString == null) {
//			throw new ConfigurationException("monitor interval");
//		}
//		value = Integer.parseInt(valueString);
//		if (value <= 0) {
//			throw new ConfigurationException("monitor interval > 0");
//		}
//		interval = value;
//
//		valueString = props.getProperty("duration");
//		if (valueString == null) {
//			throw new ConfigurationException("duration");
//		}
//		value = Integer.parseInt(valueString);
//		if (value <= 0) {
//			throw new ConfigurationException("duration > 0");
//		}
//		if ((value % interval) != 0) {
//			throw new ConfigurationException("duration % interval");
//		}
//		duration = value;
//
//		valueString = props.getProperty("departure");
//		if (valueString == null) {
//			throw new ConfigurationException("departure offset");
//		}
//		value = Integer.parseInt(valueString);
//		if (value <= 0) {
//			throw new ConfigurationException("departure > 0");
//		}
//		if ((value % interval) != 0) {
//			throw new ConfigurationException("departure % interval");
//		}
//		departure = value;
//	}
//}

package ex2;

import java.util.*;

public class Configuration {
	public int interval;
	public int duration;
	public int departure;

	public void load(Properties props) throws ConfigurationException {
		interval = parsePositiveInt(props, "interval", "interval monitor", "interval > 0");
		duration = parseIntervalMultiple(props, "duration", "duration", "duration > 0", "duration % interval");
		departure = parseIntervalMultiple(props, "departure", "departure offset", "departure > 0", "departure % interval");
	}

	private int parsePositiveInt(
			Properties props,
			String key,
			String missingMessage,
			String nonPositiveMessage) throws ConfigurationException {
		String rawValue = props.getProperty(key);
		if (rawValue == null) {
			throw new ConfigurationException(missingMessage);
		}

		int value;
		try {
			value = Integer.parseInt(rawValue);
		} catch (NumberFormatException e) {
			throw new ConfigurationException(key);
		}

		if (value <= 0) {
			throw new ConfigurationException(nonPositiveMessage);
		}
		return value;
	}

	private int parseIntervalMultiple(
			Properties props,
			String key,
			String missingMessage,
			String nonPositiveMessage,
			String divisibilityMessage) throws ConfigurationException {
		int value = parsePositiveInt(props, key, missingMessage, nonPositiveMessage);
		if ((value % interval) != 0) {
			throw new ConfigurationException(divisibilityMessage);
		}
		return value;
	}
}