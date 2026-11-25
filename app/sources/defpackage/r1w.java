package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r1w implements u1w {
    public final tfg a;
    public final tfg b;
    public final tfg c;
    public final oyk d;
    public final boolean e;
    public final boolean f;
    public final k84 g;
    public final int h;

    public r1w(tfg tfgVar, tfg tfgVar2, tfg tfgVar3, oyk oykVar, boolean z, boolean z2, k84 k84Var, int i) {
        tfgVar.getClass();
        tfgVar2.getClass();
        tfgVar3.getClass();
        k84Var.getClass();
        this.a = tfgVar;
        this.b = tfgVar2;
        this.c = tfgVar3;
        this.d = oykVar;
        this.e = z;
        this.f = z2;
        this.g = k84Var;
        this.h = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r1w)) {
            return false;
        }
        r1w r1wVar = (r1w) obj;
        return Intrinsics.f(this.a, r1wVar.a) && Intrinsics.f(this.b, r1wVar.b) && Intrinsics.f(this.c, r1wVar.c) && this.d == r1wVar.d && this.e == r1wVar.e && this.f == r1wVar.f && Intrinsics.f(this.g, r1wVar.g) && this.h == r1wVar.h;
    }

    public final int hashCode() {
        int iB = fbu.b(fbu.b(this.a.b.hashCode() * 31, 31, this.b.b), 31, this.c.b);
        oyk oykVar = this.d;
        return Integer.hashCode(this.h) + ((this.g.hashCode() + jg3.b(jg3.b((iB + (oykVar == null ? 0 : oykVar.hashCode())) * 31, 31, this.e), 31, this.f)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Carousel(carouselItems=");
        sb.append(this.a);
        sb.append(", stats=");
        sb.append(this.b);
        sb.append(", shareDestinations=");
        sb.append(this.c);
        sb.append(", lastRecapPage=");
        sb.append(this.d);
        sb.append(", privacyDialogIsVisible=");
        cy3.r(", isGridLayoutSupported=", ", captureOverlayEvent=", sb, this.e, this.f);
        sb.append(this.g);
        sb.append(", initialPage=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
