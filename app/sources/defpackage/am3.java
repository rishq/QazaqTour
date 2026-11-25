package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class am3 implements wly {
    public final dwv b;
    public final float c;

    public am3(dwv dwvVar, float f) {
        this.b = dwvVar;
        this.c = f;
    }

    @Override // defpackage.wly
    public final float b() {
        return this.c;
    }

    @Override // defpackage.wly
    public final long e() {
        int i = vz4.k;
        return vz4.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof am3)) {
            return false;
        }
        am3 am3Var = (am3) obj;
        return this.b.equals(am3Var.b) && Float.compare(this.c, am3Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + (this.b.hashCode() * 31);
    }

    @Override // defpackage.wly
    public final yl3 r() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrushStyle(value=");
        sb.append(this.b);
        sb.append(", alpha=");
        return cy3.m(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
