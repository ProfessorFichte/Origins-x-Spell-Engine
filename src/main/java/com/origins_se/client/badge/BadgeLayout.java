package com.origins_se.client.badge;

public final class BadgeLayout {
    private static final int CONTENT_WIDTH = 128;
    private static final int BADGE_STEP = 10;
    private static final int BADGES_PER_ROW = CONTENT_WIDTH / BADGE_STEP;

    private BadgeLayout() {
    }

    public static int x(int left, int firstX, int index) {
        int overflow = index - firstRowSize(left, firstX);
        return overflow < 0 ? firstX + index * BADGE_STEP : left + overflow % BADGES_PER_ROW * BADGE_STEP;
    }

    public static int rowOffset(int left, int firstX, int index) {
        int overflow = index - firstRowSize(left, firstX);
        return overflow < 0 ? 0 : (overflow / BADGES_PER_ROW + 1) * BADGE_STEP;
    }

    private static int firstRowSize(int left, int firstX) {
        return Math.max(0, (left + CONTENT_WIDTH - firstX) / BADGE_STEP);
    }
}
