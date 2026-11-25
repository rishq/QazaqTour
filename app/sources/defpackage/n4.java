package defpackage;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class n4 extends AbstractCollection implements List {
    public final /* synthetic */ byte b = 1;
    public final Object c;
    public Collection d;
    public final Collection e;
    public final AbstractCollection f;
    public final /* synthetic */ Serializable g;
    public final /* synthetic */ Serializable h;

    public n4(c260 c260Var, Object obj, List list, n4 n4Var) {
        this.h = c260Var;
        this.g = c260Var;
        this.c = obj;
        this.d = list;
        this.f = n4Var;
        this.e = n4Var == null ? null : n4Var.d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        byte b = this.b;
        Serializable serializable = this.g;
        switch (b) {
            case 0:
                f();
                boolean zIsEmpty = this.d.isEmpty();
                boolean zAdd = this.d.add(obj);
                if (zAdd) {
                    ((wfl) serializable).f++;
                    if (zIsEmpty) {
                        d();
                    }
                }
                return zAdd;
            default:
                l();
                boolean zIsEmpty2 = this.d.isEmpty();
                boolean zAdd2 = this.d.add(obj);
                if (zAdd2) {
                    ((c260) serializable).f++;
                    if (zIsEmpty2) {
                        b();
                        return true;
                    }
                }
                return zAdd2;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        byte b = this.b;
        Serializable serializable = this.h;
        boolean zAddAll = false;
        switch (b) {
            case 0:
                if (!collection.isEmpty()) {
                    int size = size();
                    zAddAll = ((List) this.d).addAll(i, collection);
                    if (zAddAll) {
                        ((wfl) serializable).f += this.d.size() - size;
                        if (size == 0) {
                            d();
                        }
                    }
                }
                return zAddAll;
            default:
                if (collection.isEmpty()) {
                    return false;
                }
                int size2 = size();
                boolean zAddAll2 = ((List) this.d).addAll(i, collection);
                if (!zAddAll2) {
                    return zAddAll2;
                }
                ((c260) serializable).f += this.d.size() - size2;
                if (size2 != 0) {
                    return zAddAll2;
                }
                b();
                return true;
        }
    }

    public void b() {
        n4 n4Var = (n4) this.f;
        if (n4Var != null) {
            n4Var.b();
            return;
        }
        ((c260) this.g).e.put(this.c, this.d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        byte b = this.b;
        Serializable serializable = this.g;
        switch (b) {
            case 0:
                int size = size();
                if (size != 0) {
                    this.d.clear();
                    ((wfl) serializable).f -= size;
                    k();
                    break;
                }
                break;
            default:
                int size2 = size();
                if (size2 != 0) {
                    this.d.clear();
                    ((c260) serializable).f -= size2;
                    n();
                    break;
                }
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        switch (this.b) {
            case 0:
                f();
                break;
            default:
                l();
                break;
        }
        return this.d.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        switch (this.b) {
            case 0:
                f();
                break;
            default:
                l();
                break;
        }
        return this.d.containsAll(collection);
    }

    public void d() {
        n4 n4Var = (n4) this.f;
        if (n4Var != null) {
            n4Var.d();
        } else {
            ((wfl) this.g).e.put(this.c, this.d);
        }
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        switch (this.b) {
            case 0:
                if (obj == this) {
                    return true;
                }
                f();
                return this.d.equals(obj);
            default:
                if (obj == this) {
                    return true;
                }
                l();
                return this.d.equals(obj);
        }
    }

    public void f() {
        Collection collection;
        n4 n4Var = (n4) this.f;
        if (n4Var != null) {
            n4Var.f();
            if (n4Var.d == this.e) {
                return;
            }
            b31.c();
            return;
        }
        if (!this.d.isEmpty() || (collection = (Collection) ((wfl) this.g).e.get(this.c)) == null) {
            return;
        }
        this.d = collection;
    }

    @Override // java.util.List
    public final Object get(int i) {
        switch (this.b) {
            case 0:
                f();
                break;
            default:
                l();
                break;
        }
        return ((List) this.d).get(i);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        switch (this.b) {
            case 0:
                f();
                return this.d.hashCode();
            default:
                l();
                return this.d.hashCode();
        }
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        switch (this.b) {
            case 0:
                f();
                break;
            default:
                l();
                break;
        }
        return ((List) this.d).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                f();
                return new e4(this);
            default:
                l();
                return new e4(this, (byte) 0);
        }
    }

    public void k() {
        n4 n4Var = (n4) this.f;
        if (n4Var != null) {
            n4Var.k();
        } else if (this.d.isEmpty()) {
            ((wfl) this.g).e.remove(this.c);
        }
    }

    public void l() {
        n4 n4Var = (n4) this.f;
        if (n4Var != null) {
            n4Var.l();
            if (n4Var.d == this.e) {
                return;
            }
            b31.c();
            return;
        }
        if (this.d.isEmpty()) {
            c260 c260Var = (c260) this.g;
            Collection collection = (Collection) c260Var.e.get(this.c);
            if (collection != null) {
                this.d = collection;
            }
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        switch (this.b) {
            case 0:
                f();
                break;
            default:
                l();
                break;
        }
        return ((List) this.d).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.b) {
            case 0:
                f();
                return new m4(this);
            default:
                l();
                return new t060(this);
        }
    }

    public void n() {
        n4 n4Var = (n4) this.f;
        if (n4Var != null) {
            n4Var.n();
        } else if (this.d.isEmpty()) {
            c260 c260Var = (c260) this.g;
            c260Var.e.remove(this.c);
        }
    }

    @Override // java.util.List
    public final Object remove(int i) {
        byte b = this.b;
        Serializable serializable = this.h;
        switch (b) {
            case 0:
                f();
                Object objRemove = ((List) this.d).remove(i);
                ((wfl) serializable).f--;
                k();
                return objRemove;
            default:
                l();
                Object objRemove2 = ((List) this.d).remove(i);
                ((c260) serializable).f--;
                n();
                return objRemove2;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        byte b = this.b;
        Serializable serializable = this.g;
        boolean zRemoveAll = false;
        switch (b) {
            case 0:
                if (!collection.isEmpty()) {
                    int size = size();
                    zRemoveAll = this.d.removeAll(collection);
                    if (zRemoveAll) {
                        ((wfl) serializable).f += this.d.size() - size;
                        k();
                    }
                }
                break;
            default:
                if (!collection.isEmpty()) {
                    int size2 = size();
                    zRemoveAll = this.d.removeAll(collection);
                    if (zRemoveAll) {
                        ((c260) serializable).f += this.d.size() - size2;
                        n();
                    }
                }
                break;
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        byte b = this.b;
        Serializable serializable = this.g;
        switch (b) {
            case 0:
                collection.getClass();
                int size = size();
                boolean zRetainAll = this.d.retainAll(collection);
                if (zRetainAll) {
                    ((wfl) serializable).f += this.d.size() - size;
                    k();
                }
                return zRetainAll;
            default:
                collection.getClass();
                int size2 = size();
                boolean zRetainAll2 = this.d.retainAll(collection);
                if (zRetainAll2) {
                    ((c260) serializable).f += this.d.size() - size2;
                    n();
                }
                return zRetainAll2;
        }
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        switch (this.b) {
            case 0:
                f();
                break;
            default:
                l();
                break;
        }
        return ((List) this.d).set(i, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        switch (this.b) {
            case 0:
                f();
                break;
            default:
                l();
                break;
        }
        return this.d.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        byte b = this.b;
        Serializable serializable = this.h;
        Object obj = this.c;
        AbstractCollection abstractCollection = this.f;
        switch (b) {
            case 0:
                f();
                wfl wflVar = (wfl) serializable;
                List listSubList = ((List) this.d).subList(i, i2);
                n4 n4Var = (n4) abstractCollection;
                if (n4Var != null) {
                    this = n4Var;
                }
                return listSubList instanceof RandomAccess ? new j4(wflVar, obj, listSubList, this) : new n4(wflVar, obj, listSubList, this);
            default:
                l();
                List listSubList2 = ((List) this.d).subList(i, i2);
                n4 n4Var2 = (n4) abstractCollection;
                if (n4Var2 != null) {
                    this = n4Var2;
                }
                c260 c260Var = (c260) serializable;
                return listSubList2 instanceof RandomAccess ? new q060(c260Var, obj, listSubList2, this) : new n4(c260Var, obj, listSubList2, this);
        }
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        switch (this.b) {
            case 0:
                f();
                break;
            default:
                l();
                break;
        }
        return this.d.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        switch (this.b) {
            case 0:
                f();
                return new m4(this, i);
            default:
                l();
                return new t060(this, i);
        }
    }

    public n4(wfl wflVar, Object obj, List list, n4 n4Var) {
        this.h = wflVar;
        this.g = wflVar;
        this.c = obj;
        this.d = list;
        this.f = n4Var;
        this.e = n4Var == null ? null : n4Var.d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        byte b = this.b;
        Serializable serializable = this.g;
        switch (b) {
            case 0:
                f();
                boolean zRemove = this.d.remove(obj);
                if (zRemove) {
                    ((wfl) serializable).f--;
                    k();
                }
                return zRemove;
            default:
                l();
                boolean zRemove2 = this.d.remove(obj);
                if (zRemove2) {
                    ((c260) serializable).f--;
                    n();
                }
                return zRemove2;
        }
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        byte b = this.b;
        Serializable serializable = this.h;
        switch (b) {
            case 0:
                f();
                boolean zIsEmpty = this.d.isEmpty();
                ((List) this.d).add(i, obj);
                ((wfl) serializable).f++;
                if (zIsEmpty) {
                    d();
                }
                break;
            default:
                l();
                boolean zIsEmpty2 = this.d.isEmpty();
                ((List) this.d).add(i, obj);
                ((c260) serializable).f++;
                if (zIsEmpty2) {
                    b();
                }
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        byte b = this.b;
        Serializable serializable = this.g;
        boolean zAddAll = false;
        switch (b) {
            case 0:
                if (!collection.isEmpty()) {
                    int size = size();
                    zAddAll = this.d.addAll(collection);
                    if (zAddAll) {
                        ((wfl) serializable).f += this.d.size() - size;
                        if (size == 0) {
                            d();
                        }
                    }
                }
                return zAddAll;
            default:
                if (collection.isEmpty()) {
                    return false;
                }
                int size2 = size();
                boolean zAddAll2 = this.d.addAll(collection);
                if (!zAddAll2) {
                    return zAddAll2;
                }
                ((c260) serializable).f += this.d.size() - size2;
                if (size2 != 0) {
                    return zAddAll2;
                }
                b();
                return true;
        }
    }
}
