package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class l05 implements wly {
    public final long b;

    public l05(long j) {
        this.b = j;
        if (j != 16) {
            return;
        }
        hmg.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // defpackage.wly
    public final float b() {
        return vz4.d(this.b);
    }

    @Override // defpackage.wly
    public final long e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l05)) {
            return false;
        }
        long j = ((l05) obj).b;
        int i = vz4.k;
        return l610.a(this.b, j);
    }

    public final int hashCode() {
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Long.hashCode(this.b);
    }

    @Override // defpackage.wly
    public final yl3 r() {
        return null;
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) vz4.i(this.b)) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
