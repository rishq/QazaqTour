package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g3q extends w4 implements Collection, ffh {
    public d5 b;
    public Object[] c;
    public Object[] d;
    public int e;
    public c56 f = new c56(17);
    public Object[] g;
    public Object[] h;
    public int i;

    public g3q(d5 d5Var, Object[] objArr, Object[] objArr2, int i) {
        this.b = d5Var;
        this.c = objArr;
        this.d = objArr2;
        this.e = i;
        this.g = objArr;
        this.h = objArr2;
        this.i = d5Var.size();
    }

    public static void l(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    public final Object[] A(int i, int i2, Object[] objArr) {
        if (i2 < 0) {
            fyq.a("shift should be positive");
        }
        if (i2 == 0) {
            return objArr;
        }
        int iD = koy.d(i, i2);
        Object obj = objArr[iD];
        obj.getClass();
        Object objA = A(i, i2 - 5, (Object[]) obj);
        if (iD < 31) {
            int i3 = iD + 1;
            if (objArr[i3] != null) {
                if (t(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] objArrY = y();
                t52.d(0, 0, i3, objArr, objArrY);
                objArr = objArrY;
            }
        }
        if (objA == objArr[iD]) {
            return objArr;
        }
        Object[] objArrV = v(objArr);
        objArrV[iD] = objA;
        return objArrV;
    }

    public final Object[] B(Object[] objArr, int i, int i2, kvf kvfVar) {
        Object[] objArrB;
        int iD = koy.d(i2 - 1, i);
        if (i == 5) {
            kvfVar.b = objArr[iD];
            objArrB = null;
        } else {
            Object obj = objArr[iD];
            obj.getClass();
            objArrB = B((Object[]) obj, i - 5, i2, kvfVar);
        }
        if (objArrB == null && iD == 0) {
            return null;
        }
        Object[] objArrV = v(objArr);
        objArrV[iD] = objArrB;
        return objArrV;
    }

    public final void C(int i, int i2, Object[] objArr) {
        Object obj = null;
        if (i2 == 0) {
            this.g = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.h = objArr;
            this.i = i;
            this.e = i2;
            return;
        }
        kvf kvfVar = new kvf(obj);
        objArr.getClass();
        Object[] objArrB = B(objArr, i2, i, kvfVar);
        objArrB.getClass();
        Object obj2 = kvfVar.b;
        obj2.getClass();
        this.h = (Object[]) obj2;
        this.i = i;
        if (objArrB[1] == null) {
            this.g = (Object[]) objArrB[0];
            this.e = i2 - 5;
        } else {
            this.g = objArrB;
            this.e = i2;
        }
    }

    public final Object[] D(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            fyq.a("invalid buffersIterator");
        }
        if (!(i2 >= 0)) {
            fyq.a("negative shift");
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrV = v(objArr);
        int iD = koy.d(i, i2);
        int i3 = i2 - 5;
        objArrV[iD] = D((Object[]) objArrV[iD], i, i3, it);
        while (true) {
            iD++;
            if (iD >= 32 || !it.hasNext()) {
                break;
            }
            objArrV[iD] = D((Object[]) objArrV[iD], 0, i3, it);
        }
        return objArrV;
    }

    public final Object[] E(Object[] objArr, int i, Object[][] objArr2) {
        s3 s3Var = new s3(objArr2);
        int i2 = i >> 5;
        int i3 = this.e;
        Object[] objArrD = i2 < (1 << i3) ? D(objArr, i, i3, s3Var) : v(objArr);
        while (s3Var.hasNext()) {
            this.e += 5;
            objArrD = z(objArrD);
            int i4 = this.e;
            D(objArrD, 1 << i4, i4, s3Var);
        }
        return objArrD;
    }

    public final void F(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.i;
        int i2 = i >> 5;
        int i3 = this.e;
        if (i2 > (1 << i3)) {
            this.g = G(this.e + 5, z(objArr), objArr2);
            this.h = objArr3;
            this.e += 5;
            this.i++;
            return;
        }
        if (objArr == null) {
            this.g = objArr2;
            this.h = objArr3;
            this.i = i + 1;
        } else {
            this.g = G(i3, objArr, objArr2);
            this.h = objArr3;
            this.i++;
        }
    }

    public final Object[] G(int i, Object[] objArr, Object[] objArr2) {
        int iD = koy.d(d() - 1, i);
        Object[] objArrV = v(objArr);
        if (i == 5) {
            objArrV[iD] = objArr2;
            return objArrV;
        }
        objArrV[iD] = G(i - 5, (Object[]) objArrV[iD], objArr2);
        return objArrV;
    }

    public final int H(Function1 function1, Object[] objArr, int i, int i2, kvf kvfVar, ArrayList arrayList, ArrayList arrayList2) {
        if (t(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = kvfVar.b;
        obj.getClass();
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrY = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!((Boolean) function1.invoke(obj2)).booleanValue()) {
                if (i2 == 32) {
                    objArrY = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : y();
                    i2 = 0;
                }
                objArrY[i2] = obj2;
                i2++;
            }
        }
        kvfVar.b = objArrY;
        if (objArr2 != objArrY) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    public final int I(Function1 function1, Object[] objArr, int i, kvf kvfVar) {
        Object[] objArrV = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                if (!z) {
                    objArrV = v(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArrV[i2] = obj;
                i2++;
            }
        }
        kvfVar.b = objArrV;
        return i2;
    }

    public final int J(Function1 function1, int i, kvf kvfVar) {
        int I = I(function1, this.h, i, kvfVar);
        Object obj = kvfVar.b;
        if (I == i) {
            return i;
        }
        obj.getClass();
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, I, i, (Object) null);
        this.h = objArr;
        this.i -= i - I;
        return I;
    }

    public final boolean K(Function1 function1) {
        int i;
        Function1 function2 = function1;
        int iQ = Q();
        Object[] objArrA = null;
        kvf kvfVar = new kvf(objArrA);
        boolean z = false;
        if (this.g != null) {
            w3 w3VarU = u(0);
            int I = 32;
            while (I == 32 && w3VarU.hasNext()) {
                I = I(function2, (Object[]) w3VarU.next(), 32, kvfVar);
            }
            if (I == 32) {
                int iJ = J(function2, iQ, kvfVar);
                if (iJ == 0) {
                    C(this.i, this.e, this.g);
                }
                if (iJ != iQ) {
                }
            } else {
                int i2 = (w3VarU.b - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iH = I;
                while (w3VarU.hasNext()) {
                    iH = H(function2, (Object[]) w3VarU.next(), 32, iH, kvfVar, arrayList2, arrayList);
                    function2 = function1;
                }
                int iH2 = H(function1, this.h, iQ, iH, kvfVar, arrayList2, arrayList);
                Object obj = kvfVar.b;
                obj.getClass();
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iH2, 32, (Object) null);
                boolean zIsEmpty = arrayList.isEmpty();
                Object[] objArrD = this.g;
                if (zIsEmpty) {
                    objArrD.getClass();
                } else {
                    objArrD = D(objArrD, i2, this.e, arrayList.iterator());
                }
                int size = i2 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    fyq.a("invalid size");
                }
                if (size == 0) {
                    this.e = 0;
                } else {
                    int i3 = size - 1;
                    while (true) {
                        i = this.e;
                        if ((i3 >> i) != 0) {
                            break;
                        }
                        this.e = i - 5;
                        Object[] objArr2 = objArrD[0];
                        objArr2.getClass();
                        objArrD = objArr2;
                    }
                    objArrA = A(i3, i, objArrD);
                }
                this.g = objArrA;
                this.h = objArr;
                this.i = size + iH2;
            }
            z = true;
        } else if (J(function2, iQ, kvfVar) != iQ) {
            z = true;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    public final Object[] L(Object[] objArr, int i, int i2, kvf kvfVar) {
        int iD = koy.d(i2, i);
        if (i == 0) {
            Object obj = objArr[iD];
            Object[] objArrV = v(objArr);
            t52.d(iD, iD + 1, 32, objArr, objArrV);
            objArrV[31] = kvfVar.b;
            kvfVar.b = obj;
            return objArrV;
        }
        int iD2 = objArr[31] == null ? koy.d(N() - 1, i) : 31;
        Object[] objArrV2 = v(objArr);
        int i3 = i - 5;
        int i4 = iD + 1;
        if (i4 <= iD2) {
            while (true) {
                Object obj2 = objArrV2[iD2];
                obj2.getClass();
                objArrV2[iD2] = L((Object[]) obj2, i3, 0, kvfVar);
                if (iD2 == i4) {
                    break;
                }
                iD2--;
            }
        }
        Object obj3 = objArrV2[iD];
        obj3.getClass();
        objArrV2[iD] = L((Object[]) obj3, i3, i2, kvfVar);
        return objArrV2;
    }

    public final Object M(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.i - i;
        Object[] objArr2 = this.h;
        if (i4 == 1) {
            Object obj = objArr2[0];
            C(i, i2, objArr);
            return obj;
        }
        Object obj2 = objArr2[i3];
        Object[] objArrV = v(objArr2);
        t52.d(i3, i3 + 1, i4, objArr2, objArrV);
        objArrV[i4 - 1] = null;
        this.g = objArr;
        this.h = objArrV;
        this.i = (i + i4) - 1;
        this.e = i2;
        return obj2;
    }

    public final int N() {
        int i = this.i;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    public final Object[] O(Object[] objArr, int i, int i2, Object obj, kvf kvfVar) {
        int iD = koy.d(i2, i);
        Object[] objArrV = v(objArr);
        if (i != 0) {
            Object obj2 = objArrV[iD];
            obj2.getClass();
            objArrV[iD] = O((Object[]) obj2, i - 5, i2, obj, kvfVar);
            return objArrV;
        }
        if (objArrV != objArr) {
            ((AbstractList) this).modCount++;
        }
        kvfVar.b = objArrV[iD];
        objArrV[iD] = obj;
        return objArrV;
    }

    public final void P(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArrY;
        if (i3 < 1) {
            fyq.a("requires at least one nullBuffer");
        }
        Object[] objArrV = v(objArr);
        objArr2[0] = objArrV;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            t52.d(size + 1, i4, i2, objArrV, objArr3);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                objArrY = objArrV;
            } else {
                objArrY = y();
                i3--;
                objArr2[i3] = objArrY;
            }
            int i7 = i2 - i6;
            t52.d(0, i7, i2, objArrV, objArr3);
            t52.d(size + 1, i4, i7, objArrV, objArrY);
            objArr3 = objArrY;
        }
        Iterator it = collection.iterator();
        l(objArrV, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] objArrY2 = y();
            l(objArrY2, 0, it);
            objArr2[i8] = objArrY2;
        }
        l(objArr3, 0, it);
    }

    public final int Q() {
        int i = this.i;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        j740.r(i, d());
        if (i == d()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iN = N();
        if (i >= iN) {
            r(i - iN, obj, this.g);
            return;
        }
        kvf kvfVar = new kvf((Object) null);
        Object[] objArr = this.g;
        objArr.getClass();
        r(0, kvfVar.b, q(objArr, this.e, i, obj, kvfVar));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Collection collection2;
        Object[] objArrY;
        j740.r(i, this.i);
        if (i == this.i) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.i - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.h;
            Object[] objArrV = v(objArr);
            t52.d(size2 + 1, i3, Q(), objArr, objArrV);
            l(objArrV, i3, collection.iterator());
            this.h = objArrV;
            this.i = collection.size() + this.i;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iQ = Q();
        int size3 = collection.size() + this.i;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= N()) {
            objArrY = y();
            collection2 = collection;
            P(collection2, i, this.h, iQ, objArr2, size, objArrY);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            Object[] objArr3 = this.h;
            if (size3 > iQ) {
                int i4 = size3 - iQ;
                Object[] objArrX = x(i4, objArr3);
                p(collection2, i, i4, objArr2, size, objArrX);
                objArr2 = objArr2;
                objArrY = objArrX;
            } else {
                objArrY = y();
                int i5 = iQ - size3;
                t52.d(0, i5, iQ, objArr3, objArrY);
                int i6 = 32 - i5;
                Object[] objArrX2 = x(i6, this.h);
                int i7 = size - 1;
                objArr2[i7] = objArrX2;
                p(collection2, i, i6, objArr2, i7, objArrX2);
                collection2 = collection2;
            }
        }
        this.g = E(this.g, i2, objArr2);
        this.h = objArrY;
        this.i = collection2.size() + this.i;
        return true;
    }

    @Override // defpackage.w4
    public final int d() {
        return this.i;
    }

    @Override // defpackage.w4
    public final Object f(int i) {
        j740.q(i, d());
        ((AbstractList) this).modCount++;
        int iN = N();
        if (i >= iN) {
            return M(this.g, iN, this.e, i - iN);
        }
        kvf kvfVar = new kvf(this.h[0]);
        Object[] objArr = this.g;
        objArr.getClass();
        M(L(objArr, this.e, i, kvfVar), iN, this.e, 0);
        return kvfVar.b;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        j740.q(i, d());
        if (N() <= i) {
            objArr = this.h;
        } else {
            Object[] objArr2 = this.g;
            objArr2.getClass();
            for (int i2 = this.e; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[koy.d(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final d5 k() {
        d5 f3qVar;
        Object[] objArr = this.g;
        if (objArr == this.c && this.h == this.d) {
            f3qVar = this.b;
        } else {
            this.f = new c56((byte) 17);
            this.c = objArr;
            Object[] objArr2 = this.h;
            this.d = objArr2;
            if (objArr == null) {
                f3qVar = objArr2.length == 0 ? ikw.d : new ikw(Arrays.copyOf(this.h, d()));
            } else {
                Object[] objArr3 = this.g;
                objArr3.getClass();
                f3qVar = new f3q(d(), this.e, objArr3, this.h);
            }
        }
        this.b = f3qVar;
        return f3qVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        j740.r(i, this.i);
        return new i3q(this, i);
    }

    public final int n() {
        return ((AbstractList) this).modCount;
    }

    public final void p(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.g == null) {
            k530.f("root is null");
            return;
        }
        int i4 = i >> 5;
        w3 w3VarU = u(N() >> 5);
        int i5 = i3;
        Object[] objArrX = objArr2;
        while (w3VarU.b - 1 != i4) {
            Object[] objArr3 = (Object[]) w3VarU.previous();
            t52.d(0, 32 - i2, 32, objArr3, objArrX);
            objArrX = x(i2, objArr3);
            i5--;
            objArr[i5] = objArrX;
        }
        Object[] objArr4 = (Object[]) w3VarU.previous();
        int iN = i3 - (((N() >> 5) - 1) - i4);
        if (iN < i3) {
            objArr2 = objArr[iN];
            objArr2.getClass();
        }
        P(collection, i, objArr4, 32, objArr, iN, objArr2);
    }

    public final Object[] q(Object[] objArr, int i, int i2, Object obj, kvf kvfVar) {
        Object obj2;
        int iD = koy.d(i2, i);
        if (i == 0) {
            kvfVar.b = objArr[31];
            Object[] objArrV = v(objArr);
            t52.d(iD + 1, iD, 31, objArr, objArrV);
            objArrV[iD] = obj;
            return objArrV;
        }
        Object[] objArrV2 = v(objArr);
        int i3 = i - 5;
        Object obj3 = objArrV2[iD];
        obj3.getClass();
        objArrV2[iD] = q((Object[]) obj3, i3, i2, obj, kvfVar);
        while (true) {
            iD++;
            if (iD >= 32 || (obj2 = objArrV2[iD]) == null) {
                break;
            }
            objArrV2[iD] = q((Object[]) obj2, i3, 0, kvfVar.b, kvfVar);
        }
        return objArrV2;
    }

    public final void r(int i, Object obj, Object[] objArr) {
        int iQ = Q();
        Object[] objArrV = v(this.h);
        Object[] objArr2 = this.h;
        if (iQ >= 32) {
            Object obj2 = objArr2[31];
            t52.d(i + 1, i, 31, objArr2, objArrV);
            objArrV[i] = obj;
            F(objArr, objArrV, z(obj2));
            return;
        }
        t52.d(i + 1, i, iQ, objArr2, objArrV);
        objArrV[i] = obj;
        this.g = objArr;
        this.h = objArrV;
        this.i++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return K(new c5(collection, (byte) 1));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        j740.q(i, d());
        if (N() > i) {
            kvf kvfVar = new kvf((Object) null);
            Object[] objArr = this.g;
            objArr.getClass();
            this.g = O(objArr, this.e, i, obj, kvfVar);
            return kvfVar.b;
        }
        Object[] objArrV = v(this.h);
        if (objArrV != this.h) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArrV[i2];
        objArrV[i2] = obj;
        this.h = objArrV;
        return obj2;
    }

    public final boolean t(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f;
    }

    public final w3 u(int i) {
        Object[] objArr = this.g;
        if (objArr == null) {
            k530.f("Invalid root");
            return null;
        }
        int iN = N() >> 5;
        j740.r(i, iN);
        int i2 = this.e;
        return i2 == 0 ? new uew(i, objArr) : new yr00(objArr, i, iN, i2 / 5);
    }

    public final Object[] v(Object[] objArr) {
        if (objArr == null) {
            return y();
        }
        if (t(objArr)) {
            return objArr;
        }
        Object[] objArrY = y();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        t52.h(0, length, 6, objArr, objArrY);
        return objArrY;
    }

    public final Object[] x(int i, Object[] objArr) {
        if (t(objArr)) {
            t52.d(i, 0, 32 - i, objArr, objArr);
            return objArr;
        }
        Object[] objArrY = y();
        t52.d(i, 0, 32 - i, objArr, objArrY);
        return objArrY;
    }

    public final Object[] y() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f;
        return objArr;
    }

    public final Object[] z(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f;
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iQ = Q();
        if (iQ < 32) {
            Object[] objArrV = v(this.h);
            objArrV[iQ] = obj;
            this.h = objArrV;
            this.i = d() + 1;
        } else {
            F(this.g, this.h, z(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iQ = Q();
        Iterator it = collection.iterator();
        if (32 - iQ >= collection.size()) {
            Object[] objArrV = v(this.h);
            l(objArrV, iQ, it);
            this.h = objArrV;
            this.i = collection.size() + this.i;
            return true;
        }
        int size = ((collection.size() + iQ) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrV2 = v(this.h);
        l(objArrV2, iQ, it);
        objArr[0] = objArrV2;
        for (int i = 1; i < size; i++) {
            Object[] objArrY = y();
            l(objArrY, 0, it);
            objArr[i] = objArrY;
        }
        this.g = E(this.g, N(), objArr);
        Object[] objArrY2 = y();
        l(objArrY2, 0, it);
        this.h = objArrY2;
        this.i = collection.size() + this.i;
        return true;
    }
}
