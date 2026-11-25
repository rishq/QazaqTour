package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ysd extends xp implements a4e {
    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Object obj5 = ((gct) obj).b;
        Set set = (Set) obj2;
        Set set2 = (Set) obj3;
        ctd ctdVar = (ctd) this.receiver;
        ctdVar.getClass();
        Throwable thB = gct.b(obj5);
        if (thB != null) {
            tfj.k(ctdVar.g, "ForYouContentState", "Failed to load For You page", thB, null, null, 24);
            return utd.a;
        }
        tfg tfgVarC0 = (tfg) obj5;
        if (!set2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj6 : tfgVarC0.b) {
                if (!set2.contains(new a9v(((svo) obj6).c()))) {
                    arrayList.add(obj6);
                }
            }
            tfgVarC0 = isg.c0(arrayList);
        }
        return new ttd(tfgVarC0, ctdVar.d.k(), set);
    }
}
