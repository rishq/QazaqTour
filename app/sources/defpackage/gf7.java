package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gf7 implements kf7 {
    public final long a;
    public final tfg b;
    public final List c;
    public final pau d;
    public final t1u e;
    public final List f;

    public gf7(long j, tfg tfgVar, List list, pau pauVar, t1u t1uVar, List list2) {
        tfgVar.getClass();
        list.getClass();
        pauVar.getClass();
        list2.getClass();
        this.a = j;
        this.b = tfgVar;
        this.c = list;
        this.d = pauVar;
        this.e = t1uVar;
        this.f = list2;
    }

    public static gf7 d(gf7 gf7Var, long j) {
        tfg tfgVar = gf7Var.b;
        List list = gf7Var.c;
        pau pauVar = gf7Var.d;
        t1u t1uVar = gf7Var.e;
        List list2 = gf7Var.f;
        tfgVar.getClass();
        list.getClass();
        pauVar.getClass();
        list2.getClass();
        return new gf7(j, tfgVar, list, pauVar, t1uVar, list2);
    }

    @Override // defpackage.kf7
    public final tfg b() {
        return isg.G(new gd7(this.b));
    }

    @Override // defpackage.kf7
    public final z1o c() {
        return new z1o(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gf7)) {
            return false;
        }
        gf7 gf7Var = (gf7) obj;
        return z1o.d(this.a, gf7Var.a) && Intrinsics.f(this.b, gf7Var.b) && Intrinsics.f(this.c, gf7Var.c) && this.d == gf7Var.d && Intrinsics.f(this.e, gf7Var.e) && Intrinsics.f(this.f, gf7Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + fbu.b(fbu.b(Long.hashCode(this.a) * 31, 31, this.b.b), 31, this.c)) * 31;
        t1u t1uVar = this.e;
        return this.f.hashCode() + ((iHashCode + (t1uVar == null ? 0 : t1uVar.hashCode())) * 31);
    }

    public final String toString() {
        return "QuickActionMenuViewState(screenFixedManualOffset=" + z1o.k(this.a) + ", menuItems=" + this.b + ", locations=" + this.c + ", routingMode=" + this.d + ", currentRouteMetadata=" + this.e + ", segments=" + this.f + ")";
    }
}
