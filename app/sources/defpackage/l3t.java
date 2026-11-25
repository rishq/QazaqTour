package defpackage;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l3t {
    public static final Duration a;

    static {
        Duration durationOfDays = Duration.ofDays(28L);
        durationOfDays.getClass();
        a = durationOfDays;
    }

    public static no5 a(tpa tpaVar) {
        tpaVar.getClass();
        Long l = tpaVar.e;
        if (l != null) {
            long jLongValue = l.longValue();
            so5 so5Var = to5.Companion;
            String str = tpaVar.b;
            so5Var.getClass();
            to5 to5VarA = so5.a(str);
            if (to5VarA != null) {
                vie vieVar = new vie(tpaVar.c, tpaVar.d, (n3l) null);
                Long lValueOf = Long.valueOf(tpaVar.a);
                Long l2 = tpaVar.i;
                Long l3 = tpaVar.h;
                return new no5(to5VarA, vieVar, jLongValue, lValueOf, l2, l3 != null ? new k7f(l3.longValue()) : null, 8);
            }
        }
        return null;
    }

    public static ArrayList b(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            no5 no5VarA = a((tpa) it.next());
            if (no5VarA != null) {
                arrayList.add(no5VarA);
            }
        }
        return arrayList;
    }

    public static tpa c(f7f f7fVar) {
        spa spaVar;
        rpa rpaVar;
        f7fVar.getClass();
        so5 so5Var = to5.Companion;
        String str = f7fVar.e;
        so5Var.getClass();
        to5 to5VarA = so5.a(str);
        if (to5VarA == null) {
            return null;
        }
        String attributeUid = to5VarA.getAttributeUid();
        double d = f7fVar.f;
        double d2 = f7fVar.g;
        Instant instantP = mri.P(f7fVar.h);
        Long lValueOf = instantP != null ? Long.valueOf(instantP.toEpochMilli()) : null;
        Long lValueOf2 = Long.valueOf(f7fVar.a);
        j7f j7fVar = f7fVar.b;
        if (j7fVar != null) {
            int i = k3t.a[j7fVar.ordinal()];
            if (i == 1) {
                spaVar = spa.UserGroundReport;
            } else {
                if (i != 2) {
                    k530.a();
                    return null;
                }
                spaVar = spa.DsGroundReport;
            }
        } else {
            spaVar = null;
        }
        Long l = f7fVar.c;
        Long l2 = f7fVar.d;
        Long l3 = f7fVar.j;
        Long l4 = f7fVar.k;
        Instant instantP2 = mri.P(f7fVar.i);
        Long lValueOf3 = instantP2 != null ? Long.valueOf(instantP2.toEpochMilli()) : null;
        c7f c7fVar = f7fVar.l;
        if (c7fVar == null) {
            rpaVar = null;
        } else {
            if (k3t.b[c7fVar.ordinal()] != 1) {
                k530.a();
                return null;
            }
            rpaVar = rpa.PublicLandPartner;
        }
        return new tpa(attributeUid, d, d2, lValueOf, lValueOf2, spaVar, l, l2, l3, l4, lValueOf3, rpaVar, 1);
    }

    public static ArrayList d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            no5 no5Var = (no5) it.next();
            no5Var.getClass();
            String attributeUid = no5Var.a.getAttributeUid();
            vie vieVar = no5Var.b;
            double d = vieVar.b;
            double d2 = vieVar.c;
            Instant instantOfEpochMilli = Instant.ofEpochMilli(no5Var.c);
            instantOfEpochMilli.getClass();
            String string = instantOfEpochMilli.toString();
            string.getClass();
            arrayList2.add(new ro5(attributeUid, d, d2, string));
        }
        return arrayList2;
    }
}
