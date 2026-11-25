package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wrw extends yl3 {
    public final long a;

    public wrw(long j) {
        this.a = j;
    }

    @Override // defpackage.yl3
    public final void a(float f, long j, o71 o71Var) {
        o71Var.c(1.0f);
        long jC = this.a;
        if (f != 1.0f) {
            jC = vz4.c(jC, vz4.d(jC) * f);
        }
        o71Var.e(jC);
        if (o71Var.c != null) {
            o71Var.i(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wrw)) {
            return false;
        }
        long j = ((wrw) obj).a;
        int i = vz4.k;
        return l610.a(this.a, j);
    }

    public final int hashCode() {
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) vz4.i(this.a)) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
