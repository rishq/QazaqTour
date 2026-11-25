package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class stg implements ssv, rsv {
    public final xxg b;
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();

    public stg(xxg xxgVar) {
        this.b = xxgVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.rsv
    public final void a() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            e98 e98Var = ((g98) it.next()).a;
            if (e98Var != 0) {
                e98Var.b.e();
                if (e98Var instanceof rsv) {
                    ((rsv) e98Var).a();
                }
            }
        }
    }

    public final e98 b(ceh cehVar) {
        Object next;
        cehVar.getClass();
        Iterator it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            e98 e98Var = ((g98) next).a;
            if (e98Var != null && cehVar.q(e98Var)) {
                break;
            }
        }
        g98 g98Var = (g98) next;
        if (g98Var == null) {
            g98Var = null;
        }
        if (g98Var != null) {
            return g98Var.a;
        }
        return null;
    }

    public final LinkedHashMap c() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = this.c;
        ArrayList arrayList = new ArrayList(copyOnWriteArrayList.size());
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(((g98) it.next()).a);
        }
        ArrayList<z5x> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof z5x) {
                arrayList2.add(obj);
            }
        }
        for (z5x z5xVar : arrayList2) {
            if (z5xVar.o.get()) {
                String str = z5xVar.k;
                Object obj2 = z5xVar.l.get();
                obj2.getClass();
                linkedHashMap.put(str, obj2);
            }
        }
        return linkedHashMap;
    }

    @Override // defpackage.ssv
    public final void d() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.c) {
            if (((g98) obj).a instanceof ssv) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object obj2 = ((g98) it.next()).a;
            obj2.getClass();
            arrayList2.add((ssv) obj2);
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((ssv) it2.next()).d();
        }
    }

    public final void e(ArrayList arrayList, qtg qtgVar) {
        for (rtg rtgVar : CollectionsKt.B0(arrayList, new lff((byte) 5))) {
            if (rtgVar.getB()) {
                vy2 vy2VarA = qtgVar.n.a(da30.f);
                vy2VarA.a.submit(new h1(this, rtgVar, qtgVar, (byte) 23)).getClass();
            } else {
                try {
                    g98 g98VarB = rtgVar.b(qtgVar);
                    if (g98VarB != null) {
                        this.c.add(g98VarB);
                        e98 e98Var = g98VarB.a;
                        if (e98Var != null) {
                            e98Var.f();
                        }
                    }
                } catch (Throwable th) {
                    ((zxg) this.b).c(twg.d, th);
                }
            }
        }
    }
}
