package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jbq extends bl20 {
    public final uaq c;
    public final n030 d;
    public final hz0 e;
    public final i3t f;
    public final qaq g;
    public final am0 h;
    public final LinkedHashMap i;
    public final long j;
    public final e6x k;
    public final g1s l;

    public jbq(uaq uaqVar, n030 n030Var, dgn dgnVar, hz0 hz0Var, i3t i3tVar, s9 s9Var, qaq qaqVar) {
        uaqVar.getClass();
        hz0Var.getClass();
        i3tVar.getClass();
        s9Var.getClass();
        this.c = uaqVar;
        this.d = n030Var;
        this.e = hz0Var;
        this.f = i3tVar;
        this.g = qaqVar;
        this.h = qaqVar.c;
        this.i = new LinkedHashMap();
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        long jP = ws10Var.p();
        this.j = jP;
        e6x e6xVarO = al6.O(0);
        this.k = e6xVarO;
        Continuation continuation = null;
        this.l = oo3.U(j740.v(new nfd(new ced(ued.c(e6xVarO, new k1g(continuation, (Object) this, (byte) 19)), new cbq((Object) this, continuation, (byte) 1), (byte) 2), dgnVar.t(jP), new ibq(3, this, jbq.class, "toUiState", "toUiState(Lcom/alltrails/shared/page/ui/domain/foryou/model/PhotoStoryResult;Ljava/util/Set;)Lcom/alltrails/feature/photostory/ui/PhotoStoryUiState;", 4))), a930.G(this), i5w.b, ebq.a);
    }

    @Override // defpackage.bl20
    public final void A6() {
        hz0 hz0Var;
        Object value = this.l.b.getValue();
        fbq fbqVar = value instanceof fbq ? (fbq) value : null;
        if (fbqVar != null) {
            haq haqVar = fbqVar.d;
            LinkedHashMap linkedHashMap = this.i;
            Iterator it = linkedHashMap.entrySet().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                hz0Var = this.e;
                if (!zHasNext) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                long jLongValue = ((Number) entry.getKey()).longValue();
                Set set = (Set) entry.getValue();
                hz0Var.getClass();
                set.getClass();
                hz0Var.b(new gpz(set.size(), null, aj0.Fullscreen, this.h, eaq.a, jLongValue, 66));
            }
            hz0Var.getClass();
            String str = haqVar.a;
            Long l = haqVar.b;
            Long l2 = haqVar.c;
            Iterator it2 = linkedHashMap.values().iterator();
            int size = 0;
            while (it2.hasNext()) {
                size += ((Set) it2.next()).size();
            }
            hz0Var.b(new faq(this.h, str, l, l2, Long.valueOf(size), Long.valueOf(linkedHashMap.size())));
        }
    }
}
