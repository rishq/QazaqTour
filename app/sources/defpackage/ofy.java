package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface ofy {
    default tfj a() {
        return c4n.a;
    }

    void c(eaz eazVar);

    void d(lfy lfyVar);

    default void e(eaz eazVar) {
        eazVar.getClass();
        j(eazVar);
    }

    laz f(eaz eazVar);

    nfy h();

    void i(eaz eazVar);

    void j(eaz eazVar);

    default void k(List list, eaz eazVar) {
        list.getClass();
        eazVar.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m((dvp) it.next(), eazVar);
        }
    }

    default hz0 l() {
        return z3n.a;
    }

    void m(dvp dvpVar, eaz eazVar);

    default void n(Pair pair, eaz eazVar) {
        eazVar.getClass();
        m(new dvp((String) pair.b, pair.c), eazVar);
    }

    vfy o();
}
