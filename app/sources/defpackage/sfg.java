package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class sfg extends jfg implements List, RandomAccess {
    public static final ofg c = new ofg(cqs.f, 0);

    public static cqs A(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        ut3.b0(2, objArr);
        return r(2, objArr);
    }

    public static cqs B(Comparator comparator, List list) {
        comparator.getClass();
        Object[] objArrN = si3.N(list);
        ut3.b0(objArrN.length, objArrN);
        Arrays.sort(objArrN, comparator);
        return r(objArrN.length, objArrN);
    }

    public static cqs r(int i, Object[] objArr) {
        return i == 0 ? cqs.f : new cqs(i, objArr);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static nfg s() {
        return new nfg(4);
    }

    public static nfg t(int i) {
        szr.m(i, "expectedSize");
        return new nfg(i);
    }

    public static sfg u(Collection collection) {
        if (!(collection instanceof jfg)) {
            Object[] array = collection.toArray();
            ut3.b0(array.length, array);
            return r(array.length, array);
        }
        sfg sfgVarD = ((jfg) collection).d();
        if (!sfgVarD.p()) {
            return sfgVarD;
        }
        Object[] array2 = sfgVarD.toArray(jfg.b);
        return r(array2.length, array2);
    }

    public static cqs v(Object[] objArr) {
        if (objArr.length == 0) {
            return cqs.f;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        ut3.b0(objArr2.length, objArr2);
        return r(objArr2.length, objArr2);
    }

    public static cqs y(Long l, Long l2, Long l3, Long l4, Long l5) {
        Object[] objArr = {l, l2, l3, l4, l5};
        ut3.b0(5, objArr);
        return r(5, objArr);
    }

    public static cqs z(Object obj) {
        Object[] objArr = {obj};
        ut3.b0(1, objArr);
        return r(1, objArr);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public sfg subList(int i, int i2) {
        ln1.D(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? cqs.f : new qfg(this, i, i3);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.jfg, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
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
                if (!(list instanceof RandomAccess)) {
                    return zi3.x(iterator(), list.iterator());
                }
                for (int i = 0; i < size; i++) {
                    if (z7j.C(get(i), list.get(i))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.jfg
    public int f(int i, Object[] objArr) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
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
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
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

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.jfg
    /* JADX INFO: renamed from: q */
    public final oc10 iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.jfg
    public Object writeReplace() {
        return new pfg(toArray(jfg.b));
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final ofg listIterator(int i) {
        ln1.C(i, size());
        return isEmpty() ? c : new ofg(this, i);
    }

    @Override // defpackage.jfg
    public final sfg d() {
        return this;
    }
}
