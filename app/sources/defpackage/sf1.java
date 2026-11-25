package defpackage;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sf1 {
    public final Object a;
    public final int b;
    public int c;
    public final String d;

    public /* synthetic */ sf1(rf1 rf1Var, int i, int i2, int i3) {
        this(i, (i3 & 4) != 0 ? Level.ALL_INT : i2, rf1Var, (i3 & 8) != 0 ? "" : "androidx.compose.foundation.text.inlineContent");
    }

    public final uf1 a(int i) {
        int i2 = this.c;
        if (i2 != Integer.MIN_VALUE) {
            i = i2;
        }
        if (!(i != Integer.MIN_VALUE)) {
            hmg.c("Item.end should be set first");
        }
        return new uf1(this.b, i, this.a, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sf1)) {
            return false;
        }
        sf1 sf1Var = (sf1) obj;
        return Intrinsics.f(this.a, sf1Var.a) && this.b == sf1Var.b && this.c == sf1Var.c && Intrinsics.f(this.d, sf1Var.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + d6e.a(this.c, d6e.a(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MutableRange(item=");
        sb.append(this.a);
        sb.append(", start=");
        sb.append(this.b);
        sb.append(", end=");
        sb.append(this.c);
        sb.append(", tag=");
        return u.o(sb, this.d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public sf1(int i, int i2, Object obj, String str) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = str;
    }
}
