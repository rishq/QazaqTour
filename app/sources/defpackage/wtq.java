package defpackage;

import defpackage.f8j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class wtq<T extends f8j> implements List<T>, gfh {
    public static final utq Companion = new utq();
    public static final qjq c;
    public final List b;

    static {
        qjq qjqVar = new qjq("qazaqtour.kmp.model.polyline.Polyline", null, 1);
        qjqVar.k("locations", false);
        c = qjqVar;
    }

    public /* synthetic */ wtq(int i, List list) {
        if (1 == (i & 1)) {
            this.b = list;
        } else {
            waj.j0(i, 1, c);
            throw null;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        f8j f8jVar = (f8j) obj;
        f8jVar.getClass();
        return this.b.add(f8jVar);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        return this.b.addAll(i, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.b.clear();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof f8j)) {
            return false;
        }
        return this.b.contains((f8j) obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        return this.b.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wtq)) {
            return false;
        }
        return Intrinsics.f(this.b, ((wtq) obj).b);
    }

    @Override // java.util.List
    public final Object get(int i) {
        return (f8j) this.b.get(i);
    }

    @Override // java.util.List, java.util.Collection
    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof f8j)) {
            return -1;
        }
        return this.b.indexOf((f8j) obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.b.iterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof f8j)) {
            return -1;
        }
        return this.b.lastIndexOf((f8j) obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return this.b.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        if (!(obj instanceof f8j)) {
            return false;
        }
        return this.b.remove((f8j) obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        return this.b.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        return this.b.retainAll(collection);
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        f8j f8jVar = (f8j) obj;
        f8jVar.getClass();
        return (f8j) this.b.set(i, f8jVar);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.b.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        return this.b.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return vbh.g0(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return this.b.listIterator(i);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return vbh.f0(this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        return this.b.addAll(collection);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        f8j f8jVar = (f8j) obj;
        f8jVar.getClass();
        this.b.add(i, f8jVar);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        return (f8j) this.b.remove(i);
    }

    public wtq(ArrayList arrayList) {
        this.b = arrayList;
    }
}
