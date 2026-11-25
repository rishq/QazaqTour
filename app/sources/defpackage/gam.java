package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gam implements ham {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public gam(u7s u7sVar) {
        u7sVar.getClass();
        String strValueOf = String.valueOf(u7sVar.a);
        Double d = u7sVar.c;
        String str = d != null ? String.format("%.2f%%", Arrays.copyOf(new Object[]{Double.valueOf(d.doubleValue() * 100.0d)}, 1)) : "---";
        String str2 = u7sVar.d + " (" + ((int) (u7sVar.k * 100.0f)) + "%)";
        Integer num = u7sVar.h;
        String strValueOf2 = String.valueOf(num != null ? num : "---");
        Float f = u7sVar.i;
        String str3 = f != null ? String.format("%.1fm", Arrays.copyOf(new Object[]{Float.valueOf(f.floatValue())}, 1)) : "None";
        strValueOf.getClass();
        this.a = strValueOf;
        this.b = str;
        this.c = str2;
        this.d = strValueOf2;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gam)) {
            return false;
        }
        gam gamVar = (gam) obj;
        return this.a.equals(gamVar.a) && this.b.equals(gamVar.b) && this.c.equals(gamVar.c) && this.d.equals(gamVar.d) && this.e.equals(gamVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Ready(trailId=", this.a, ", userProgress=", this.b, ", userDirection=");
        rr4.B(sbW, this.c, ", polylineIndex=", this.d, ", gpsAccuracy=");
        return u.p(sbW, this.e, ")");
    }
}
