package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lvq4;", "Lw7l;", "Lxq4;", "denali_compose_release"}, k = 1, mv = {2, 4, 0}, xi = 48)
final /* data */ class vq4 extends w7l {
    public final float c;
    public final rwv d;
    public final boolean e;
    public final long f;
    public final long g;

    public vq4(float f, rwv rwvVar, boolean z, long j, long j2) {
        this.c = f;
        this.d = rwvVar;
        this.e = z;
        this.f = j;
        this.g = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vq4)) {
            return false;
        }
        vq4 vq4Var = (vq4) obj;
        if (!fp9.b(this.c, vq4Var.c) || !this.d.equals(vq4Var.d) || this.e != vq4Var.e) {
            return false;
        }
        long j = vq4Var.f;
        int i = vz4.k;
        return l610.a(this.f, j) && l610.a(this.g, vq4Var.g);
    }

    public final int hashCode() {
        int iB = jg3.b((this.d.hashCode() + (Float.hashCode(this.c) * 31)) * 31, 31, this.e);
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Long.hashCode(this.g) + u.b(iB, 31, this.f);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new xq4(this.c, this.d, this.f, this.g);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "clippedShadow";
        v52 v52Var = logVar.c;
        v52Var.c(new fp9(this.c), "elevation");
        v52Var.c(this.d, "shape");
        v52Var.c(Boolean.valueOf(this.e), "clip");
        v52Var.c(new vz4(this.f), "ambientColor");
        v52Var.c(new vz4(this.g), "spotColor");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        xq4 xq4Var = (xq4) n7lVar;
        xq4Var.getClass();
        xq4Var.r = this.c;
        rwv rwvVar = this.d;
        xq4Var.s = rwvVar;
        xq4Var.t = this.f;
        xq4Var.u = this.g;
        gt3 gt3Var = xq4Var.v;
        if (!Intrinsics.f(xq4Var.w, rwvVar)) {
            gt3Var.c1();
            return;
        }
        if (fp9.b(xq4Var.x, xq4Var.r)) {
            long j = xq4Var.y;
            long j2 = xq4Var.t;
            int i = vz4.k;
            if (l610.a(j, j2) && l610.a(xq4Var.z, xq4Var.u)) {
                return;
            }
        }
        hzg.y(gt3Var);
    }

    public final String toString() {
        String strC = fp9.c(this.c);
        String strI = vz4.i(this.f);
        String strI2 = vz4.i(this.g);
        StringBuilder sb = new StringBuilder("ClippedShadowElement(elevation=");
        sb.append(strC);
        sb.append(", shape=");
        sb.append(this.d);
        sb.append(", clip=");
        jg3.n(", ambientColor=", strI, ", spotColor=", sb, this.e);
        return u.p(sb, strI2, ")");
    }
}
