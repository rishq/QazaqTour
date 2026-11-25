package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k3w implements l3w {
    public final tjf a;
    public final tfg b;
    public final int c;
    public final int d;
    public final boolean e;
    public final fyv f;
    public final w2w g;
    public final float h;

    public /* synthetic */ k3w(tjf tjfVar, tfg tfgVar, int i, int i2, float f, int i3) {
        this(tjfVar, tfgVar, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2, false, null, null, (i3 & 128) != 0 ? 0.6f : f);
    }

    public static k3w b(k3w k3wVar, boolean z, fyv fyvVar, w2w w2wVar, int i) {
        tjf tjfVar = k3wVar.a;
        tfg tfgVar = k3wVar.b;
        int i2 = k3wVar.c;
        int i3 = k3wVar.d;
        if ((i & 16) != 0) {
            z = k3wVar.e;
        }
        boolean z2 = z;
        if ((i & 32) != 0) {
            fyvVar = k3wVar.f;
        }
        fyv fyvVar2 = fyvVar;
        if ((i & 64) != 0) {
            w2wVar = k3wVar.g;
        }
        float f = k3wVar.h;
        k3wVar.getClass();
        tjfVar.getClass();
        tfgVar.getClass();
        return new k3w(tjfVar, tfgVar, i2, i3, z2, fyvVar2, w2wVar, f);
    }

    @Override // defpackage.l3w
    public final tfg a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k3w)) {
            return false;
        }
        k3w k3wVar = (k3w) obj;
        return Intrinsics.f(this.a, k3wVar.a) && Intrinsics.f(this.b, k3wVar.b) && this.c == k3wVar.c && this.d == k3wVar.d && this.e == k3wVar.e && Intrinsics.f(this.f, k3wVar.f) && this.g == k3wVar.g && Float.compare(this.h, k3wVar.h) == 0;
    }

    @Override // defpackage.l3w
    public final tjf getHeader() {
        return this.a;
    }

    public final int hashCode() {
        int iB = jg3.b(d6e.a(this.d, d6e.a(this.c, fbu.b(this.a.hashCode() * 31, 31, this.b.b), 31), 31), 31, this.e);
        fyv fyvVar = this.f;
        int iHashCode = (iB + (fyvVar == null ? 0 : fyvVar.hashCode())) * 31;
        w2w w2wVar = this.g;
        return Float.hashCode(this.h) + ((iHashCode + (w2wVar != null ? w2wVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ready(header=");
        sb.append(this.a);
        sb.append(", destinations=");
        sb.append(this.b);
        sb.append(", itemCount=");
        h18.o(this.c, this.d, ", initialPage=", ", showShareLoading=", sb);
        sb.append(this.e);
        sb.append(", assetCaptureRequest=");
        sb.append(this.f);
        sb.append(", toast=");
        sb.append(this.g);
        sb.append(", aspectRatio=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }

    public k3w(tjf tjfVar, tfg tfgVar, int i, int i2, boolean z, fyv fyvVar, w2w w2wVar, float f) {
        tjfVar.getClass();
        tfgVar.getClass();
        this.a = tjfVar;
        this.b = tfgVar;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = fyvVar;
        this.g = w2wVar;
        this.h = f;
    }
}
