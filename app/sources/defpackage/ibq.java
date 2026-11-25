package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ibq extends xp implements y3e {
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        yaq yaqVar = (yaq) obj;
        Set set = (Set) obj2;
        jbq jbqVar = (jbq) this.receiver;
        jbqVar.getClass();
        if (yaqVar == null) {
            return ebq.a;
        }
        if (!(yaqVar instanceof waq)) {
            if (yaqVar.equals(xaq.a)) {
                return gbq.a;
            }
            if (yaqVar.equals(vaq.a)) {
                return dbq.a;
            }
            k530.a();
            return null;
        }
        waq waqVar = (waq) yaqVar;
        String str = waqVar.a;
        ArrayList<iaq> arrayList = waqVar.b;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        for (iaq iaqVar : arrayList) {
            long j = iaqVar.a;
            String str2 = iaqVar.c;
            String str3 = iaqVar.d;
            y5q y5qVar = iaqVar.b;
            sxo sxoVar = iaqVar.e;
            boolean zContains = set.contains(Long.valueOf(sxoVar.a));
            y5q y5qVar2 = iaqVar.b;
            arrayList2.add(new jaq(j, str2, str3, y5qVar, sxoVar, zContains, y5qVar2 != null ? y5qVar2.a != jbqVar.j : false));
        }
        return new fbq(str, isg.c0(arrayList2), jbqVar.d.k(), waqVar.c);
    }
}
