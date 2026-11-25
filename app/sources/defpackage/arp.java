package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class arp extends rrp {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public arp(float f, float f2, float f3, float f4, float f5, float f6) {
        super(2);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof arp)) {
            return false;
        }
        arp arpVar = (arp) obj;
        return Float.compare(this.c, arpVar.c) == 0 && Float.compare(this.d, arpVar.d) == 0 && Float.compare(this.e, arpVar.e) == 0 && Float.compare(this.f, arpVar.f) == 0 && Float.compare(this.g, arpVar.g) == 0 && Float.compare(this.h, arpVar.h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.h) + h18.b(h18.b(h18.b(h18.b(Float.hashCode(this.c) * 31, this.d, 31), this.e, 31), this.f, 31), this.g, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CurveTo(x1=");
        sb.append(this.c);
        sb.append(", y1=");
        sb.append(this.d);
        sb.append(", x2=");
        sb.append(this.e);
        sb.append(", y2=");
        sb.append(this.f);
        sb.append(", x3=");
        sb.append(this.g);
        sb.append(", y3=");
        return cy3.m(sb, this.h, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
