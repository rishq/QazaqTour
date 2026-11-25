package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vy6 {
    public final Long a;
    public final qx6 b;
    public final ay6 c;
    public final vok d;
    public final n3l e;
    public final wu9 f;
    public final tfg g;
    public final tfg h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final vx6 l;
    public final boolean m;
    public final boolean n;

    public vy6(Long l, qx6 qx6Var, ay6 ay6Var, vok vokVar, n3l n3lVar, wu9 wu9Var, tfg tfgVar, tfg tfgVar2, boolean z, boolean z2, boolean z3, vx6 vx6Var, boolean z4) {
        vokVar.getClass();
        this.a = l;
        this.b = qx6Var;
        this.c = ay6Var;
        this.d = vokVar;
        this.e = n3lVar;
        this.f = wu9Var;
        this.g = tfgVar;
        this.h = tfgVar2;
        this.i = z;
        this.j = z2;
        this.k = z3;
        this.l = vx6Var;
        this.m = z4;
        this.n = !tfgVar2.equals(tfgVar);
    }

    public static vy6 a(vy6 vy6Var, Long l, qx6 qx6Var, ay6 ay6Var, vok vokVar, n3l n3lVar, wu9 wu9Var, tfg tfgVar, tfg tfgVar2, boolean z, boolean z2, boolean z3, vx6 vx6Var, boolean z4, int i) {
        if ((i & 1) != 0) {
            l = vy6Var.a;
        }
        Long l2 = l;
        qx6 qx6Var2 = (i & 2) != 0 ? vy6Var.b : qx6Var;
        ay6 ay6Var2 = (i & 4) != 0 ? vy6Var.c : ay6Var;
        vok vokVar2 = (i & 8) != 0 ? vy6Var.d : vokVar;
        n3l n3lVar2 = (i & 16) != 0 ? vy6Var.e : n3lVar;
        wu9 wu9Var2 = (i & 32) != 0 ? vy6Var.f : wu9Var;
        tfg tfgVar3 = (i & 64) != 0 ? vy6Var.g : tfgVar;
        tfg tfgVar4 = (i & 128) != 0 ? vy6Var.h : tfgVar2;
        boolean z5 = (i & 256) != 0 ? vy6Var.i : z;
        boolean z6 = (i & 512) != 0 ? vy6Var.j : z2;
        boolean z7 = (i & 1024) != 0 ? vy6Var.k : z3;
        vx6 vx6Var2 = (i & 2048) != 0 ? vy6Var.l : vx6Var;
        boolean z8 = (i & 4096) != 0 ? vy6Var.m : z4;
        vy6Var.getClass();
        vokVar2.getClass();
        return new vy6(l2, qx6Var2, ay6Var2, vokVar2, n3lVar2, wu9Var2, tfgVar3, tfgVar4, z5, z6, z7, vx6Var2, z8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy6)) {
            return false;
        }
        vy6 vy6Var = (vy6) obj;
        return Intrinsics.f(this.a, vy6Var.a) && this.b.equals(vy6Var.b) && this.c.equals(vy6Var.c) && this.d == vy6Var.d && Intrinsics.f(this.e, vy6Var.e) && Intrinsics.f(this.f, vy6Var.f) && this.g.equals(vy6Var.g) && this.h.equals(vy6Var.h) && this.i == vy6Var.i && this.j == vy6Var.j && this.k == vy6Var.k && this.l == vy6Var.l && this.m == vy6Var.m;
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + ((l == null ? 0 : l.hashCode()) * 31)) * 31)) * 31)) * 31;
        n3l n3lVar = this.e;
        int iHashCode2 = (iHashCode + (n3lVar == null ? 0 : Double.hashCode(n3lVar.a))) * 31;
        wu9 wu9Var = this.f;
        int iB = jg3.b(jg3.b(jg3.b(fbu.b(fbu.b((iHashCode2 + (wu9Var == null ? 0 : Long.hashCode(wu9Var.b))) * 31, 31, this.g.b), 31, this.h.b), 31, this.i), 31, this.j), 31, this.k);
        vx6 vx6Var = this.l;
        return Boolean.hashCode(this.m) + ((iB + (vx6Var != null ? vx6Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CropRecordingViewState(remoteMapId=");
        sb.append(this.a);
        sb.append(", controlsViewState=");
        sb.append(this.b);
        sb.append(", mapViewState=");
        sb.append(this.c);
        sb.append(", measurementSystem=");
        sb.append(this.d);
        sb.append(", mapDistance=");
        sb.append(this.e);
        sb.append(", mapDuration=");
        sb.append(this.f);
        sb.append(", polylinesAll=");
        sb.append(this.g);
        sb.append(", polylinesCrop=");
        sb.append(this.h);
        sb.append(", showQuitDialog=");
        cy3.r(", showOfflineDialog=", ", showSaveDialog=", sb, this.i, this.j);
        sb.append(this.k);
        sb.append(", errorToast=");
        sb.append(this.l);
        sb.append(", isSaveLoading=");
        return u.m(")", sb, this.m);
    }
}
