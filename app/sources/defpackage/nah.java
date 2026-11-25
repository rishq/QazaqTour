package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nah implements egh {
    public final a52 a;

    public nah(a52 a52Var) {
        this.a = a52Var;
    }

    public w8h a(k9h k9hVar) {
        k9hVar.getClass();
        w8h w8hVarF = l9h.f(k9hVar);
        ArrayList arrayList = new ArrayList(jz4.q(10, w8hVarF));
        Iterator it = w8hVarF.b.iterator();
        while (it.hasNext()) {
            Map map = l9h.g((k9h) it.next()).b;
            ArrayList arrayList2 = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList2.add(new bah(sjk.i(l9h.g((k9h) entry.getValue()), new Pair("component_type", l9h.b((String) entry.getKey())))));
            }
            arrayList.add((bah) CollectionsKt.U(arrayList2));
        }
        return new w8h(arrayList);
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        h9h h9hVarP = oo3.p(xh8Var);
        return ga20.j(h9hVarP.d(), a(h9hVarP.h()), this.a, h9hVarP);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return this.a.getDescriptor();
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        q9h q9hVarQ = oo3.q(taaVar);
        q9hVarQ.F(e9j.U(q9hVarQ.d(), obj, this.a));
    }
}
