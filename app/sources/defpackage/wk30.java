package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class wk30 {
    public final double a;
    public final int b;
    public final String c;
    public final String d;

    public wk30(double d, int i, String str, String str2) {
        str2.getClass();
        this.a = d;
        this.b = i;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wk30)) {
            return false;
        }
        wk30 wk30Var = (wk30) obj;
        return Double.compare(this.a, wk30Var.a) == 0 && this.b == wk30Var.b && this.c.equals(wk30Var.c) && Intrinsics.f(this.d, wk30Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(d6e.a(this.b, Double.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Sample(durationMs=");
        sb.append(this.a);
        sb.append(", captureCount=");
        sb.append(this.b);
        rr4.B(sb, ", screenClass=", this.c, ", screenTitle=", this.d);
        sb.append(")");
        return sb.toString();
    }
}
