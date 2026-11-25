package defpackage;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p90 {
    public final tfg a;
    public final tfg b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final r2m f;
    public final tfg g;

    public p90(tfg tfgVar, tfg tfgVar2, boolean z, boolean z2, boolean z3, r2m r2mVar) {
        this.a = tfgVar;
        this.b = tfgVar2;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = r2mVar;
        Collection collection = z ? tfgVar : null;
        Collection collection2 = collection == null ? y9a.b : collection;
        Iterable iterable = z2 ? tfgVar2 : null;
        this.g = isg.c0(CollectionsKt.B0(CollectionsKt.s0(collection2, iterable == null ? y9a.b : iterable), new gp6((byte) 11)));
    }

    public static p90 a(p90 p90Var, tfg tfgVar, tfg tfgVar2, boolean z, boolean z2, boolean z3, r2m r2mVar, int i) {
        if ((i & 1) != 0) {
            tfgVar = p90Var.a;
        }
        tfg tfgVar3 = tfgVar;
        if ((i & 2) != 0) {
            tfgVar2 = p90Var.b;
        }
        tfg tfgVar4 = tfgVar2;
        if ((i & 4) != 0) {
            z = p90Var.c;
        }
        boolean z4 = z;
        if ((i & 8) != 0) {
            z2 = p90Var.d;
        }
        boolean z5 = z2;
        if ((i & 16) != 0) {
            z3 = p90Var.e;
        }
        boolean z6 = z3;
        if ((i & 32) != 0) {
            r2mVar = p90Var.f;
        }
        r2m r2mVar2 = r2mVar;
        p90Var.getClass();
        tfgVar3.getClass();
        tfgVar4.getClass();
        r2mVar2.getClass();
        return new p90(tfgVar3, tfgVar4, z4, z5, z6, r2mVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p90)) {
            return false;
        }
        p90 p90Var = (p90) obj;
        return Intrinsics.f(this.a, p90Var.a) && Intrinsics.f(this.b, p90Var.b) && this.c == p90Var.c && this.d == p90Var.d && this.e == p90Var.e && Intrinsics.f(this.f, p90Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + jg3.b(jg3.b(jg3.b(fbu.b(this.a.b.hashCode() * 31, 31, this.b.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AlongTheTrailViewState(climbs=");
        sb.append(this.a);
        sb.append(", pois=");
        sb.append(this.b);
        sb.append(", showClimbs=");
        cy3.r(", showPois=", ", v2Treatment=", sb, this.c, this.d);
        sb.append(this.e);
        sb.append(", upsellVariant=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ p90() {
        this(isg.H(new i90[0]), isg.H(new j90[0]), false, false, false, p2m.a);
    }
}
