package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sq20 {
    public static final d0r f = new d0r("NoLocationWarningsKey");
    public static final d0r g = new d0r("HighLocationWarningsKey");
    public static final d0r h = new d0r("RestartsKey");
    public static final d0r i = new d0r("DisplayedPowerAlertKey");
    public static final d0r j = new d0r("LastWatchdogRunMs");
    public static final sq20 k = new sq20(0, 0, 0, false, 0);
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final long e;

    public sq20(int i2, int i3, int i4, boolean z, long j2) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = z;
        this.e = j2;
    }

    public static sq20 a(sq20 sq20Var, int i2, int i3, int i4, long j2, int i5) {
        if ((i5 & 1) != 0) {
            i2 = sq20Var.a;
        }
        int i6 = i2;
        if ((i5 & 2) != 0) {
            i3 = sq20Var.b;
        }
        int i7 = i3;
        if ((i5 & 4) != 0) {
            i4 = sq20Var.c;
        }
        int i8 = i4;
        boolean z = (i5 & 8) != 0 ? sq20Var.d : true;
        if ((i5 & 16) != 0) {
            j2 = sq20Var.e;
        }
        return new sq20(i6, i7, i8, z, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sq20)) {
            return false;
        }
        sq20 sq20Var = (sq20) obj;
        return this.a == sq20Var.a && this.b == sq20Var.b && this.c == sq20Var.c && this.d == sq20Var.d && this.e == sq20Var.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + jg3.b(d6e.a(this.c, d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbS = d6e.s(this.a, this.b, "WatchdogState(noLocationWarnings=", ", highAccuracyWarnings=", ", restarts=");
        sbS.append(this.c);
        sbS.append(", displayedPowerAlert=");
        sbS.append(this.d);
        sbS.append(", lastWatchdogRunMs=");
        return d6e.r(sbS, ")", this.e);
    }
}
