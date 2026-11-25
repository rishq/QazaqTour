package defpackage;

import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wo {
    public static final wo h = new wo(320, 50, "320x50_mb");
    public static final wo i = new wo(468, 60, "468x60_as");
    public static final wo j = new wo(320, 100, "320x100_as");
    public static final wo k = new wo(728, 90, "728x90_as");
    public static final wo l = new wo(300, 250, "300x250_as");
    public static final wo m = new wo(SyslogConstants.LOG_LOCAL4, 600, "160x600_as");
    public static final wo n = new wo(-1, -2, "smart_banner");
    public static final wo o = new wo(-3, -4, "fluid");
    public static final wo p = new wo(0, 0, "invalid");
    public static final wo q = new wo(50, 50, "50x50_mb");
    public final int a;
    public final int b;
    public final String c;
    public boolean d;
    public int e;
    public boolean f;
    public int g;

    static {
        new wo(-3, 0, "search_v2");
    }

    public wo(int i2, int i3, String str) {
        if (i2 < 0 && i2 != -1 && i2 != -3) {
            k530.l(fbu.f(i2, "Invalid width for AdSize: "));
            throw null;
        }
        if (i3 < 0 && i3 != -2 && i3 != -4) {
            k530.l(fbu.f(i3, "Invalid height for AdSize: "));
            throw null;
        }
        this.a = i2;
        this.b = i3;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wo)) {
            return false;
        }
        wo woVar = (wo) obj;
        return this.a == woVar.a && this.b == woVar.b && this.c.equals(woVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return this.c;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public wo(int i2, int i3) {
        String strValueOf;
        if (i2 == -1) {
            strValueOf = "FULL";
        } else {
            strValueOf = String.valueOf(i2);
        }
        this(i2, i3, fbu.j(strValueOf, "x", i3 == -2 ? "AUTO" : String.valueOf(i3), "_as"));
    }
}
