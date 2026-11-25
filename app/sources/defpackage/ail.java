package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ail implements List, gfh {
    public final cil b;

    public ail(cil cilVar) {
        this.b = cilVar;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.b.c(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        cil cilVar = this.b;
        return cilVar.f(cilVar.d, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.b.i();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.b.j(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.b.j(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        dil.a(i, this);
        return this.b.b[i];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.b.k(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.b.d == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new bil(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        cil cilVar = this.b;
        Object[] objArr = cilVar.b;
        for (int i = cilVar.d - 1; i >= 0; i--) {
            if (Intrinsics.f(obj, objArr[i])) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new bil(0, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        dil.a(i, this);
        return this.b.n(i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        cil cilVar = this.b;
        int i = cilVar.d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            cilVar.l(it.next());
        }
        return i != cilVar.d;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        cil cilVar = this.b;
        int i = cilVar.d;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(cilVar.b[i2])) {
                cilVar.n(i2);
            }
        }
        return i != cilVar.d;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        dil.a(i, this);
        Object[] objArr = this.b.b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.b.d;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        dil.b(i, i2, this);
        return new xgl(this, i, i2, (byte) 1);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return vbh.f0(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return vbh.g0(this, objArr);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        this.b.b(i, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new bil(i, this);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return this.b.f(i, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.b.l(obj);
    }
}
