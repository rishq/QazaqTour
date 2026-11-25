package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gt7 implements ht7 {
    public final jg7 a;
    public final br7 b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;
    public final int g;
    public final boolean h;
    public final uz i;
    public final boolean j;
    public final List k;
    public final boolean l;

    public gt7(jg7 jg7Var, br7 br7Var, List list, List list2, List list3, List list4, int i, boolean z, uz uzVar, boolean z2, List list5, boolean z3) {
        br7Var.getClass();
        list.getClass();
        list2.getClass();
        list4.getClass();
        this.a = jg7Var;
        this.b = br7Var;
        this.c = list;
        this.d = list2;
        this.e = list3;
        this.f = list4;
        this.g = i;
        this.h = z;
        this.i = uzVar;
        this.j = z2;
        this.k = list5;
        this.l = z3;
    }

    public static gt7 c(gt7 gt7Var, List list) {
        jg7 jg7Var = gt7Var.a;
        br7 br7Var = gt7Var.b;
        List list2 = gt7Var.c;
        List list3 = gt7Var.d;
        List list4 = gt7Var.e;
        List list5 = gt7Var.f;
        int i = gt7Var.g;
        boolean z = gt7Var.h;
        uz uzVar = gt7Var.i;
        boolean z2 = gt7Var.j;
        boolean z3 = gt7Var.l;
        br7Var.getClass();
        list2.getClass();
        list3.getClass();
        list5.getClass();
        return new gt7(jg7Var, br7Var, list2, list3, list4, list5, i, z, uzVar, z2, list, z3);
    }

    @Override // defpackage.ht7
    public final jg7 a() {
        return this.a;
    }

    @Override // defpackage.ht7
    public final br7 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gt7)) {
            return false;
        }
        gt7 gt7Var = (gt7) obj;
        return this.a == gt7Var.a && Intrinsics.f(this.b, gt7Var.b) && Intrinsics.f(this.c, gt7Var.c) && Intrinsics.f(this.d, gt7Var.d) && this.e.equals(gt7Var.e) && Intrinsics.f(this.f, gt7Var.f) && this.g == gt7Var.g && this.h == gt7Var.h && this.i == gt7Var.i && this.j == gt7Var.j && Intrinsics.f(this.k, gt7Var.k) && this.l == gt7Var.l;
    }

    public final int hashCode() {
        jg7 jg7Var = this.a;
        int iB = jg3.b(d6e.a(this.g, fbu.b(fbu.b(fbu.b(fbu.b((this.b.hashCode() + ((jg7Var == null ? 0 : jg7Var.hashCode()) * 31)) * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31), 31, this.h);
        uz uzVar = this.i;
        int iB2 = jg3.b((iB + (uzVar == null ? 0 : uzVar.hashCode())) * 31, 31, this.j);
        List list = this.k;
        return Boolean.hashCode(this.l) + ((iB2 + (list != null ? list.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Success(trace=");
        sb.append(this.a);
        sb.append(", cachedState=");
        sb.append(this.b);
        sb.append(", cachedLineSegments=");
        rr4.C(sb, this.c, ", updatedLineSegments=", this.d, ", updatedHandles=");
        rr4.C(sb, this.e, ", alerts=", this.f, ", ringAnimationAtHandleIndex=");
        sb.append(this.g);
        sb.append(", shouldAnimateLastPolyline=");
        sb.append(this.h);
        sb.append(", activityType=");
        sb.append(this.i);
        sb.append(", shouldClearSecondaryPolyline=");
        sb.append(this.j);
        sb.append(", cachedRoutes=");
        sb.append(this.k);
        sb.append(", shouldUpdateSelectedRouteSegments=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }
}
