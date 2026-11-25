package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bfl {
    public static final bfl h;
    public final tfg a;
    public final q0u b;
    public final tfg c;
    public final tfg d;
    public final boolean e;
    public final r0u f;
    public final Integer g;

    static {
        r0u r0uVarF0 = iaj.f0(y9a.b);
        h = new bfl(isg.G(r0uVarF0), new q0u(r0uVarF0.a));
    }

    public bfl(tfg tfgVar, q0u q0uVar) {
        Object next;
        ouq ouqVar;
        tfgVar.getClass();
        this.a = tfgVar;
        this.b = q0uVar;
        ArrayList arrayList = new ArrayList();
        for (Object obj : tfgVar) {
            if (!((r0u) obj).f) {
                arrayList.add(obj);
            }
        }
        tfg tfgVarC0 = isg.c0(arrayList);
        this.c = tfgVarC0;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, tfgVarC0));
        Iterator<E> it = tfgVarC0.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                this.d = isg.c0(CollectionsKt.B0(arrayList2, new lff((byte) 27)));
                this.e = this.c.b.size() > 1;
                Iterator<E> it2 = this.a.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!q0u.a(((r0u) next).a, this.b));
                r0u r0uVar = (r0u) next;
                this.f = r0uVar;
                this.g = r0uVar != null ? Integer.valueOf(this.a.b.indexOf(r0uVar)) : null;
                return;
            }
            Object next2 = it.next();
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            r0u r0uVar2 = (r0u) next2;
            List list = r0uVar2.d;
            ArrayList arrayList3 = new ArrayList(jz4.q(10, list));
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((cci) it3.next()).a);
            }
            tfg tfgVarC1 = isg.c0(arrayList3);
            int i3 = afl.a[r0uVar2.e.ordinal()];
            if (i3 == 1) {
                ouqVar = ouq.ROUTE_LINE;
            } else if (i3 == 2) {
                ouqVar = ouq.ROUTE_LINE_CUSTOM_ROUTE_1;
            } else if (i3 == 3) {
                ouqVar = ouq.ROUTE_LINE_CUSTOM_ROUTE_2;
            } else if (i3 == 4) {
                ouqVar = ouq.ROUTE_LINE_CUSTOM_ROUTE_3;
            } else {
                if (i3 != 5) {
                    k530.a();
                    throw null;
                }
                ouqVar = ouq.ROUTE_LINE_CUSTOM_ROUTE_4;
            }
            q0u q0uVar2 = this.b;
            arrayList2.add(new y2u(i, tfgVarC1, ouqVar, q0uVar2 == null ? false : q0u.b(q0uVar2.a, r0uVar2.a)));
            i = i2;
        }
    }

    public static bfl a(bfl bflVar, tfg tfgVar, q0u q0uVar, int i) {
        if ((i & 1) != 0) {
            tfgVar = bflVar.a;
        }
        if ((i & 2) != 0) {
            q0uVar = bflVar.b;
        }
        bflVar.getClass();
        tfgVar.getClass();
        return new bfl(tfgVar, q0uVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bfl)) {
            return false;
        }
        bfl bflVar = (bfl) obj;
        return Intrinsics.f(this.a, bflVar.a) && Intrinsics.f(this.b, bflVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.b.hashCode() * 31;
        q0u q0uVar = this.b;
        return iHashCode + (q0uVar == null ? 0 : Long.hashCode(q0uVar.a));
    }

    public final String toString() {
        return "MultiSegmentViewState(routes=" + this.a + ", selectedRouteId=" + this.b + ")";
    }
}
