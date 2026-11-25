package defpackage;

import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tn4 implements bnv, n3p {
    public final un4 b = new un4();
    public final b4e c;

    public tn4(Function1 function1) {
        this.c = function1;
    }

    @Override // defpackage.bnv
    public egh a(ceh cehVar) {
        Object obj = this.b.get(vbh.E(cehVar));
        obj.getClass();
        thl thlVar = (thl) obj;
        Object kt3Var = thlVar.a.get();
        if (kt3Var == null) {
            synchronized (thlVar) {
                kt3Var = thlVar.a.get();
                if (kt3Var == null) {
                    kt3Var = new kt3((egh) ((Function1) this.c).invoke(cehVar));
                    thlVar.a = new SoftReference(kt3Var);
                }
            }
        }
        return ((kt3) kt3Var).a;
    }

    @Override // defpackage.n3p
    public Object b(ceh cehVar, ArrayList arrayList) {
        Object fctVar;
        Object obj = this.b.get(vbh.E(cehVar));
        obj.getClass();
        thl thlVar = (thl) obj;
        Object m3pVar = thlVar.a.get();
        if (m3pVar == null) {
            synchronized (thlVar) {
                m3pVar = thlVar.a.get();
                if (m3pVar == null) {
                    m3pVar = new m3p();
                    thlVar.a = new SoftReference(m3pVar);
                }
            }
        }
        m3p m3pVar2 = (m3p) m3pVar;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new qgh((fgh) it.next()));
        }
        ConcurrentHashMap concurrentHashMap = m3pVar2.a;
        Object obj2 = concurrentHashMap.get(arrayList2);
        if (obj2 == null) {
            try {
                ect ectVar = gct.c;
                fctVar = (egh) ((Function2) this.c).invoke(cehVar, arrayList);
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            gct gctVar = new gct(fctVar);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(arrayList2, gctVar);
            obj2 = objPutIfAbsent == null ? gctVar : objPutIfAbsent;
        }
        return ((gct) obj2).b;
    }

    public tn4(Function2 function2) {
        this.c = function2;
    }
}
