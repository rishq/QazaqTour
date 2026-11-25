package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sht {
    public static het a(h8h h8hVar, vq10 vq10Var) {
        jet jetVar;
        z62 z62Var;
        rrt rrtVar;
        Long l;
        h8hVar.getClass();
        List list = h8hVar.b;
        hht hhtVar = h8hVar.a;
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new iyr(((xnt) it.next()).getRatingReasonUid()));
        }
        List list3 = h8hVar.c;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list3));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new rnp(((unt) it2.next()).getParkingConditionUid()));
        }
        List<snt> list4 = h8hVar.d;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, list4));
        for (snt sntVar : list4) {
            arrayList3.add(new rzn(sntVar.c, sntVar.b));
        }
        List<fot> list5 = h8hVar.e;
        ArrayList arrayList4 = new ArrayList(jz4.q(10, list5));
        for (fot fotVar : list5) {
            arrayList4.add(new dot(fotVar.c, fotVar.e, fotVar.d, fotVar.f, fotVar.b));
        }
        List list6 = h8hVar.g;
        ArrayList arrayList5 = new ArrayList(jz4.q(10, list6));
        Iterator it3 = list6.iterator();
        while (it3.hasNext()) {
            arrayList5.add(new uf9(((hra) it3.next()).getDifficultyReasonUid()));
        }
        long j = hhtVar.c;
        String str = hhtVar.g;
        if (str == null) {
            str = "";
        }
        String str2 = hhtVar.i;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = hhtVar.h;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = hhtVar.j;
        int i = hhtVar.k;
        fht fhtVar = hhtVar.o;
        if (fhtVar != null) {
            String str5 = fhtVar.a;
            String str6 = fhtVar.b;
            jetVar = (str5 == null || StringsKt.T(str5) || str6 == null || StringsKt.T(str6)) ? null : new jet(str5, str6);
        } else {
            str = str;
            jetVar = null;
        }
        eht ehtVar = hhtVar.p;
        if (ehtVar == null || (l = ehtVar.a) == null) {
            z62Var = null;
        } else {
            long jLongValue = l.longValue();
            String str7 = ehtVar.b;
            String str8 = str7 == null ? "" : str7;
            String str9 = ehtVar.c;
            String str10 = str9 == null ? "" : str9;
            th6 th6Var = vh6.Companion;
            String str11 = ehtVar.d;
            th6Var.getClass();
            z62Var = new z62(jLongValue, str8, str10, th6.a(str11));
        }
        j2l j2lVar = new j2l(hhtVar.d, hhtVar.e);
        Integer num = hhtVar.l;
        boolean z = hhtVar.m;
        String str12 = hhtVar.n;
        ght ghtVar = hhtVar.q;
        if (ghtVar != null) {
            Integer num2 = ghtVar.a;
            rrtVar = new rrt(num2 != null ? num2.intValue() : 0, Intrinsics.f(ghtVar.b, bmt.e.b.Upvote.getApiValue()));
            j = j;
        } else {
            rrtVar = null;
        }
        vgt vgtVar = new vgt(j, str, str2, str3, null, null, str4, i, jetVar, arrayList3, arrayList4, z62Var, vq10Var, j2lVar, arrayList, arrayList2, arrayList5, num, z, str12, rrtVar);
        hqt hqtVar = h8hVar.f;
        dqt dqtVar = hqtVar != null ? new dqt(hqtVar.d, hqtVar.c) : null;
        long j2 = hhtVar.a;
        Long l2 = hhtVar.b;
        return new het(j2, l2 != null ? new bot(l2.longValue()) : null, vgtVar, dqtVar);
    }
}
