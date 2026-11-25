package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class o160 extends j160 implements List, RandomAccess {
    public static final m160 c = new m160(g260.f, 0);

    public static g260 s(int i, Object[] objArr) {
        return i == 0 ? g260.f : new g260(i, objArr);
    }

    public static o160 t(Collection collection) {
        if (!(collection instanceof j160)) {
            Object[] array = collection.toArray();
            int length = array.length;
            ro40.c(length, array);
            return s(length, array);
        }
        o160 o160VarL = ((j160) collection).l();
        if (!o160VarL.p()) {
            return o160VarL;
        }
        Object[] array2 = o160VarL.toArray(j160.b);
        return s(array2.length, array2);
    }

    public static g260 u(Object[] objArr) {
        if (objArr.length == 0) {
            return g260.f;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        int length = objArr2.length;
        ro40.c(length, objArr2);
        return s(length, objArr2);
    }

    public static g260 v(Object obj) {
        Object[] objArr = {obj};
        ro40.c(1, objArr);
        return s(1, objArr);
    }

    public static g260 x(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        ro40.c(2, objArr);
        return s(2, objArr);
    }

    public static g260 y(Long l, Long l2, Long l3, Long l4, Long l5) {
        Object[] objArr = {l, l2, l3, l4, l5};
        ro40.c(5, objArr);
        return s(5, objArr);
    }

    public static g260 z(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        int length = objArr.length;
        int i = length + 12;
        Object[] objArr2 = new Object[i];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, length);
        ro40.c(i, objArr2);
        return s(i, objArr2);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final m160 listIterator(int i) {
        oz50.c(i, size());
        return isEmpty() ? c : new m160(this, i);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.j160, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // defpackage.j160
    public int d(int i, Object[] objArr) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i = 0; i < size; i++) {
                        if (mz50.k(get(i), list.get(i))) {
                        }
                    }
                    return true;
                }
                m160 m160VarListIterator = listIterator(0);
                Iterator it = list.iterator();
                while (m160VarListIterator.hasNext()) {
                    if (it.hasNext() && mz50.k(m160VarListIterator.next(), it.next())) {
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

    @Override // defpackage.j160
    public final wx30 n() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public o160 subList(int i, int i2) {
        oz50.n(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? g260.f : new n160(this, i, i3);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.j160
    public final o160 l() {
        return this;
    }
}
