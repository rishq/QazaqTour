package defpackage;

import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import ch.qos.logback.core.CoreConstants;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class hx30 {
    public static final DecimalFormat a;
    public static final DecimalFormat b;

    static {
        Locale locale = Locale.ROOT;
        a = new DecimalFormat(".000000", DecimalFormatSymbols.getInstance(locale));
        DecimalFormat decimalFormat = new DecimalFormat(".##", DecimalFormatSymbols.getInstance(locale));
        b = decimalFormat;
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
    }

    public static void a(Location location, StringBuilder sb) {
        String string;
        sb.ensureCapacity(100);
        if (location == null) {
            sb.append((String) null);
            return;
        }
        sb.append("{");
        if (!TextUtils.isEmpty(location.getProvider())) {
            sb.append(location.getProvider());
            sb.append(", ");
        }
        if (Build.VERSION.SDK_INT >= 31 ? t41.k(location) : location.isFromMockProvider()) {
            sb.append("mock, ");
        }
        double latitude = location.getLatitude();
        DecimalFormat decimalFormat = a;
        sb.append(decimalFormat.format(latitude));
        sb.append(",");
        sb.append(decimalFormat.format(location.getLongitude()));
        boolean zHasAccuracy = location.hasAccuracy();
        DecimalFormat decimalFormat2 = b;
        if (zHasAccuracy) {
            sb.append("±");
            sb.append(decimalFormat2.format(location.getAccuracy()));
            sb.append("m");
        }
        if (location.hasAltitude()) {
            sb.append(", alt=");
            sb.append(decimalFormat2.format(location.getAltitude()));
            if (location.hasVerticalAccuracy()) {
                sb.append("±");
                sb.append(decimalFormat2.format(location.getVerticalAccuracyMeters()));
            }
            sb.append("m");
        }
        if (location.hasSpeed()) {
            sb.append(", spd=");
            sb.append(decimalFormat2.format(location.getSpeed()));
            if (location.hasSpeedAccuracy()) {
                sb.append("±");
                sb.append(decimalFormat2.format(location.getSpeedAccuracyMetersPerSecond()));
            }
            sb.append("m/s");
        }
        if (location.hasBearing()) {
            sb.append(", brg=");
            sb.append(decimalFormat2.format(location.getBearing()));
            if (location.hasBearingAccuracy()) {
                sb.append("±");
                sb.append(decimalFormat2.format(location.getBearingAccuracyDegrees()));
            }
            sb.append("°");
        }
        Bundle extras = location.getExtras();
        String string2 = extras != null ? extras.getString("floorLabel") : null;
        if (string2 != null) {
            sb.append(", fl=");
            sb.append(string2);
        }
        Bundle extras2 = location.getExtras();
        String string3 = extras2 != null ? extras2.getString("levelId") : null;
        if (string3 != null) {
            sb.append(", lv=");
            sb.append(string3);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        sb.append(", ert=");
        long elapsedRealtimeNanos = (location.getElapsedRealtimeNanos() / 1000000) + jCurrentTimeMillis;
        if (elapsedRealtimeNanos >= 0) {
            string = hl50.a.format(new Date(elapsedRealtimeNanos));
        } else {
            SimpleDateFormat simpleDateFormat = hl50.a;
            string = Long.toString(elapsedRealtimeNanos);
        }
        sb.append(string);
        sb.append(CoreConstants.CURLY_RIGHT);
    }
}
