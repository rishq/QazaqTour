package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class eut extends v3 implements RandomAccess {
    public final Object[] c;
    public final int d;
    public int e;
    public int f;

    public eut(int i, Object[] objArr) {
        this.c = objArr;
        if (i < 0) {
            wg3.l(fbu.f(i, "ring buffer filled size should not be negative but it is "));
            throw null;
        }
        if (i <= objArr.length) {
            this.d = objArr.length;
            this.f = i;
        } else {
            wg3.j(objArr.length, fbu.o(i, "ring buffer filled size: ", " cannot be larger than the buffer size: "));
            throw null;
        }
    }

    @Override // defpackage.x1
    public final int d() {
        return this.f;
    }

    public final void f(int i) {
        if (i < 0) {
            wg3.l(fbu.f(i, "n shouldn't be negative but it is "));
            return;
        }
        if (i > this.f) {
            wg3.j(this.f, fbu.o(i, "n shouldn't be greater than the buffer size: n = ", ", size = "));
            return;
        }
        if (i > 0) {
            int i2 = this.e;
            int i3 = this.d;
            int i4 = (i2 + i) % i3;
            Object[] objArr = this.c;
            if (i2 > i4) {
                Arrays.fill(objArr, i2, i3, (Object) null);
                Arrays.fill(objArr, 0, i4, (Object) null);
            } else {
                Arrays.fill(objArr, i2, i4, (Object) null);
            }
            this.e = i4;
            this.f -= i;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        r3 r3Var = v3.b;
        int i2 = this.f;
        r3Var.getClass();
        r3.b(i, i2);
        return this.c[(this.e + i) % this.d];
    }

    @Override // defpackage.v3, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new dut(this);
    }

    @Override // defpackage.x1, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        objArr.getClass();
        int length = objArr.length;
        int i = this.f;
        if (length < i) {
            objArr = Arrays.copyOf(objArr, i);
        }
        int i2 = this.f;
        int i3 = this.e;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr2 = this.c;
            if (i5 >= i2 || i3 >= this.d) {
                break;
            }
            objArr[i5] = objArr2[i3];
            i5++;
            i3++;
        }
        while (i5 < i2) {
            objArr[i5] = objArr2[i4];
            i5++;
            i4++;
        }
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // defpackage.x1, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[d()]);
    }
}
