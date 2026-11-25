package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class tl40 extends zj40 implements List, RandomAccess {
    public static final ok40 c = new ok40(fr40.f, 0);

    public static fr40 r(int i, Object[] objArr) {
        return i == 0 ? fr40.f : new fr40(i, objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static tl40 s(List list) {
        if (!(list instanceof zj40)) {
            Object[] array = list.toArray();
            int length = array.length;
            yp40.b(length, array);
            return r(length, array);
        }
        tl40 tl40VarL = ((zj40) list).l();
        if (!tl40VarL.n()) {
            return tl40VarL;
        }
        Object[] array2 = tl40VarL.toArray(zj40.b);
        return r(array2.length, array2);
    }

    public static fr40 t() {
        return fr40.f;
    }

    public static fr40 u() {
        Object[] objArr = {"inapp"};
        yp40.b(1, objArr);
        return r(1, objArr);
    }

    public static fr40 v() {
        Object[] objArr = {"subs", "inapp"};
        yp40.b(2, objArr);
        return r(2, objArr);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // defpackage.zj40
    public int d(Object[] objArr) {
        int size = size();
        for (int i = 0; i < size; i++) {
            objArr[i] = get(i);
        }
        return size;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        Object next;
        Object next2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i = 0; i < size; i++) {
                        Object obj2 = get(i);
                        Object obj3 = list.get(i);
                        if (obj2 == obj3 || (obj2 != null && obj2.equals(obj3))) {
                        }
                    }
                    return true;
                }
                ok40 ok40VarListIterator = listIterator(0);
                Iterator it = list.iterator();
                while (ok40VarListIterator.hasNext()) {
                    if (it.hasNext() && ((next = ok40VarListIterator.next()) == (next2 = it.next()) || (next != null && next.equals(next2)))) {
                    }
                }
                if (!it.hasNext()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i = 0; i < size; i++) {
            iHashCode = (iHashCode * 31) + get(i).hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: q */
    public tl40 subList(int i, int i2) {
        uhj.Y(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? fr40.f : new dl40(this, i, i3);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final ok40 listIterator(int i) {
        uhj.W(i, size());
        return isEmpty() ? c : new ok40(this, i);
    }

    @Override // defpackage.zj40
    public final tl40 l() {
        return this;
    }
}
