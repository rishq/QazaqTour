package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class frp extends rrp {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public frp(float f, float f2, float f3, float f4) {
        super(2);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof frp)) {
            return false;
        }
        frp frpVar = (frp) obj;
        return Float.compare(this.c, frpVar.c) == 0 && Float.compare(this.d, frpVar.d) == 0 && Float.compare(this.e, frpVar.e) == 0 && Float.compare(this.f, frpVar.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + h18.b(h18.b(Float.hashCode(this.c) * 31, this.d, 31), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveCurveTo(x1=");
        sb.append(this.c);
        sb.append(", y1=");
        sb.append(this.d);
        sb.append(", x2=");
        sb.append(this.e);
        sb.append(", y2=");
        return cy3.m(sb, this.f, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
