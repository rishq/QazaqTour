package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wgl implements List, gfh {
    public final ygl b;

    public wgl(ygl yglVar) {
        this.b = yglVar;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        ygl yglVar = this.b;
        if (i < 0 || i > (i2 = yglVar.b)) {
            yglVar.r(i);
            throw null;
        }
        int i3 = i2 + 1;
        Object[] objArr = yglVar.a;
        if (objArr.length < i3) {
            yglVar.o(i3, objArr);
        }
        Object[] objArr2 = yglVar.a;
        int i4 = yglVar.b;
        if (i != i4) {
            t52.d(i + 1, i, i4, objArr2, objArr2);
        }
        objArr2[i] = obj;
        yglVar.b++;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        ygl yglVar = this.b;
        if (i < 0 || i > yglVar.b) {
            yglVar.r(i);
            throw null;
        }
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size() + yglVar.b;
        Object[] objArr = yglVar.a;
        if (objArr.length < size) {
            yglVar.o(size, objArr);
        }
        Object[] objArr2 = yglVar.a;
        if (i != yglVar.b) {
            t52.d(collection.size() + i, i, yglVar.b, objArr2, objArr2);
        }
        for (Object obj : collection) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            objArr2[i2 + i] = obj;
            i2 = i3;
        }
        yglVar.b = collection.size() + yglVar.b;
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.b.d();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.b.e(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.b.e(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        kgn.a(i, this);
        return this.b.g(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.b.i(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.b.j();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new vgl(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        ygl yglVar = this.b;
        Object[] objArr = yglVar.a;
        int i = yglVar.b;
        if (obj == null) {
            for (int i2 = i - 1; -1 < i2; i2--) {
                if (objArr[i2] == null) {
                    return i2;
                }
            }
        } else {
            for (int i3 = i - 1; -1 < i3; i3--) {
                if (obj.equals(objArr[i3])) {
                    return i3;
                }
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new vgl(0, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        kgn.a(i, this);
        return this.b.m(i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        ygl yglVar = this.b;
        int i = yglVar.b;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            yglVar.l(it.next());
        }
        return i != yglVar.b;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        ygl yglVar = this.b;
        int i = yglVar.b;
        Object[] objArr = yglVar.a;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(objArr[i2])) {
                yglVar.m(i2);
            }
        }
        return i != yglVar.b;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        kgn.a(i, this);
        return this.b.p(i, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.b.b;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        kgn.b(i, i2, this);
        return new xgl(this, i, i2, (byte) 0);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return vbh.g0(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new vgl(i, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return vbh.f0(this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.b.l(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.b.a(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        ygl yglVar = this.b;
        int i = yglVar.b;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            yglVar.a(it.next());
        }
        return i != yglVar.b;
    }
}
