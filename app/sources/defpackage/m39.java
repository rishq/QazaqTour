package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m39 implements j39 {
    public final float b;
    public final float c;

    public m39(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    @Override // defpackage.j39
    public final float b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m39)) {
            return false;
        }
        m39 m39Var = (m39) obj;
        return Float.compare(this.b, m39Var.b) == 0 && Float.compare(this.c, m39Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + (Float.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityImpl(density=");
        sb.append(this.b);
        sb.append(", fontScale=");
        return cy3.m(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    @Override // defpackage.j39
    public final float u0() {
        return this.c;
    }
}
