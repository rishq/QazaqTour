package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lpp {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final float f;
    public final float g;
    public final qwv h;
    public final int i;

    public lpp(float f, float f2, float f3, float f4, int i, float f5, float f6, qwv qwvVar, int i2) {
        qwvVar.getClass();
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = i;
        this.f = f5;
        this.g = f6;
        this.h = qwvVar;
        this.i = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lpp)) {
            return false;
        }
        lpp lppVar = (lpp) obj;
        return Float.compare(this.a, lppVar.a) == 0 && Float.compare(this.b, lppVar.b) == 0 && Float.compare(this.c, lppVar.c) == 0 && Float.compare(this.d, lppVar.d) == 0 && this.e == lppVar.e && Float.compare(this.f, lppVar.f) == 0 && Float.compare(this.g, lppVar.g) == 0 && Intrinsics.f(this.h, lppVar.h) && this.i == lppVar.i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i) + ((this.h.hashCode() + h18.b(h18.b(d6e.a(this.e, h18.b(h18.b(h18.b(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), 31), this.f, 31), this.g, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Particle(x=");
        sb.append(this.a);
        sb.append(", y=");
        sb.append(this.b);
        sb.append(", width=");
        sb.append(this.c);
        sb.append(", height=");
        sb.append(this.d);
        sb.append(", color=");
        sb.append(this.e);
        sb.append(", rotation=");
        sb.append(this.f);
        sb.append(", scaleX=");
        sb.append(this.g);
        sb.append(", shape=");
        sb.append(this.h);
        sb.append(", alpha=");
        return rr4.p(sb, this.i, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
