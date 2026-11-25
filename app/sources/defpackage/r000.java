package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r000 implements v100 {
    public final tfg a;
    public final float b;
    public final float c;
    public final float d;

    /* JADX WARN: Illegal instructions before constructor call */
    public r000(tfg tfgVar) {
        y29 y29Var = zfx.b;
        y29Var.getClass();
        float f = y29.D;
        y29Var.getClass();
        float f2 = y29.E;
        y29Var.getClass();
        this(tfgVar, f, f2, y29.G);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r000)) {
            return false;
        }
        r000 r000Var = (r000) obj;
        return Intrinsics.f(this.a, r000Var.a) && fp9.b(this.b, r000Var.b) && fp9.b(this.c, r000Var.c) && fp9.b(this.d, r000Var.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + h18.b(h18.b(this.a.b.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        String strC = fp9.c(this.b);
        String strC2 = fp9.c(this.c);
        String strC3 = fp9.c(this.d);
        StringBuilder sb = new StringBuilder("CTAButtonGroup(ctaButtonsList=");
        sb.append(this.a);
        sb.append(", topPadding=");
        sb.append(strC);
        sb.append(", buttonSpacing=");
        return rr4.r(sb, strC2, ", bottomPadding=", strC3, ")");
    }

    public r000(tfg tfgVar, float f, float f2, float f3) {
        this.a = tfgVar;
        this.b = f;
        this.c = f2;
        this.d = f3;
    }
}
