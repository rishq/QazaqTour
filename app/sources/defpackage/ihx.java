package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ihx implements Collection, efh {
    public final ahl b = gbo.a();

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        return this.b.a(obj);
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        this.b.c();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.b.d(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.b.d(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.b.i();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.b.b().iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        return this.b.j(obj);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.b.j(collection);
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.b.l(collection);
    }

    @Override // java.util.Collection
    public final int size() {
        return this.b.g();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return vbh.f0(this);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return vbh.g0(this, objArr);
    }
}
