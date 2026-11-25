package defpackage;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vei extends w4 implements List, RandomAccess, Serializable {
    private static final tei e = new tei(null);
    public static final vei f;
    public Object[] b;
    public int c;
    public boolean d;

    static {
        vei veiVar = new vei(0);
        veiVar.d = true;
        f = veiVar;
    }

    public vei(int i) {
        if (i >= 0) {
            this.b = new Object[i];
        } else {
            k530.l("capacity must be non-negative.");
            throw null;
        }
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.d) {
            return new smv(0, this);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        p();
        r3 r3Var = v3.b;
        int i2 = this.c;
        r3Var.getClass();
        r3.c(i, i2);
        ((AbstractList) this).modCount++;
        q(i, 1);
        this.b[i] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        p();
        r3 r3Var = v3.b;
        int i2 = this.c;
        r3Var.getClass();
        r3.c(i, i2);
        int size = collection.size();
        l(i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        p();
        t(0, this.c);
    }

    @Override // defpackage.w4
    public final int d() {
        return this.c;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.b;
            int i = this.c;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (Intrinsics.f(objArr[i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.w4
    public final Object f(int i) {
        p();
        r3 r3Var = v3.b;
        int i2 = this.c;
        r3Var.getClass();
        r3.b(i, i2);
        return r(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        r3 r3Var = v3.b;
        int i2 = this.c;
        r3Var.getClass();
        r3.b(i, i2);
        return this.b[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.b;
        int i = this.c;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i = 0; i < this.c; i++) {
            if (Intrinsics.f(this.b[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.c == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void l(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        q(i, i2);
        Iterator it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.b[i + i3] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i = this.c - 1; i >= 0; i--) {
            if (Intrinsics.f(this.b[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        r3 r3Var = v3.b;
        int i2 = this.c;
        r3Var.getClass();
        r3.c(i, i2);
        return new uei(this, i);
    }

    public final void n(int i, Object obj) {
        ((AbstractList) this).modCount++;
        q(i, 1);
        this.b[i] = obj;
    }

    public final void p() {
        if (this.d) {
            lr6.p();
        }
    }

    public final void q(int i, int i2) {
        int i3 = this.c + i2;
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArrCopyOf = this.b;
        if (i3 > objArrCopyOf.length) {
            r3 r3Var = v3.b;
            int length = objArrCopyOf.length;
            r3Var.getClass();
            int iE = r3.e(length, i3);
            Object[] objArr = this.b;
            objArr.getClass();
            objArrCopyOf = Arrays.copyOf(objArr, iE);
            this.b = objArrCopyOf;
        }
        t52.d(i + i2, i, this.c, objArrCopyOf, objArrCopyOf);
        this.c += i2;
    }

    public final Object r(int i) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.b;
        Object obj = objArr[i];
        t52.d(i, i + 1, this.c, objArr, objArr);
        Object[] objArr2 = this.b;
        int i2 = this.c - 1;
        objArr2.getClass();
        objArr2[i2] = null;
        this.c--;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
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
        p();
        return u(0, this.c, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        p();
        return u(0, this.c, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        p();
        r3 r3Var = v3.b;
        int i2 = this.c;
        r3Var.getClass();
        r3.b(i, i2);
        Object[] objArr = this.b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        r3 r3Var = v3.b;
        int i3 = this.c;
        r3Var.getClass();
        r3.d(i, i2, i3);
        return new sei(this.b, i, i2 - i, null, this);
    }

    public final void t(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.b;
        t52.d(i, i + i2, this.c, objArr, objArr);
        Object[] objArr2 = this.b;
        int i3 = this.c;
        a930.O(i3 - i2, i3, objArr2);
        this.c -= i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.c;
        Object[] objArr2 = this.b;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, 0, i, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        t52.d(0, 0, i, objArr2, objArr);
        int i2 = this.c;
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return a930.S(this.b, 0, this.c, this);
    }

    public final int u(int i, int i2, Collection collection, boolean z) {
        Object[] objArr;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            objArr = this.b;
            if (i3 >= i2) {
                break;
            }
            int i5 = i + i3;
            if (collection.contains(objArr[i5]) == z) {
                Object[] objArr2 = this.b;
                i3++;
                objArr2[i4 + i] = objArr2[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        t52.d(i + i4, i2 + i, this.c, objArr, objArr);
        Object[] objArr3 = this.b;
        int i7 = this.c;
        a930.O(i7 - i6, i7, objArr3);
        if (i6 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.c -= i6;
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public /* synthetic */ vei(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 10 : i);
    }

    public vei() {
        this(0, 1, null);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        p();
        int i = this.c;
        ((AbstractList) this).modCount++;
        q(i, 1);
        this.b[i] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        p();
        int size = collection.size();
        l(this.c, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return t52.k(0, this.c, this.b);
    }
}
