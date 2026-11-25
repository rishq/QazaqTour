package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cil implements RandomAccess {
    public Object[] b;
    public ail c;
    public int d = 0;

    public cil(Object[] objArr) {
        this.b = objArr;
    }

    public final void b(int i, Object obj) {
        int i2 = this.d + 1;
        if (this.b.length < i2) {
            q(i2);
        }
        Object[] objArr = this.b;
        int i3 = this.d;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + 1, i3 - i);
        }
        objArr[i] = obj;
        this.d++;
    }

    public final void c(Object obj) {
        int i = this.d + 1;
        if (this.b.length < i) {
            q(i);
        }
        Object[] objArr = this.b;
        int i2 = this.d;
        objArr[i2] = obj;
        this.d = i2 + 1;
    }

    public final void d(int i, cil cilVar) {
        int i2 = cilVar.d;
        if (i2 == 0) {
            return;
        }
        int i3 = this.d + i2;
        if (this.b.length < i3) {
            q(i3);
        }
        Object[] objArr = this.b;
        int i4 = this.d;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + i2, i4 - i);
        }
        System.arraycopy(cilVar.b, 0, objArr, i, i2);
        this.d += i2;
    }

    public final void e(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        int i2 = this.d + size;
        if (this.b.length < i2) {
            q(i2);
        }
        Object[] objArr = this.b;
        int i3 = this.d;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + size, i3 - i);
        }
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            objArr[i + i4] = list.get(i4);
        }
        this.d += size;
    }

    public final boolean f(int i, Collection collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i3 = this.d + size;
        if (this.b.length < i3) {
            q(i3);
        }
        Object[] objArr = this.b;
        int i4 = this.d;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + size, i4 - i);
        }
        for (Object obj : collection) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            objArr[i2 + i] = obj;
            i2 = i5;
        }
        this.d += size;
        return true;
    }

    public final List h() {
        ail ailVar = this.c;
        if (ailVar != null) {
            return ailVar;
        }
        ail ailVar2 = new ail(this);
        this.c = ailVar2;
        return ailVar2;
    }

    public final void i() {
        Object[] objArr = this.b;
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.d = 0;
    }

    public final boolean j(Object obj) {
        int i = this.d - 1;
        if (i >= 0) {
            for (int i2 = 0; !Intrinsics.f(this.b[i2], obj); i2++) {
                if (i2 != i) {
                }
            }
            return true;
        }
        return false;
    }

    public final int k(Object obj) {
        Object[] objArr = this.b;
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (Intrinsics.f(obj, objArr[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public final boolean l(Object obj) {
        int iK = k(obj);
        if (iK < 0) {
            return false;
        }
        n(iK);
        return true;
    }

    public final Object n(int i) {
        Object[] objArr = this.b;
        Object obj = objArr[i];
        int i2 = this.d;
        if (i != i2 - 1) {
            int i3 = i + 1;
            System.arraycopy(objArr, i3, objArr, i, i2 - i3);
        }
        int i4 = this.d - 1;
        this.d = i4;
        objArr[i4] = null;
        return obj;
    }

    public final void p(int i, int i2) {
        if (i2 > i) {
            int i3 = this.d;
            if (i2 < i3) {
                Object[] objArr = this.b;
                System.arraycopy(objArr, i2, objArr, i, i3 - i2);
            }
            int i4 = this.d;
            int i5 = i4 - (i2 - i);
            int i6 = i4 - 1;
            if (i5 <= i6) {
                int i7 = i5;
                while (true) {
                    this.b[i7] = null;
                    if (i7 == i6) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.d = i5;
        }
    }

    public final void q(int i) {
        Object[] objArr = this.b;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, length * 2)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.b = objArr2;
    }
}
