package com.smartqueue;

import java.time.LocalTime;
import java.time.ZoneOffset;

/** A time zone in which it is about midday now, so that no test runs across midnight. */
final class Midday {
    private Midday() {}

    static String zone() {
        int ahead = 12 - LocalTime.now(ZoneOffset.UTC).getHour();           // -11 to 12
        return "Etc/GMT" + (ahead > 0 ? "-" + ahead : "+" + -ahead);        // these names have the sign the other way round
    }
}
