package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qjj implements Cloneable {
    public /* synthetic */ boolean b;
    public /* synthetic */ long[] c;
    public /* synthetic */ Object[] d;
    public /* synthetic */ int e;

    public qjj(int i) {
        if (i == 0) {
            this.c = ln1.f;
            this.d = ln1.g;
            return;
        }
        int i2 = i * 8;
        for (int i3 = 4; i3 < 32; i3++) {
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
        }
        int i5 = i2 / 8;
        this.c = new long[i5];
        this.d = new Object[i5];
    }

    public final void a() {
        int i = this.e;
        Object[] objArr = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.e = 0;
        this.b = false;
    }

    public final boolean b(long j) {
        return d(j) >= 0;
    }

    public final Object c(long j) {
        Object obj;
        int iN = ln1.n(this.c, this.e, j);
        if (iN < 0 || (obj = this.d[iN]) == a930.g) {
            return null;
        }
        return obj;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        qjj qjjVar = (qjj) objClone;
        qjjVar.c = (long[]) this.c.clone();
        qjjVar.d = (Object[]) this.d.clone();
        return qjjVar;
    }

    public final int d(long j) {
        if (this.b) {
            int i = this.e;
            long[] jArr = this.c;
            Object[] objArr = this.d;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != a930.g) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.b = false;
            this.e = i2;
        }
        return ln1.n(this.c, this.e, j);
    }

    public final boolean e() {
        return i() == 0;
    }

    public final long f(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.e)) {
            tsi.M("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        if (this.b) {
            long[] jArr = this.c;
            Object[] objArr = this.d;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != a930.g) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.b = false;
            this.e = i3;
        }
        return this.c[i];
    }

    public final void g(long j, Object obj) {
        Object obj2 = a930.g;
        int iN = ln1.n(this.c, this.e, j);
        if (iN >= 0) {
            this.d[iN] = obj;
            return;
        }
        int i = ~iN;
        int i2 = this.e;
        if (i < i2) {
            Object[] objArr = this.d;
            if (objArr[i] == obj2) {
                this.c[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.b) {
            long[] jArr = this.c;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.d;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.b = false;
                this.e = i3;
                i = ~ln1.n(this.c, i3, j);
            }
        }
        int i5 = this.e;
        if (i5 >= this.c.length) {
            int i6 = (i5 + 1) * 8;
            for (int i7 = 4; i7 < 32; i7++) {
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
            }
            int i9 = i6 / 8;
            this.c = Arrays.copyOf(this.c, i9);
            this.d = Arrays.copyOf(this.d, i9);
        }
        int i10 = this.e;
        if (i10 - i != 0) {
            long[] jArr2 = this.c;
            int i11 = i + 1;
            t52.g(jArr2, jArr2, i11, i, i10);
            Object[] objArr3 = this.d;
            t52.d(i11, i, this.e, objArr3, objArr3);
        }
        this.c[i] = j;
        this.d[i] = obj;
        this.e++;
    }

    public final void h(long j) {
        int iN = ln1.n(this.c, this.e, j);
        if (iN >= 0) {
            Object[] objArr = this.d;
            Object obj = objArr[iN];
            Object obj2 = a930.g;
            if (obj != obj2) {
                objArr[iN] = obj2;
                this.b = true;
            }
        }
    }

    public final int i() {
        if (this.b) {
            int i = this.e;
            long[] jArr = this.c;
            Object[] objArr = this.d;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != a930.g) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.b = false;
            this.e = i2;
        }
        return this.e;
    }

    public final Object j(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.e)) {
            tsi.M("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        if (this.b) {
            long[] jArr = this.c;
            Object[] objArr = this.d;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != a930.g) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.b = false;
            this.e = i3;
        }
        return this.d[i];
    }

    public final String toString() {
        if (i() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.e * 28);
        sb.append(CoreConstants.CURLY_LEFT);
        int i = this.e;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(f(i2));
            sb.append('=');
            Object objJ = j(i2);
            if (objJ != sb) {
                sb.append(objJ);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append(CoreConstants.CURLY_RIGHT);
        return sb.toString();
    }

    public /* synthetic */ qjj(Object obj) {
        this(10);
    }
}
