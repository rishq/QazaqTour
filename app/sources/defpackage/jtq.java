package defpackage;

import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jtq {
    public final List a;
    public final List b;
    public final ulq c;
    public final Long d;
    public final Long e;
    public final vg8 f;
    public final boolean g;
    public final boolean h;
    public final n3l i;
    public final pd10 j;
    public final ArrayList k;
    public final ilq l;
    public final Integer m;
    public final v2y n;
    public final v2y o;

    public jtq(List list, List list2, ulq ulqVar, Long l, Long l2, vg8 vg8Var, boolean z, boolean z2, n3l n3lVar, pd10 pd10Var) {
        Object next;
        Object next2;
        list.getClass();
        list2.getClass();
        vg8Var.getClass();
        this.a = list;
        this.b = list2;
        this.c = ulqVar;
        this.d = l;
        this.e = l2;
        this.f = vg8Var;
        this.g = z;
        this.h = z2;
        this.i = n3lVar;
        this.j = pd10Var;
        ArrayList arrayListS0 = CollectionsKt.s0(list, list2);
        this.k = arrayListS0;
        Iterator it = arrayListS0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!ulq.a(((ilq) next).a, this.c));
        this.l = (ilq) next;
        Iterator it2 = this.a.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!ulq.a(((ilq) next2).a, this.c));
        ilq ilqVar = (ilq) next2;
        this.m = ilqVar != null ? Integer.valueOf(this.a.indexOf(ilqVar)) : null;
        final byte b = 0;
        this.n = myh.b(new Function0(this) { // from class: itq
            public final /* synthetic */ jtq c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                pd10 pd10Var2;
                byte b2 = b;
                jtq jtqVar = this.c;
                switch (b2) {
                    case 0:
                        ulq ulqVar2 = jtqVar.c;
                        Integer num = jtqVar.m;
                        if (ulqVar2 == null || num == null) {
                            return null;
                        }
                        return new gso(num.intValue() + 1, jtqVar.a.size(), R.plurals.x_out_of_y, true);
                    default:
                        if (jtqVar.l != null || (pd10Var2 = jtqVar.j) == null) {
                            return null;
                        }
                        ilq ilqVar2 = pd10Var2.a;
                        return new jlq(ilqVar2.a, ilqVar2.b, ilqVar2.d, pd10Var2.b, jtqVar.h);
                }
            }
        });
        final byte b2 = 1;
        this.o = myh.b(new Function0(this) { // from class: itq
            public final /* synthetic */ jtq c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                pd10 pd10Var2;
                byte b3 = b2;
                jtq jtqVar = this.c;
                switch (b3) {
                    case 0:
                        ulq ulqVar2 = jtqVar.c;
                        Integer num = jtqVar.m;
                        if (ulqVar2 == null || num == null) {
                            return null;
                        }
                        return new gso(num.intValue() + 1, jtqVar.a.size(), R.plurals.x_out_of_y, true);
                    default:
                        if (jtqVar.l != null || (pd10Var2 = jtqVar.j) == null) {
                            return null;
                        }
                        ilq ilqVar2 = pd10Var2.a;
                        return new jlq(ilqVar2.a, ilqVar2.b, ilqVar2.d, pd10Var2.b, jtqVar.h);
                }
            }
        });
    }

    public static jtq a(jtq jtqVar, List list, List list2, ulq ulqVar, Long l, Long l2, vg8 vg8Var, boolean z, boolean z2, n3l n3lVar, pd10 pd10Var, int i) {
        if ((i & 1) != 0) {
            list = jtqVar.a;
        }
        List list3 = list;
        if ((i & 2) != 0) {
            list2 = jtqVar.b;
        }
        List list4 = list2;
        if ((i & 4) != 0) {
            ulqVar = jtqVar.c;
        }
        ulq ulqVar2 = ulqVar;
        if ((i & 8) != 0) {
            l = jtqVar.d;
        }
        Long l3 = l;
        Long l4 = (i & 16) != 0 ? jtqVar.e : l2;
        vg8 vg8Var2 = (i & 32) != 0 ? jtqVar.f : vg8Var;
        boolean z3 = (i & 64) != 0 ? jtqVar.g : z;
        boolean z4 = (i & 128) != 0 ? jtqVar.h : z2;
        n3l n3lVar2 = (i & 256) != 0 ? jtqVar.i : n3lVar;
        pd10 pd10Var2 = (i & 512) != 0 ? jtqVar.j : pd10Var;
        jtqVar.getClass();
        list3.getClass();
        list4.getClass();
        vg8Var2.getClass();
        return new jtq(list3, list4, ulqVar2, l3, l4, vg8Var2, z3, z4, n3lVar2, pd10Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jtq)) {
            return false;
        }
        jtq jtqVar = (jtq) obj;
        return Intrinsics.f(this.a, jtqVar.a) && Intrinsics.f(this.b, jtqVar.b) && Intrinsics.f(this.c, jtqVar.c) && Intrinsics.f(this.d, jtqVar.d) && Intrinsics.f(this.e, jtqVar.e) && Intrinsics.f(this.f, jtqVar.f) && this.g == jtqVar.g && this.h == jtqVar.h && Intrinsics.f(this.i, jtqVar.i) && Intrinsics.f(this.j, jtqVar.j);
    }

    public final int hashCode() {
        int iB = fbu.b(this.a.hashCode() * 31, 31, this.b);
        ulq ulqVar = this.c;
        int iHashCode = (iB + (ulqVar == null ? 0 : Long.hashCode(ulqVar.a))) * 31;
        Long l = this.d;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.e;
        int iB2 = jg3.b(jg3.b((this.f.hashCode() + ((iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31)) * 31, 31, this.g), 31, this.h);
        n3l n3lVar = this.i;
        int iHashCode3 = (iB2 + (n3lVar == null ? 0 : Double.hashCode(n3lVar.a))) * 31;
        pd10 pd10Var = this.j;
        return iHashCode3 + (pd10Var != null ? pd10Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbX = rr4.x("PoisViewState(onTrailPois=", ", offTrailPois=", ", selectedPoiId=", this.a, this.b);
        sbX.append(this.c);
        sbX.append(", trailId=");
        sbX.append(this.d);
        sbX.append(", customRouteCanonicalId=");
        sbX.append(this.e);
        sbX.append(", debugPoiState=");
        sbX.append(this.f);
        sbX.append(", isNavigatorStarted=");
        cy3.r(", isMetric=", ", distanceToSelectedPoi=", sbX, this.g, this.h);
        sbX.append(this.i);
        sbX.append(", upcomingPoi=");
        sbX.append(this.j);
        sbX.append(")");
        return sbX.toString();
    }
}
