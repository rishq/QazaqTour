package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gpf implements hpf {
    public final String a;
    public final fpf b;
    public final tfg c;
    public final boolean d;
    public final boolean e;
    public final float f;
    public final boolean g;
    public final boolean h;

    public gpf(String str, fpf fpfVar, tfg tfgVar, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        float f = (i & 32) != 0 ? 16.0f : 32.0f;
        z3 = (i & 64) != 0 ? true : z3;
        z4 = (i & 128) != 0 ? false : z4;
        this.a = str;
        this.b = fpfVar;
        this.c = tfgVar;
        this.d = z;
        this.e = z2;
        this.f = f;
        this.g = z3;
        this.h = z4;
    }

    @Override // defpackage.hpf
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gpf)) {
            return false;
        }
        gpf gpfVar = (gpf) obj;
        return Intrinsics.f(this.a, gpfVar.a) && this.b.equals(gpfVar.b) && this.c.equals(gpfVar.c) && this.d == gpfVar.d && this.e == gpfVar.e && fp9.b(this.f, gpfVar.f) && this.g == gpfVar.g && this.h == gpfVar.h;
    }

    public final int hashCode() {
        String str = this.a;
        return Boolean.hashCode(this.h) + jg3.b(h18.b(jg3.b(jg3.b(fbu.b((this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31, 31, this.c.b), 31, this.d), 31, this.e), this.f, 31), 31, this.g);
    }

    public final String toString() {
        String strC = fp9.c(this.f);
        StringBuilder sb = new StringBuilder("Ready(mapInsetUrl=");
        sb.append(this.a);
        sb.append(", canonicalId=");
        sb.append(this.b);
        sb.append(", photoUrls=");
        sb.append(this.c);
        sb.append(", isOverlayVisible=");
        sb.append(this.d);
        sb.append(", isSelectAvailable=");
        jg3.n(", pagerIndicatorBottomPadding=", strC, ", isSwipeEnabled=", sb, this.e);
        return rr4.m(", isAutoRotating=", ")", sb, this.g, this.h);
    }
}
