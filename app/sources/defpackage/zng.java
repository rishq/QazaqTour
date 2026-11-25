package defpackage;

import android.graphics.Insets;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zng {
    public static final zng e = new zng(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public zng(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static zng a(zng zngVar, zng zngVar2) {
        return c(Math.max(zngVar.a, zngVar2.a), Math.max(zngVar.b, zngVar2.b), Math.max(zngVar.c, zngVar2.c), Math.max(zngVar.d, zngVar2.d));
    }

    public static zng b(zng zngVar, zng zngVar2) {
        return c(Math.min(zngVar.a, zngVar2.a), Math.min(zngVar.b, zngVar2.b), Math.min(zngVar.c, zngVar2.c), Math.min(zngVar.d, zngVar2.d));
    }

    public static zng c(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new zng(i, i2, i3, i4);
    }

    public static zng d(Insets insets) {
        return c(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets e() {
        return c31.h(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zng.class != obj.getClass()) {
            return false;
        }
        zng zngVar = (zng) obj;
        return this.d == zngVar.d && this.a == zngVar.a && this.c == zngVar.c && this.b == zngVar.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return rr4.p(sb, this.d, CoreConstants.CURLY_RIGHT);
    }
}
