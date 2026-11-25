package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ha3 implements zy {
    public final float a;
    public final float b;

    public ha3(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    @Override // defpackage.zy
    public final long a(long j, long j2, huh huhVar) {
        long j3 = (((long) (((int) (j2 >> 32)) - ((int) (j >> 32)))) << 32) | (((long) (((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L)))) & 4294967295L);
        float f = (this.a + 1.0f) * (((int) (j3 >> 32)) / 2.0f);
        return (((long) Math.round((1.0f + this.b) * (((int) (j3 & 4294967295L)) / 2.0f))) & 4294967295L) | (((long) Math.round(f)) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ha3)) {
            return false;
        }
        ha3 ha3Var = (ha3) obj;
        return Float.compare(this.a, ha3Var.a) == 0 && Float.compare(this.b, ha3Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BiasAbsoluteAlignment(horizontalBias=");
        sb.append(this.a);
        sb.append(", verticalBias=");
        return cy3.m(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
