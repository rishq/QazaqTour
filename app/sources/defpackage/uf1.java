package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uf1 {
    public final Object a;
    public final int b;
    public final int c;
    public final String d;

    public uf1(int i, int i2, Object obj, String str) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = str;
        if (i <= i2) {
            return;
        }
        hmg.a("Reversed range is not supported");
    }

    public static uf1 a(uf1 uf1Var, n2p n2pVar, int i, int i2) {
        Object obj = n2pVar;
        if ((i2 & 1) != 0) {
            obj = uf1Var.a;
        }
        int i3 = uf1Var.b;
        if ((i2 & 4) != 0) {
            i = uf1Var.c;
        }
        return new uf1(i3, i, obj, uf1Var.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uf1)) {
            return false;
        }
        uf1 uf1Var = (uf1) obj;
        return Intrinsics.f(this.a, uf1Var.a) && this.b == uf1Var.b && this.c == uf1Var.c && Intrinsics.f(this.d, uf1Var.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + d6e.a(this.c, d6e.a(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Range(item=");
        sb.append(this.a);
        sb.append(", start=");
        sb.append(this.b);
        sb.append(", end=");
        sb.append(this.c);
        sb.append(", tag=");
        return u.o(sb, this.d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public uf1(int i, int i2, Object obj) {
        this(i, i2, obj, "");
    }
}
