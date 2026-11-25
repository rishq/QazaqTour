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
public final class yel<T extends f8j> implements List<wtq<T>>, gfh {
    public static final xel Companion = new xel();
    public static final qjq c;
    public final List b;

    static {
        qjq qjqVar = new qjq("qazaqtour.kmp.model.polyline.MultiPolyline", null, 1);
        qjqVar.k("polylines", false);
        c = qjqVar;
    }

    public /* synthetic */ yel(int i, List list) {
        if (1 == (i & 1)) {
            this.b = list;
        } else {
            waj.j0(i, 1, c);
            throw null;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        wtq wtqVar = (wtq) obj;
        wtqVar.getClass();
        return this.b.add(wtqVar);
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
        if (!(obj instanceof wtq)) {
            return false;
        }
        return this.b.contains((wtq) obj);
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
        if (!(obj instanceof yel)) {
            return false;
        }
        List list = this.b;
        int size = list.size();
        List list2 = ((yel) obj).b;
        if (size != list2.size()) {
            return false;
        }
        int size2 = list.size();
        for (int i = 0; i < size2; i++) {
            if (!Intrinsics.f(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return (wtq) this.b.get(i);
    }

    @Override // java.util.List, java.util.Collection
    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof wtq)) {
            return -1;
        }
        return this.b.indexOf((wtq) obj);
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
        if (!(obj instanceof wtq)) {
            return -1;
        }
        return this.b.lastIndexOf((wtq) obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return this.b.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        if (!(obj instanceof wtq)) {
            return false;
        }
        return this.b.remove((wtq) obj);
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
        wtq wtqVar = (wtq) obj;
        wtqVar.getClass();
        return (wtq) this.b.set(i, wtqVar);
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
        wtq wtqVar = (wtq) obj;
        wtqVar.getClass();
        this.b.add(i, wtqVar);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        return (wtq) this.b.remove(i);
    }

    public yel(ArrayList arrayList) {
        this.b = arrayList;
    }
}
