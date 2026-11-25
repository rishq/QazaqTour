package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class d5 extends v3 implements List, Collection, efh {
    @Override // defpackage.x1, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.x1, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract d5 f(int i, Object obj);

    @Override // defpackage.v3, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public abstract d5 k(Object obj);

    public d5 l(Collection collection) {
        g3q g3qVarN = n();
        g3qVarN.addAll(collection);
        return g3qVarN.k();
    }

    @Override // defpackage.v3, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public abstract g3q n();

    public abstract d5 p(c5 c5Var);

    public abstract d5 q(int i);

    public abstract d5 r(int i, Object obj);

    @Override // defpackage.v3, java.util.List
    public final List subList(int i, int i2) {
        return new rfg(this, i, i2);
    }
}
