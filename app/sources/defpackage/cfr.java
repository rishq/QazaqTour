package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cfr {
    public static final cfr d = new cfr(0.0f, new or4(0.0f, 0.0f), 0);
    public final float a;
    public final pr4 b;
    public final int c;

    public cfr(float f, pr4 pr4Var, int i) {
        this.a = f;
        this.b = pr4Var;
        this.c = i;
        if (Float.isNaN(f)) {
            k530.l("current must not be NaN");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cfr)) {
            return false;
        }
        cfr cfrVar = (cfr) obj;
        return this.a == cfrVar.a && Intrinsics.f(this.b, cfrVar.b) && this.c == cfrVar.c;
    }

    public final int hashCode() {
        return ((this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31) + this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarRangeInfo(current=");
        sb.append(this.a);
        sb.append(", range=");
        sb.append(this.b);
        sb.append(", steps=");
        return rr4.p(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
