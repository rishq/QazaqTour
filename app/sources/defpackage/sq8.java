package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sq8 implements ouw, nmg {
    public final euw a;
    public final List b;
    public final Function0 c;
    public final zk60 d;

    public sq8(euw euwVar, List list, eco ecoVar, zk60 zk60Var) {
        euwVar.getClass();
        list.getClass();
        ecoVar.getClass();
        zk60Var.getClass();
        this.a = euwVar;
        this.b = list;
        this.c = ecoVar;
        this.d = zk60Var;
    }

    @Override // defpackage.nmg
    public final qao a(List list) {
        wax waxVar;
        qao qaoVar = qao.b;
        list.getClass();
        if (!((Boolean) this.c.invoke()).booleanValue()) {
            return qaoVar;
        }
        List list2 = list;
        int i = 10;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            a1s a1sVar = (a1s) it.next();
            a1sVar.getClass();
            String strD = a1sVar.a().d();
            String strF = a1sVar.a().f();
            String strF2 = a1sVar.getParent().f();
            String name = a1sVar.getName();
            Long lValueOf = Long.valueOf(a1sVar.t());
            Long lJ = a1sVar.j();
            Long lValueOf2 = Long.valueOf(lJ != null ? lJ.longValue() : 0L);
            utw utwVarJ = nw4.J(a1sVar.getStatus());
            List listK = a1sVar.K();
            qao qaoVar2 = qaoVar;
            ArrayList arrayList2 = new ArrayList(jz4.q(i, listK));
            Iterator it2 = listK.iterator();
            while (it2.hasNext()) {
                luw luwVar = (luw) it2.next();
                luwVar.getClass();
                String name2 = luwVar.getName();
                Iterator it3 = it2;
                Long lValueOf3 = Long.valueOf(luwVar.b());
                Map attributes = luwVar.getAttributes();
                List list3 = list2;
                Iterator it4 = it;
                ArrayList arrayList3 = new ArrayList(attributes.size());
                Iterator it5 = attributes.entrySet().iterator();
                while (it5.hasNext()) {
                    Map.Entry entry = (Map.Entry) it5.next();
                    arrayList3.add(new ka2((String) entry.getKey(), entry.getValue().toString()));
                    it5 = it5;
                    a1sVar = a1sVar;
                }
                arrayList2.add(new juw(name2, lValueOf3, arrayList3));
                it2 = it3;
                list2 = list3;
                it = it4;
            }
            List list4 = list2;
            Iterator it6 = it;
            a1s a1sVar2 = a1sVar;
            Map attributes2 = a1sVar2.getAttributes();
            ArrayList arrayList4 = new ArrayList(attributes2.size());
            for (Map.Entry entry2 : attributes2.entrySet()) {
                arrayList4.add(new ka2((String) entry2.getKey(), entry2.getValue().toString()));
            }
            List links = a1sVar2.getLinks();
            ArrayList arrayList5 = new ArrayList(jz4.q(10, links));
            Iterator it7 = links.iterator();
            while (it7.hasNext()) {
                zuw zuwVar = (zuw) it7.next();
                zuwVar.getClass();
                String strF3 = zuwVar.a().f();
                String strD2 = zuwVar.a().d();
                Map attributes3 = zuwVar.getAttributes();
                Iterator it8 = it7;
                ArrayList arrayList6 = arrayList4;
                ArrayList arrayList7 = new ArrayList(attributes3.size());
                Iterator it9 = attributes3.entrySet().iterator();
                while (it9.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it9.next();
                    arrayList7.add(new ka2((String) entry3.getKey(), entry3.getValue().toString()));
                    it9 = it9;
                    arrayList2 = arrayList2;
                    zuwVar = zuwVar;
                }
                arrayList5.add(new edi(strF3, strD2, arrayList7, Boolean.valueOf(zuwVar.a().a())));
                it7 = it8;
                arrayList4 = arrayList6;
            }
            arrayList.add(new xtw(strD, strF, strF2, name, lValueOf, lValueOf2, utwVarJ, arrayList2, arrayList4, arrayList5));
            qaoVar = qaoVar2;
            list2 = list4;
            it = it6;
            i = 10;
        }
        qao qaoVar3 = qaoVar;
        List list5 = list2;
        euw euwVar = this.a;
        euwVar.getClass();
        try {
            oz4.w((ConcurrentLinkedQueue) euwVar.e, arrayList);
            waxVar = wax.SUCCESS;
        } catch (Throwable unused) {
            waxVar = wax.FAILURE;
        }
        byte b = 1;
        Continuation continuation = null;
        if (waxVar == wax.SUCCESS) {
            List list6 = this.b;
            if (!list6.isEmpty()) {
                ArrayList arrayList8 = new ArrayList();
                for (Object obj : list5) {
                    if (!((a1s) obj).getAttributes().containsKey("emb.private")) {
                        arrayList8.add(obj);
                    }
                }
                this.d.e(list6, new cp8(arrayList8, continuation, b));
            }
        }
        int i2 = rq8.a[waxVar.ordinal()];
        if (i2 == 1) {
            return qaoVar3;
        }
        if (i2 == 2) {
            return qao.a;
        }
        k530.a();
        return null;
    }
}
