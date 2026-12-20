package net.mll.nbtcrashfix.util;

import java.util.HashMap;
import java.util.Map;

public final class DiscardRateLimiter {
	public enum Action {
		LOG,
		SUMMARY,
		SUPPRESS
	}

	private static final int THRESHOLD_SECONDS = 15;
	private static final long WINDOW_MS = 1000L;
	private static final long RESET_MS = 10_000L;
	private static final long SUMMARY_MS = 5000L;
	private static final int MAX_TRACKED_ENTITIES = 32;
	private final Map<Integer, Integer> perEntity = new HashMap<>();

	public int totalDiscardCount ;
	public boolean rateLimited;
	public long lastDiscardTime;
	public long windowStart;
	public int discardCount;
	public long lastLogTime;
	public long suppressedSinceLastLog;

	public Action onDiscard(long now) {
		totalDiscardCount++;

		if (rateLimited && now - lastDiscardTime > RESET_MS)
			rateLimited = false;

		lastDiscardTime = now;
		if (now - windowStart > WINDOW_MS) {
			windowStart = now;
			discardCount = 0;
		}

		discardCount++;
		if (!rateLimited && discardCount > THRESHOLD_SECONDS) {
			rateLimited = true;
			lastLogTime = now;
			return Action.SUMMARY;
		}

		if (!rateLimited)
			return Action.LOG;

		suppressedSinceLastLog++;
		if (now - lastLogTime > SUMMARY_MS) {
			lastLogTime = now;
			return Action.SUMMARY;
		}

		return Action.SUPPRESS;
	}

	public boolean record(int entityId) {
		Integer count = perEntity.get(entityId);
		if (count != null) {
			perEntity.put(entityId, count + 1);
			return false;
		}

		if (perEntity.size() >= MAX_TRACKED_ENTITIES)
			return false;

		perEntity.put(entityId, 1);
		return true;
	}

	public Map<Integer, Integer> drainCounts() {
		var copy = new HashMap<>(perEntity);
		perEntity.clear();
		return copy;
	}
}