package defpackage;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class x42 extends w4 {
    public static final w42 e = new w42(null);
    public static final Object[] f = new Object[0];
    public int b;
    public Object[] c;
    public int d;

    public x42(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = f;
        } else {
            if (i <= 0) {
                k530.l(fbu.f(i, "Illegal Capacity: "));
                throw null;
            }
            objArr = new Object[i];
        }
        this.c = objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        r3 r3Var = v3.b;
        int i2 = this.d;
        r3Var.getClass();
        r3.c(i, i2);
        if (i == this.d) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        v();
        l(this.d + 1);
        int iU = u(this.b + i);
        int i3 = this.d;
        if (i < ((i3 + 1) >> 1)) {
            int iA = iU == 0 ? w52.A(this.c) : iU - 1;
            int i4 = this.b;
            int iA2 = i4 == 0 ? w52.A(this.c) : i4 - 1;
            int i5 = this.b;
            Object[] objArr = this.c;
            if (iA >= i5) {
                objArr[iA2] = objArr[i5];
                t52.d(i5, i5 + 1, iA + 1, objArr, objArr);
            } else {
                t52.d(i5 - 1, i5, objArr.length, objArr, objArr);
                Object[] objArr2 = this.c;
                objArr2[objArr2.length - 1] = objArr2[0];
                t52.d(0, 1, iA + 1, objArr2, objArr2);
            }
            this.c[iA] = obj;
            this.b = iA2;
        } else {
            int iU2 = u(i3 + this.b);
            Object[] objArr3 = this.c;
            if (iU < iU2) {
                t52.d(iU + 1, iU, iU2, objArr3, objArr3);
            } else {
                t52.d(1, 0, iU2, objArr3, objArr3);
                Object[] objArr4 = this.c;
                objArr4[0] = objArr4[objArr4.length - 1];
                t52.d(iU + 1, iU, objArr4.length - 1, objArr4, objArr4);
            }
            this.c[iU] = obj;
        }
        this.d++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        r3 r3Var = v3.b;
        int i2 = this.d;
        r3Var.getClass();
        r3.c(i, i2);
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.d) {
            return addAll(collection);
        }
        v();
        l(collection.size() + this.d);
        int iU = u(this.d + this.b);
        int iU2 = u(this.b + i);
        int size = collection.size();
        if (i >= ((this.d + 1) >> 1)) {
            int i3 = iU2 + size;
            Object[] objArr = this.c;
            if (iU2 < iU) {
                int i4 = size + iU;
                if (i4 <= objArr.length) {
                    t52.d(i3, iU2, iU, objArr, objArr);
                } else if (i3 >= objArr.length) {
                    t52.d(i3 - objArr.length, iU2, iU, objArr, objArr);
                } else {
                    int length = iU - (i4 - objArr.length);
                    t52.d(0, length, iU, objArr, objArr);
                    Object[] objArr2 = this.c;
                    t52.d(i3, iU2, length, objArr2, objArr2);
                }
            } else {
                t52.d(size, 0, iU, objArr, objArr);
                Object[] objArr3 = this.c;
                if (i3 >= objArr3.length) {
                    t52.d(i3 - objArr3.length, iU2, objArr3.length, objArr3, objArr3);
                } else {
                    t52.d(0, objArr3.length - size, objArr3.length, objArr3, objArr3);
                    Object[] objArr4 = this.c;
                    t52.d(i3, iU2, objArr4.length - size, objArr4, objArr4);
                }
            }
            k(iU2, collection);
            return true;
        }
        int i5 = this.b;
        int length2 = i5 - size;
        Object[] objArr5 = this.c;
        if (iU2 < i5) {
            t52.d(length2, i5, objArr5.length, objArr5, objArr5);
            Object[] objArr6 = this.c;
            if (size >= iU2) {
                t52.d(objArr6.length - size, 0, iU2, objArr6, objArr6);
            } else {
                t52.d(objArr6.length - size, 0, size, objArr6, objArr6);
                Object[] objArr7 = this.c;
                t52.d(0, size, iU2, objArr7, objArr7);
            }
        } else if (length2 >= 0) {
            t52.d(length2, i5, iU2, objArr5, objArr5);
        } else {
            length2 += objArr5.length;
            int i6 = iU2 - i5;
            int length3 = objArr5.length - length2;
            if (length3 >= i6) {
                t52.d(length2, i5, iU2, objArr5, objArr5);
            } else {
                t52.d(length2, i5, i5 + length3, objArr5, objArr5);
                Object[] objArr8 = this.c;
                t52.d(0, this.b + length3, iU2, objArr8, objArr8);
            }
        }
        this.b = length2;
        k(r(iU2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        v();
        l(this.d + 1);
        int i = this.b;
        int iA = i == 0 ? w52.A(this.c) : i - 1;
        this.b = iA;
        this.c[iA] = obj;
        this.d++;
    }

    public final void addLast(Object obj) {
        v();
        l(d() + 1);
        this.c[u(d() + this.b)] = obj;
        this.d = d() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            v();
            t(this.b, u(d() + this.b));
        }
        this.b = 0;
        this.d = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.w4
    public final int d() {
        return this.d;
    }

    @Override // defpackage.w4
    public final Object f(int i) {
        r3 r3Var = v3.b;
        int i2 = this.d;
        r3Var.getClass();
        r3.b(i, i2);
        if (i == d() - 1) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        v();
        int iU = u(this.b + i);
        Object[] objArr = this.c;
        Object obj = objArr[iU];
        int i3 = this.d >> 1;
        int i4 = this.b;
        if (i < i3) {
            if (iU >= i4) {
                t52.d(i4 + 1, i4, iU, objArr, objArr);
            } else {
                t52.d(1, 0, iU, objArr, objArr);
                Object[] objArr2 = this.c;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i5 = this.b;
                t52.d(i5 + 1, i5, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.c;
            int i6 = this.b;
            objArr3[i6] = null;
            this.b = p(i6);
        } else {
            int iU2 = u((d() - 1) + i4);
            Object[] objArr4 = this.c;
            if (iU <= iU2) {
                t52.d(iU, iU + 1, iU2 + 1, objArr4, objArr4);
            } else {
                t52.d(iU, iU + 1, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.c;
                objArr5[objArr5.length - 1] = objArr5[0];
                t52.d(0, 1, iU2 + 1, objArr5, objArr5);
            }
            this.c[iU2] = null;
        }
        this.d--;
        return obj;
    }

    public final Object first() {
        if (!isEmpty()) {
            return this.c[this.b];
        }
        wg3.r("ArrayDeque is empty.");
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        r3 r3Var = v3.b;
        int i2 = this.d;
        r3Var.getClass();
        r3.b(i, i2);
        return this.c[u(this.b + i)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iU = u(d() + this.b);
        int length = this.b;
        if (length < iU) {
            while (length < iU) {
                if (Intrinsics.f(obj, this.c[length])) {
                    i = this.b;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.b) < iU) {
            return -1;
        }
        int length2 = this.c.length;
        while (length < length2) {
            if (Intrinsics.f(obj, this.c[length])) {
                i = this.b;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iU; i2++) {
            if (Intrinsics.f(obj, this.c[i2])) {
                length = i2 + this.c.length;
                i = this.b;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return d() == 0;
    }

    public final void k(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.c.length;
        while (i < length && it.hasNext()) {
            this.c[i] = it.next();
            i++;
        }
        int i2 = this.b;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.c[i3] = it.next();
        }
        this.d = collection.size() + this.d;
    }

    public final void l(int i) {
        if (i < 0) {
            k530.f("Deque is too big.");
            return;
        }
        Object[] objArr = this.c;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == f) {
            if (i < 10) {
                i = 10;
            }
            this.c = new Object[i];
            return;
        }
        r3 r3Var = v3.b;
        int length = objArr.length;
        r3Var.getClass();
        Object[] objArr2 = new Object[r3.e(length, i)];
        Object[] objArr3 = this.c;
        t52.d(0, this.b, objArr3.length, objArr3, objArr2);
        Object[] objArr4 = this.c;
        int length2 = objArr4.length;
        int i2 = this.b;
        t52.d(length2 - i2, 0, i2, objArr4, objArr2);
        this.b = 0;
        this.c = objArr2;
    }

    public final Object last() {
        if (isEmpty()) {
            wg3.r("ArrayDeque is empty.");
            return null;
        }
        return this.c[u((size() - 1) + this.b)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr;
        int iA;
        int i;
        int iU = u(d() + this.b);
        int i2 = this.b;
        if (i2 < iU) {
            iA = iU - 1;
            if (i2 <= iA) {
                while (!Intrinsics.f(obj, this.c[iA])) {
                    if (iA != i2) {
                        iA--;
                    }
                }
                i = this.b;
                return iA - i;
            }
            return -1;
        }
        if (!isEmpty() && this.b >= iU) {
            do {
                iU--;
                objArr = this.c;
                if (-1 >= iU) {
                    iA = w52.A(objArr);
                    int i3 = this.b;
                    if (i3 <= iA) {
                        while (!Intrinsics.f(obj, this.c[iA])) {
                            if (iA != i3) {
                                iA--;
                            }
                        }
                        i = this.b;
                    }
                }
                return iA - i;
            } while (!Intrinsics.f(obj, objArr[iU]));
            iA = iU + this.c.length;
            i = this.b;
            return iA - i;
        }
        return -1;
    }

    public final Object n() {
        if (isEmpty()) {
            return null;
        }
        return this.c[this.b];
    }

    public final int p(int i) {
        if (i == w52.A(this.c)) {
            return 0;
        }
        return i + 1;
    }

    public final Object q() {
        if (isEmpty()) {
            return null;
        }
        return this.c[u((size() - 1) + this.b)];
    }

    public final int r(int i) {
        return i < 0 ? i + this.c.length : i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        f(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iU;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.c.length != 0) {
            int iU2 = u(d() + this.b);
            int i = this.b;
            if (i < iU2) {
                iU = i;
                while (true) {
                    objArr = this.c;
                    if (i >= iU2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.c[iU] = obj;
                        iU++;
                    }
                    i++;
                }
                t52.l(iU, iU2, null, objArr);
            } else {
                int length = this.c.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.c;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.c[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iU = u(i2);
                for (int i3 = 0; i3 < iU2; i3++) {
                    Object[] objArr3 = this.c;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.c[iU] = obj3;
                        iU = p(iU);
                    }
                }
                z = z2;
            }
            if (z) {
                v();
                this.d = r(iU - this.b);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            wg3.r("ArrayDeque is empty.");
            return null;
        }
        v();
        Object[] objArr = this.c;
        int i = this.b;
        Object obj = objArr[i];
        objArr[i] = null;
        this.b = p(i);
        this.d = d() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            wg3.r("ArrayDeque is empty.");
            return null;
        }
        v();
        int iU = u((size() - 1) + this.b);
        Object[] objArr = this.c;
        Object obj = objArr[iU];
        objArr[iU] = null;
        this.d = d() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        r3 r3Var = v3.b;
        int i3 = this.d;
        r3Var.getClass();
        r3.d(i, i2, i3);
        int i4 = i2 - i;
        if (i4 == 0) {
            return;
        }
        if (i4 == this.d) {
            clear();
            return;
        }
        if (i4 == 1) {
            f(i);
            return;
        }
        v();
        int i5 = this.d - i2;
        int i6 = this.b;
        if (i < i5) {
            int iU = u((i - 1) + i6);
            int iU2 = u(this.b + (i2 - 1));
            while (i > 0) {
                int i7 = iU + 1;
                int iMin = Math.min(i, Math.min(i7, iU2 + 1));
                Object[] objArr = this.c;
                int i8 = iU2 - iMin;
                int i9 = iU - iMin;
                t52.d(i8 + 1, i9 + 1, i7, objArr, objArr);
                iU = r(i9);
                iU2 = r(i8);
                i -= iMin;
            }
            int iU3 = u(this.b + i4);
            t(this.b, iU3);
            this.b = iU3;
        } else {
            int iU4 = u(i6 + i2);
            int iU5 = u(this.b + i);
            int i10 = this.d;
            while (true) {
                i10 -= i2;
                if (i10 <= 0) {
                    break;
                }
                Object[] objArr2 = this.c;
                i2 = Math.min(i10, Math.min(objArr2.length - iU4, objArr2.length - iU5));
                Object[] objArr3 = this.c;
                int i11 = iU4 + i2;
                t52.d(iU5, iU4, i11, objArr3, objArr3);
                iU4 = u(i11);
                iU5 = u(iU5 + i2);
            }
            int iU6 = u(this.d + this.b);
            t(r(iU6 - i4), iU6);
        }
        this.d -= i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iU;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.c.length != 0) {
            int iU2 = u(d() + this.b);
            int i = this.b;
            if (i < iU2) {
                iU = i;
                while (true) {
                    objArr = this.c;
                    if (i >= iU2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.c[iU] = obj;
                        iU++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                t52.l(iU, iU2, null, objArr);
            } else {
                int length = this.c.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.c;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.c[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iU = u(i2);
                for (int i3 = 0; i3 < iU2; i3++) {
                    Object[] objArr3 = this.c;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.c[iU] = obj3;
                        iU = p(iU);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                v();
                this.d = r(iU - this.b);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        r3 r3Var = v3.b;
        int i2 = this.d;
        r3Var.getClass();
        r3.b(i, i2);
        int iU = u(this.b + i);
        Object[] objArr = this.c;
        Object obj2 = objArr[iU];
        objArr[iU] = obj;
        return obj2;
    }

    public final void t(int i, int i2) {
        Object[] objArr = this.c;
        if (i < i2) {
            t52.l(i, i2, null, objArr);
        } else {
            t52.l(i, objArr.length, null, objArr);
            t52.l(0, i2, null, this.c);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.d;
        if (length < i) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            objNewInstance.getClass();
            objArr = (Object[]) objNewInstance;
        }
        int iU = u(this.d + this.b);
        int i2 = this.b;
        if (i2 < iU) {
            t52.h(i2, iU, 2, this.c, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.c;
            t52.d(0, this.b, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.c;
            t52.d(objArr3.length - this.b, 0, iU, objArr3, objArr);
        }
        int i3 = this.d;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    public final int u(int i) {
        Object[] objArr = this.c;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final void v() {
        ((AbstractList) this).modCount++;
    }

    public x42() {
        this.c = f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[d()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        v();
        l(collection.size() + d());
        k(u(d() + this.b), collection);
        return true;
    }
}
