package defpackage;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class jdk {
    public static final DateTimeFormatter a;

    static {
        DateTimeFormatter dateTimeFormatterWithZone = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneId.systemDefault());
        dateTimeFormatterWithZone.getClass();
        a = dateTimeFormatterWithZone;
    }

    public static final String a(long j) {
        return String.format("%,d", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
    }

    public static final String b(long j, long j2) {
        if (j2 <= 0) {
            return "n/a";
        }
        return ((j * 100) / j2) + "%";
    }

    public static final h8x c(long j, long j2) {
        if (j == 0) {
            return h8x.Empty;
        }
        return (j2 <= 0 || j < j2) ? h8x.Incomplete : h8x.Complete;
    }

    public static final String d(long j) {
        double d = j;
        es3 es3Var = new es3(d);
        double d2 = es3Var.b().a;
        double d3 = es3Var.c().a;
        if (d2 >= 1.0d) {
            return String.format("%.2f GB", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
        }
        return d3 >= 1.0d ? String.format("%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1)) : String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(d / 1024.0d)}, 1));
    }
}
