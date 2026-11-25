package defpackage;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class sei extends w4 implements RandomAccess, Serializable {
    public Object[] b;
    public final int c;
    public int d;
    public final sei e;
    public final vei f;

    public sei(Object[] objArr, int i, int i2, sei seiVar, vei veiVar) {
        objArr.getClass();
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = seiVar;
        this.f = veiVar;
        ((AbstractList) this).modCount = ((AbstractList) veiVar).modCount;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.f.d) {
            return new smv(0, this);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        q();
        p();
        r3 r3Var = v3.b;
        int i2 = this.d;
        r3Var.getClass();
        r3.c(i, i2);
        n(this.c + i, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        q();
        p();
        r3 r3Var = v3.b;
        int i2 = this.d;
        r3Var.getClass();
        r3.c(i, i2);
        int size = collection.size();
        l(this.c + i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        q();
        p();
        t(this.c, this.d);
    }

    @Override // defpackage.w4
    public final int d() {
        p();
        return this.d;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        p();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.b;
            int i = this.d;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (Intrinsics.f(objArr[this.c + i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.w4
    public final Object f(int i) {
        q();
        p();
        r3 r3Var = v3.b;
        int i2 = this.d;
        r3Var.getClass();
        r3.b(i, i2);
        return r(this.c + i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        p();
        r3 r3Var = v3.b;
        int i2 = this.d;
        r3Var.getClass();
        r3.b(i, i2);
        return this.b[this.c + i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        p();
        Object[] objArr = this.b;
        int i = this.d;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[this.c + i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        p();
        for (int i = 0; i < this.d; i++) {
            if (Intrinsics.f(this.b[this.c + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        p();
        return this.d == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void l(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        vei veiVar = this.f;
        sei seiVar = this.e;
        if (seiVar != null) {
            seiVar.l(i, collection, i2);
        } else {
            vei veiVar2 = vei.f;
            veiVar.l(i, collection, i2);
        }
        this.b = veiVar.b;
        this.d += i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        p();
        for (int i = this.d - 1; i >= 0; i--) {
            if (Intrinsics.f(this.b[this.c + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        p();
        r3 r3Var = v3.b;
        int i2 = this.d;
        r3Var.getClass();
        r3.c(i, i2);
        return new zuf(this, i);
    }

    public final void n(int i, Object obj) {
        ((AbstractList) this).modCount++;
        vei veiVar = this.f;
        sei seiVar = this.e;
        if (seiVar != null) {
            seiVar.n(i, obj);
        } else {
            vei veiVar2 = vei.f;
            veiVar.n(i, obj);
        }
        this.b = veiVar.b;
        this.d++;
    }

    public final void p() {
        if (((AbstractList) this.f).modCount == ((AbstractList) this).modCount) {
            return;
        }
        b31.c();
    }

    public final void q() {
        if (this.f.d) {
            lr6.p();
        }
    }

    public final Object r(int i) {
        Object objR;
        ((AbstractList) this).modCount++;
        sei seiVar = this.e;
        if (seiVar != null) {
            objR = seiVar.r(i);
        } else {
            vei veiVar = vei.f;
            objR = this.f.r(i);
        }
        this.d--;
        return objR;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        q();
        p();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            f(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        q();
        p();
        return u(this.c, this.d, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        q();
        p();
        return u(this.c, this.d, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        q();
        p();
        r3 r3Var = v3.b;
        int i2 = this.d;
        r3Var.getClass();
        r3.b(i, i2);
        Object[] objArr = this.b;
        int i3 = this.c + i;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        r3 r3Var = v3.b;
        int i3 = this.d;
        r3Var.getClass();
        r3.d(i, i2, i3);
        return new sei(this.b, this.c + i, i2 - i, this, this.f);
    }

    public final void t(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        sei seiVar = this.e;
        if (seiVar != null) {
            seiVar.t(i, i2);
        } else {
            vei veiVar = vei.f;
            this.f.t(i, i2);
        }
        this.d -= i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        p();
        int length = objArr.length;
        int i = this.d;
        Object[] objArr2 = this.b;
        int i2 = this.c;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        t52.d(0, i2, i + i2, objArr2, objArr);
        int i3 = this.d;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        p();
        return a930.S(this.b, this.c, this.d, this);
    }

    public final int u(int i, int i2, Collection collection, boolean z) {
        int iU;
        sei seiVar = this.e;
        if (seiVar != null) {
            iU = seiVar.u(i, i2, collection, z);
        } else {
            vei veiVar = vei.f;
            iU = this.f.u(i, i2, collection, z);
        }
        if (iU > 0) {
            ((AbstractList) this).modCount++;
        }
        this.d -= iU;
        return iU;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        q();
        p();
        n(this.c + this.d, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        q();
        p();
        int size = collection.size();
        l(this.c + this.d, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        p();
        Object[] objArr = this.b;
        int i = this.d;
        int i2 = this.c;
        return t52.k(i2, i + i2, objArr);
    }
}
