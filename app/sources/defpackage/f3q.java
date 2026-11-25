package defpackage;

import java.util.Arrays;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f3q extends d5 {
    public final Object[] c;
    public final Object[] d;
    public final int e;
    public final int f;

    public f3q(int i, int i2, Object[] objArr, Object[] objArr2) {
        this.c = objArr;
        this.d = objArr2;
        this.e = i;
        this.f = i2;
        if (!(d() > 32)) {
            fyq.a("Trie-based persistent vector should have at least 33 elements, got " + d());
        }
        int length = objArr2.length;
    }

    public static Object[] C(int i, int i2, Object obj, Object[] objArr) {
        int iD = koy.d(i2, i);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        if (i == 0) {
            objArrCopyOf[iD] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iD];
        obj2.getClass();
        objArrCopyOf[iD] = C(i - 5, i2, obj, (Object[]) obj2);
        return objArrCopyOf;
    }

    public static Object[] t(Object[] objArr, int i, int i2, Object obj, kvf kvfVar) {
        int iD = koy.d(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iD == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            t52.d(iD + 1, iD, 31, objArr, objArrCopyOf);
            kvfVar.b = objArr[31];
            objArrCopyOf[iD] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        Object obj2 = objArr[iD];
        obj2.getClass();
        objArrCopyOf2[iD] = t((Object[]) obj2, i3, i2, obj, kvfVar);
        while (true) {
            iD++;
            if (iD >= 32 || objArrCopyOf2[iD] == null) {
                break;
            }
            Object obj3 = objArr[iD];
            obj3.getClass();
            objArrCopyOf2[iD] = t((Object[]) obj3, i3, 0, kvfVar.b, kvfVar);
        }
        return objArrCopyOf2;
    }

    public static Object[] v(Object[] objArr, int i, int i2, kvf kvfVar) {
        Object[] objArrV;
        int iD = koy.d(i2, i);
        if (i == 5) {
            kvfVar.b = objArr[iD];
            objArrV = null;
        } else {
            Object obj = objArr[iD];
            obj.getClass();
            objArrV = v((Object[]) obj, i - 5, i2, kvfVar);
        }
        if (objArrV == null && iD == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        objArrCopyOf[iD] = objArrV;
        return objArrCopyOf;
    }

    public final d5 A(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.e - i;
        Object obj = null;
        if (i4 != 1) {
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            int i5 = i4 - 1;
            if (i3 < i5) {
                t52.d(i3, i3 + 1, i4, objArr2, objArrCopyOf);
            }
            objArrCopyOf[i5] = null;
            return new f3q((i + i4) - 1, i2, objArr, objArrCopyOf);
        }
        if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
            }
            return new ikw(objArr);
        }
        kvf kvfVar = new kvf(obj);
        Object[] objArrV = v(objArr, i2, i - 1, kvfVar);
        objArrV.getClass();
        Object obj2 = kvfVar.b;
        obj2.getClass();
        Object[] objArr3 = (Object[]) obj2;
        if (objArrV[1] != null) {
            return new f3q(i, i2, objArrV, objArr3);
        }
        Object obj3 = objArrV[0];
        obj3.getClass();
        return new f3q(i, i2 - 5, (Object[]) obj3, objArr3);
    }

    public final int B() {
        return (this.e - 1) & (-32);
    }

    @Override // defpackage.x1
    public final int d() {
        return this.e;
    }

    @Override // defpackage.d5
    public final d5 f(int i, Object obj) {
        int i2 = this.e;
        j740.r(i, i2);
        if (i == i2) {
            return k(obj);
        }
        int iB = B();
        Object[] objArr = this.c;
        if (i >= iB) {
            return u(i - iB, obj, objArr);
        }
        kvf kvfVar = new kvf((Object) null);
        return u(0, kvfVar.b, t(objArr, this.f, i, obj, kvfVar));
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr;
        j740.q(i, d());
        if (B() <= i) {
            objArr = this.d;
        } else {
            Object[] objArr2 = this.c;
            for (int i2 = this.f; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[koy.d(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    @Override // defpackage.d5
    public final d5 k(Object obj) {
        int iB = B();
        int i = this.e;
        int i2 = i - iB;
        Object[] objArr = this.c;
        Object[] objArr2 = this.d;
        if (i2 < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            objArrCopyOf[i2] = obj;
            return new f3q(i + 1, this.f, objArr, objArrCopyOf);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return x(objArr, objArr2, objArr3);
    }

    @Override // defpackage.v3, java.util.List
    public final ListIterator listIterator(int i) {
        j740.r(i, this.e);
        return new h3q(i, this.e, (this.f / 5) + 1, this.c, this.d);
    }

    @Override // defpackage.d5
    public final g3q n() {
        return new g3q(this, this.c, this.d, this.f);
    }

    @Override // defpackage.d5
    public final d5 p(c5 c5Var) {
        g3q g3qVar = new g3q(this, this.c, this.d, this.f);
        g3qVar.K(c5Var);
        return g3qVar.k();
    }

    @Override // defpackage.d5
    public final d5 q(int i) {
        j740.q(i, this.e);
        int iB = B();
        int i2 = this.f;
        Object[] objArr = this.c;
        return i >= iB ? A(objArr, iB, i2, i - iB) : A(z(objArr, i2, i, new kvf(this.d[0])), iB, i2, 0);
    }

    @Override // defpackage.d5
    public final d5 r(int i, Object obj) {
        int i2 = this.e;
        j740.q(i, i2);
        int iB = B();
        Object[] objArr = this.c;
        Object[] objArr2 = this.d;
        int i3 = this.f;
        if (iB > i) {
            return new f3q(i2, i3, C(i3, i, obj, objArr), objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        objArrCopyOf[i & 31] = obj;
        return new f3q(i2, i3, objArr, objArrCopyOf);
    }

    public final f3q u(int i, Object obj, Object[] objArr) {
        int iB = B();
        int i2 = this.e;
        int i3 = i2 - iB;
        Object[] objArr2 = this.d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        if (i3 < 32) {
            t52.d(i + 1, i, i3, objArr2, objArrCopyOf);
            objArrCopyOf[i] = obj;
            return new f3q(i2 + 1, this.f, objArr, objArrCopyOf);
        }
        Object obj2 = objArr2[31];
        t52.d(i + 1, i, i3 - 1, objArr2, objArrCopyOf);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return x(objArr, objArrCopyOf, objArr3);
    }

    public final f3q x(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.e;
        int i2 = i >> 5;
        int i3 = this.f;
        if (i2 <= (1 << i3)) {
            return new f3q(i + 1, i3, y(i3, objArr, objArr2), objArr3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i4 = i3 + 5;
        return new f3q(i + 1, i4, y(i4, objArr4, objArr2), objArr3);
    }

    public final Object[] y(int i, Object[] objArr, Object[] objArr2) {
        int iD = koy.d(d() - 1, i);
        Object[] objArrCopyOf = objArr != null ? Arrays.copyOf(objArr, 32) : new Object[32];
        if (i == 5) {
            objArrCopyOf[iD] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iD] = y(i - 5, (Object[]) objArrCopyOf[iD], objArr2);
        return objArrCopyOf;
    }

    public final Object[] z(Object[] objArr, int i, int i2, kvf kvfVar) {
        int iD = koy.d(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iD == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            t52.d(iD, iD + 1, 32, objArr, objArrCopyOf);
            objArrCopyOf[31] = kvfVar.b;
            kvfVar.b = objArr[iD];
            return objArrCopyOf;
        }
        int iD2 = objArr[31] == null ? koy.d(B() - 1, i) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        int i4 = iD + 1;
        if (i4 <= iD2) {
            while (true) {
                Object obj = objArrCopyOf2[iD2];
                obj.getClass();
                objArrCopyOf2[iD2] = z((Object[]) obj, i3, 0, kvfVar);
                if (iD2 == i4) {
                    break;
                }
                iD2--;
            }
        }
        Object obj2 = objArrCopyOf2[iD];
        obj2.getClass();
        objArrCopyOf2[iD] = z((Object[]) obj2, i3, i2, kvfVar);
        return objArrCopyOf2;
    }
}
