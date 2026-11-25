package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class z implements tfj {
    public final LinkedHashMap a;

    public z(Map map) {
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!Intrinsics.f(entry, pfj.b)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.a = linkedHashMap;
    }

    @Override // defpackage.tfj
    public final void a(String str, String str2, Map map, Set set) {
        coi.r(str, str2, map, set);
        y.a(str, str2);
        n(qfj.DEBUG, str, str2, null, map, set);
    }

    @Override // defpackage.tfj
    public final void d(String str, String str2, Map map, Set set) {
        coi.r(str, str2, map, set);
        y.g(str, str2);
        n(qfj.VERBOSE, str, str2, null, map, set);
    }

    @Override // defpackage.tfj
    public final void e(String str, String str2, Throwable th, Map map, Set set) {
        coi.r(str, str2, map, set);
        y.b(str, str2, th);
        n(qfj.ERROR, str, str2, th, map, set);
    }

    @Override // defpackage.tfj
    public final void f(String str, String str2, Throwable th, Map map, Set set) {
        coi.r(str, str2, map, set);
        y.i(str, str2, th);
        n(qfj.WARN, str, str2, th, map, set);
    }

    @Override // defpackage.tfj
    public final void g(String str, String str2, Set set) {
        str.getClass();
        str2.getClass();
        set.getClass();
        qfj qfjVar = qfj.CRUMB;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        n(qfjVar, "", str2, null, aaaVar, set);
    }

    @Override // defpackage.tfj
    public final void l(String str, String str2, Map map, Set set) {
        coi.r(str, str2, map, set);
        y.e(str, str2);
        n(qfj.INFO, str, str2, null, map, set);
    }

    public final void n(qfj qfjVar, String str, String str2, Throwable th, Map map, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            pfj pfjVar = (pfj) it.next();
            tfj tfjVar = (tfj) this.a.get(pfjVar);
            if (tfjVar != null) {
                tfj.j(tfjVar, qfjVar, str, str2, th, map, null, 32);
            } else {
                sty styVar = uty.a;
                styVar.m("ATLogWriter");
                styVar.j("Attempting to log to " + pfjVar + ", but logger is not registered.", new Object[0]);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public z() {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this(aaaVar);
    }
}
