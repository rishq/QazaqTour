package defpackage;

import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.a;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.io.EOFException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class qgu implements jbz {
    public boolean C;
    public a D;
    public a E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final ngu a;
    public final nt9 d;
    public final kt9 e;
    public pgu f;
    public a g;
    public pxm h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final v42 b = new v42((byte) 2);
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public ibz[] o = new ibz[1000];
    public final t040 c = new t040(new p7t((byte) 3));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public qgu(mq50 mq50Var, nt9 nt9Var, kt9 kt9Var) {
        this.d = nt9Var;
        this.e = kt9Var;
        this.a = new ngu(mq50Var);
    }

    public final synchronized void A(long j) {
        if (j == this.u) {
            return;
        }
        this.u = j;
        this.x = -1;
        this.y = -1;
        if (j != Long.MIN_VALUE && j <= this.w) {
            for (int i = 0; i < this.p; i++) {
                int iP = p(i);
                C(this.q + i, this.m[iP], this.n[iP]);
                if (this.x != -1) {
                    break;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    public final synchronized void B(int i) {
        boolean z;
        if (i >= 0) {
            try {
                if (this.s + i <= this.p) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z = false;
        }
        ln1.w(z);
        this.s += i;
    }

    public final void C(int i, int i2, long j) {
        int i3;
        long j2 = this.u;
        if (j2 != Long.MIN_VALUE && this.x == -1) {
            if (j < j2) {
                this.y = -1;
                return;
            }
            int i4 = this.y;
            if (i4 == -1) {
                this.y = i;
                i4 = i;
            }
            int i5 = (i - i4) + 1;
            boolean z = (i2 & 1) != 0;
            boolean z2 = (i2 & 536870912) != 0;
            a aVar = this.E;
            if (aVar == null || (i3 = aVar.r) == -1) {
                i3 = 16;
            }
            if (i5 >= i3 + 1 || z || z2) {
                this.x = i4;
                this.y = -1;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0181  */
    /* JADX WARN: Code duplicated, block: B:101:0x0183  */
    /* JADX WARN: Code duplicated, block: B:104:0x0189 A[Catch: all -> 0x00de, TryCatch #1 {all -> 0x00de, blocks: (B:69:0x00c0, B:71:0x00c4, B:75:0x00da, B:78:0x00e1, B:82:0x00e9, B:87:0x012c, B:106:0x019c, B:108:0x01a5, B:89:0x0147, B:91:0x0162, B:95:0x016b, B:96:0x0170, B:98:0x0176, B:102:0x0184, B:104:0x0189, B:105:0x0199), top: B:114:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:89:0x0147 A[Catch: all -> 0x00de, TryCatch #1 {all -> 0x00de, blocks: (B:69:0x00c0, B:71:0x00c4, B:75:0x00da, B:78:0x00e1, B:82:0x00e9, B:87:0x012c, B:106:0x019c, B:108:0x01a5, B:89:0x0147, B:91:0x0162, B:95:0x016b, B:96:0x0170, B:98:0x0176, B:102:0x0184, B:104:0x0189, B:105:0x0199), top: B:114:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0162 A[Catch: all -> 0x00de, TryCatch #1 {all -> 0x00de, blocks: (B:69:0x00c0, B:71:0x00c4, B:75:0x00da, B:78:0x00e1, B:82:0x00e9, B:87:0x012c, B:106:0x019c, B:108:0x01a5, B:89:0x0147, B:91:0x0162, B:95:0x016b, B:96:0x0170, B:98:0x0176, B:102:0x0184, B:104:0x0189, B:105:0x0199), top: B:114:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0168  */
    /* JADX WARN: Code duplicated, block: B:94:0x016a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0176 A[Catch: all -> 0x00de, TryCatch #1 {all -> 0x00de, blocks: (B:69:0x00c0, B:71:0x00c4, B:75:0x00da, B:78:0x00e1, B:82:0x00e9, B:87:0x012c, B:106:0x019c, B:108:0x01a5, B:89:0x0147, B:91:0x0162, B:95:0x016b, B:96:0x0170, B:98:0x0176, B:102:0x0184, B:104:0x0189, B:105:0x0199), top: B:114:0x00c0 }] */
    @Override // defpackage.jbz
    public void a(long j, int i, int i2, int i3, ibz ibzVar) {
        int i4;
        t040 t040Var;
        int i5;
        SparseArray sparseArray;
        int iKeyAt;
        boolean z;
        boolean z2;
        boolean z3;
        if (this.C) {
            a aVar = this.D;
            aVar.getClass();
            d(aVar);
        }
        int i6 = i & 1;
        boolean z4 = i6 != 0;
        if (this.A) {
            if (!z4) {
                return;
            } else {
                this.A = false;
            }
        }
        long j2 = j + this.I;
        if (!this.G) {
            i4 = i;
        } else {
            if (j2 < this.t) {
                return;
            }
            if (i6 == 0) {
                if (!this.H) {
                    sm30.I("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
                    this.H = true;
                }
                i4 = i | 1;
            } else {
                i4 = i;
            }
        }
        if (this.J) {
            if (!z4) {
                return;
            }
            synchronized (this) {
                if (this.p == 0) {
                    z3 = j2 > this.v;
                } else {
                    synchronized (this) {
                        long jMax = Math.max(this.v, n(this.s));
                        if (jMax >= j2) {
                            z3 = false;
                        } else {
                            int i7 = this.p;
                            int iP = p(i7 - 1);
                            while (i7 > this.s && this.n[iP] >= j2) {
                                i7--;
                                iP--;
                                if (iP == -1) {
                                    iP = this.i - 1;
                                }
                            }
                            k(this.q + i7);
                            z3 = true;
                        }
                    }
                }
            }
            if (!z3) {
                return;
            } else {
                this.J = false;
            }
        }
        long j3 = (this.a.a - ((long) i2)) - ((long) i3);
        synchronized (this) {
            try {
                int i8 = this.p;
                if (i8 > 0) {
                    int iP2 = p(i8 - 1);
                    ln1.w(this.k[iP2] + ((long) this.l[iP2]) <= j3);
                }
                this.z = (536870912 & i4) != 0;
                this.w = Math.max(this.w, j2);
                C(this.q + this.p, i4, j2);
                int iP3 = p(this.p);
                this.n[iP3] = j2;
                this.k[iP3] = j3;
                this.l[iP3] = i2;
                this.m[iP3] = i4;
                this.o[iP3] = ibzVar;
                this.j[iP3] = this.F;
                if (((SparseArray) this.c.c).size() == 0) {
                    a aVar2 = this.E;
                    aVar2.getClass();
                    pt3 pt3Var = pt3.d;
                    t040Var = this.c;
                    i5 = this.q + this.p;
                    ogu oguVar = new ogu(aVar2, pt3Var);
                    sparseArray = (SparseArray) t040Var.c;
                    if (t040Var.d == -1) {
                        if (sparseArray.size() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ln1.F(z2);
                        t040Var.d = 0;
                    }
                    if (sparseArray.size() > 0) {
                        iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                        if (i5 >= iKeyAt) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ln1.w(z);
                        if (iKeyAt == i5) {
                            ((p7t) t040Var.e).accept(sparseArray.valueAt(sparseArray.size() - 1));
                        }
                    }
                    sparseArray.append(i5, oguVar);
                } else {
                    SparseArray sparseArray2 = (SparseArray) this.c.c;
                    if (!((ogu) sparseArray2.valueAt(sparseArray2.size() - 1)).a.equals(this.E)) {
                        a aVar3 = this.E;
                        aVar3.getClass();
                        pt3 pt3Var2 = pt3.d;
                        t040Var = this.c;
                        i5 = this.q + this.p;
                        ogu oguVar2 = new ogu(aVar3, pt3Var2);
                        sparseArray = (SparseArray) t040Var.c;
                        if (t040Var.d == -1) {
                            if (sparseArray.size() == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            ln1.F(z2);
                            t040Var.d = 0;
                        }
                        if (sparseArray.size() > 0) {
                            iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                            if (i5 >= iKeyAt) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ln1.w(z);
                            if (iKeyAt == i5) {
                                ((p7t) t040Var.e).accept(sparseArray.valueAt(sparseArray.size() - 1));
                            }
                        }
                        sparseArray.append(i5, oguVar2);
                    }
                }
                int i9 = this.p + 1;
                this.p = i9;
                int i10 = this.i;
                if (i9 == i10) {
                    int i11 = i10 + 1000;
                    long[] jArr = new long[i11];
                    long[] jArr2 = new long[i11];
                    long[] jArr3 = new long[i11];
                    int[] iArr = new int[i11];
                    int[] iArr2 = new int[i11];
                    ibz[] ibzVarArr = new ibz[i11];
                    int i12 = this.r;
                    int i13 = i10 - i12;
                    System.arraycopy(this.k, i12, jArr2, 0, i13);
                    System.arraycopy(this.n, this.r, jArr3, 0, i13);
                    System.arraycopy(this.m, this.r, iArr, 0, i13);
                    System.arraycopy(this.l, this.r, iArr2, 0, i13);
                    System.arraycopy(this.o, this.r, ibzVarArr, 0, i13);
                    System.arraycopy(this.j, this.r, jArr, 0, i13);
                    int i14 = this.r;
                    System.arraycopy(this.k, 0, jArr2, i13, i14);
                    System.arraycopy(this.n, 0, jArr3, i13, i14);
                    System.arraycopy(this.m, 0, iArr, i13, i14);
                    System.arraycopy(this.l, 0, iArr2, i13, i14);
                    System.arraycopy(this.o, 0, ibzVarArr, i13, i14);
                    System.arraycopy(this.j, 0, jArr, i13, i14);
                    this.k = jArr2;
                    this.n = jArr3;
                    this.m = iArr;
                    this.l = iArr2;
                    this.o = ibzVarArr;
                    this.j = jArr;
                    this.r = 0;
                    this.i = i11;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.jbz
    public final void b(lop lopVar, int i, int i2) {
        while (i > 0) {
            ngu nguVar = this.a;
            int iB = nguVar.b(i);
            kl8 kl8Var = (kl8) nguVar.g;
            g30 g30Var = (g30) kl8Var.d;
            lopVar.k(g30Var.a, ((int) (nguVar.a - kl8Var.b)) + g30Var.b, iB);
            i -= iB;
            long j = nguVar.a + ((long) iB);
            nguVar.a = j;
            kl8 kl8Var2 = (kl8) nguVar.g;
            if (j == kl8Var2.c) {
                nguVar.g = (kl8) kl8Var2.e;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0059 A[Catch: all -> 0x0057, TryCatch #0 {all -> 0x0057, blocks: (B:4:0x000a, B:8:0x0016, B:13:0x0028, B:15:0x0041, B:19:0x005b, B:21:0x0067, B:25:0x0070, B:18:0x0059), top: B:35:0x000a }] */
    @Override // defpackage.jbz
    public final void d(a aVar) {
        a aVarM = m(aVar);
        boolean z = false;
        this.C = false;
        this.D = aVar;
        synchronized (this) {
            try {
                this.B = false;
                if (!Objects.equals(aVarM, this.E)) {
                    if (((SparseArray) this.c.c).size() == 0) {
                        this.E = aVarM;
                    } else {
                        SparseArray sparseArray = (SparseArray) this.c.c;
                        if (((ogu) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(aVarM)) {
                            SparseArray sparseArray2 = (SparseArray) this.c.c;
                            aVarM = ((ogu) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                            this.E = aVarM;
                        } else {
                            this.E = aVarM;
                        }
                    }
                    boolean z2 = this.G;
                    String str = aVarM.p;
                    this.G = z2 & (b4l.h(str) == 1 && b4l.a(str, aVarM.l));
                    this.H = false;
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        pgu pguVar = this.f;
        if (pguVar == null || !z) {
            return;
        }
        pguVar.s();
    }

    @Override // defpackage.jbz
    public final int e(s88 s88Var, int i, boolean z) throws EOFException {
        ngu nguVar = this.a;
        int iB = nguVar.b(i);
        kl8 kl8Var = (kl8) nguVar.g;
        g30 g30Var = (g30) kl8Var.d;
        int i2 = s88Var.read(g30Var.a, ((int) (nguVar.a - kl8Var.b)) + g30Var.b, iB);
        if (i2 == -1) {
            if (z) {
                return -1;
            }
            k530.g();
            return 0;
        }
        long j = nguVar.a + ((long) i2);
        nguVar.a = j;
        kl8 kl8Var2 = (kl8) nguVar.g;
        if (j == kl8Var2.c) {
            nguVar.g = (kl8) kl8Var2.e;
        }
        return i2;
    }

    public final long h(int i) {
        this.v = Math.max(this.v, n(i));
        this.p -= i;
        int i2 = this.q + i;
        this.q = i2;
        int i3 = this.r + i;
        this.r = i3;
        int i4 = this.i;
        if (i3 >= i4) {
            this.r = i3 - i4;
        }
        int i5 = this.s - i;
        this.s = i5;
        int i6 = 0;
        if (i5 < 0) {
            this.s = 0;
        }
        t040 t040Var = this.c;
        SparseArray sparseArray = (SparseArray) t040Var.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((p7t) t040Var.e).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = t040Var.d;
            if (i8 > 0) {
                t040Var.d = i8 - 1;
            }
            i6 = i7;
        }
        if (this.p != 0) {
            return this.k[this.r];
        }
        int i9 = this.r;
        if (i9 == 0) {
            i9 = this.i;
        }
        int i10 = i9 - 1;
        return this.k[i10] + ((long) this.l[i10]);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public final void i(long j, boolean z) {
        Throwable th;
        ngu nguVar = this.a;
        synchronized (this) {
            try {
                try {
                    int i = this.p;
                    long jH = -1;
                    if (i != 0) {
                        long[] jArr = this.n;
                        int i2 = this.r;
                        if (j >= jArr[i2]) {
                            if (z) {
                                try {
                                    int i3 = this.s;
                                    if (i3 != i) {
                                        i = i3 + 1;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                            int iL = l(j, i2, i, false);
                            if (iL != -1) {
                                jH = h(iL);
                            }
                        }
                    }
                    nguVar.a(jH);
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        }
    }

    public final void j() {
        long jH;
        ngu nguVar = this.a;
        synchronized (this) {
            int i = this.p;
            jH = i == 0 ? -1L : h(i);
        }
        nguVar.a(jH);
    }

    public final long k(int i) {
        int i2 = this.q;
        int i3 = this.p;
        int i4 = (i2 + i3) - i;
        boolean z = false;
        ln1.w(i4 >= 0 && i4 <= i3 - this.s);
        int i5 = this.p - i4;
        this.p = i5;
        this.w = Math.max(this.v, n(i5));
        if (i4 == 0 && this.z) {
            z = true;
        }
        this.z = z;
        int i6 = this.x;
        if (i6 != -1 && i < i6) {
            this.x = -1;
        }
        int i7 = this.y;
        if (i7 != -1 && i < i7) {
            this.y = -1;
        }
        t040 t040Var = this.c;
        SparseArray sparseArray = (SparseArray) t040Var.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((p7t) t040Var.e).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        t040Var.d = sparseArray.size() > 0 ? Math.min(t040Var.d, sparseArray.size() - 1) : -1;
        int i8 = this.p;
        if (i8 == 0) {
            return 0L;
        }
        int iP = p(i8 - 1);
        return this.k[iP] + ((long) this.l[iP]);
    }

    public final int l(long j, int i, int i2, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.n[i];
            if (j2 > j) {
                break;
            }
            if (!z || (this.m[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.i) {
                i = 0;
            }
        }
        return i3;
    }

    public a m(a aVar) {
        if (this.I == 0 || aVar.u == Long.MAX_VALUE) {
            return aVar;
        }
        nud nudVarA = aVar.a();
        nudVarA.t = aVar.u + this.I;
        return new a(nudVarA);
    }

    public final long n(int i) {
        long jMax = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int iP = p(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            jMax = Math.max(jMax, this.n[iP]);
            if ((this.m[iP] & 1) != 0) {
                return jMax;
            }
            iP--;
            if (iP == -1) {
                iP = this.i - 1;
            }
        }
        return jMax;
    }

    public final int o() {
        return this.q + this.s;
    }

    public final int p(int i) {
        int i2 = this.r + i;
        int i3 = this.i;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final synchronized int q(long j, boolean z) throws Throwable {
        try {
            try {
                int iP = p(this.s);
                int i = this.s;
                int i2 = this.p;
                if (!(i != i2) || j < this.n[iP]) {
                    return 0;
                }
                if (j > this.w && z) {
                    return i2 - i;
                }
                int iL = l(j, iP, i2 - i, true);
                if (iL == -1) {
                    return 0;
                }
                return iL;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized a r() {
        return this.B ? null : this.E;
    }

    public final synchronized boolean s(boolean z) {
        a aVar;
        int iO = o();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && iO >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && o() >= this.y)) {
                if (((ogu) this.c.l(iO)).a != this.g) {
                    return true;
                }
                return t(p(this.s));
            }
        }
        if (!z && !this.z && ((aVar = this.E) == null || aVar == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean t(int i) {
        pxm pxmVar = this.h;
        if (pxmVar == null || pxmVar.w() == 4) {
            return true;
        }
        if ((this.m[i] & Pow2.MAX_POW2) != 0) {
            return false;
        }
        this.h.getClass();
        return false;
    }

    public final void u(a aVar, anc ancVar) {
        a aVar2 = this.g;
        boolean z = aVar2 == null;
        DrmInitData drmInitData = aVar2 == null ? null : aVar2.t;
        this.g = aVar;
        DrmInitData drmInitData2 = aVar.t;
        nt9 nt9Var = this.d;
        int iC = nt9Var.c(aVar);
        nud nudVarA = aVar.a();
        nudVarA.S = iC;
        ancVar.d = new a(nudVarA);
        ancVar.c = this.h;
        if (z || !Objects.equals(drmInitData, drmInitData2)) {
            pxm pxmVar = this.h;
            kt9 kt9Var = this.e;
            pxm pxmVarB = nt9Var.b(kt9Var, aVar);
            this.h = pxmVarB;
            ancVar.c = pxmVarB;
            if (pxmVar != null) {
                pxmVar.A(kt9Var);
            }
        }
    }

    public final synchronized long v() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return this.s != this.p ? this.j[p(this.s)] : this.F;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00a4  */
    public final int w(anc ancVar, ai8 ai8Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        v42 v42Var = this.b;
        synchronized (this) {
            ai8Var.g = false;
            int iO = o();
            int i3 = this.x;
            boolean z3 = i3 != -1 && iO >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if ((i3 == -1 && this.y != -1 && o() >= this.y) || z3) {
                    if (z) {
                    }
                    ai8Var.c = 4;
                    ai8Var.h = Long.MIN_VALUE;
                    i2 = -4;
                } else {
                    a aVar = ((ogu) this.c.l(iO)).a;
                    if (z2 || aVar != this.g) {
                        u(aVar, ancVar);
                    } else {
                        int iP = p(this.s);
                        if (t(iP)) {
                            ai8Var.c = this.m[iP];
                            if (this.s == this.p - 1 && (z || this.z)) {
                                ai8Var.b(536870912);
                            }
                            ai8Var.h = this.n[iP];
                            v42Var.c = this.l[iP];
                            v42Var.d = this.k[iP];
                            v42Var.e = this.o[iP];
                            i2 = -4;
                        } else {
                            ai8Var.g = true;
                            i2 = -3;
                        }
                    }
                }
            } else if (!z || this.z || z3) {
                ai8Var.c = 4;
                ai8Var.h = Long.MIN_VALUE;
                i2 = -4;
            } else {
                a aVar2 = this.E;
                if (aVar2 == null || (!z2 && aVar2 == this.g)) {
                    i2 = -3;
                } else {
                    u(aVar2, ancVar);
                }
            }
        }
        if (i2 == -4 && !ai8Var.e(4)) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                ngu nguVar = this.a;
                v42 v42Var2 = this.b;
                if (z4) {
                    ngu.e((kl8) nguVar.f, ai8Var, v42Var2, (lop) nguVar.d);
                } else {
                    nguVar.f = ngu.e((kl8) nguVar.f, ai8Var, v42Var2, (lop) nguVar.d);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void x(boolean z) {
        ngu nguVar = this.a;
        kl8 kl8Var = (kl8) nguVar.e;
        if (((g30) kl8Var.d) != null) {
            mq50 mq50Var = (mq50) nguVar.c;
            synchronized (mq50Var) {
                ((qo8) mq50Var.e).c.f(kl8Var);
                kl8 kl8Var2 = kl8Var;
                while (kl8Var2 != null) {
                    g30 g30Var = (g30) kl8Var2.d;
                    g30Var.getClass();
                    mq50Var.A(g30Var);
                    kl8Var2 = (kl8) kl8Var2.e;
                    if (kl8Var2 == null || ((g30) kl8Var2.d) == null) {
                        kl8Var2 = null;
                    }
                }
            }
            kl8Var.d = null;
            kl8Var.e = null;
        }
        kl8 kl8Var3 = (kl8) nguVar.e;
        int i = nguVar.b;
        ln1.F(((g30) kl8Var3.d) == null);
        kl8Var3.b = 0L;
        kl8Var3.c = i;
        kl8 kl8Var4 = (kl8) nguVar.e;
        nguVar.f = kl8Var4;
        nguVar.g = kl8Var4;
        nguVar.a = 0L;
        mq50 mq50Var2 = (mq50) nguVar.c;
        synchronized (mq50Var2) {
            ((qo8) mq50Var2.e).c.h();
        }
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.x = -1;
        this.y = -1;
        this.A = true;
        this.t = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = Long.MIN_VALUE;
        this.z = false;
        t040 t040Var = this.c;
        SparseArray sparseArray = (SparseArray) t040Var.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((p7t) t040Var.e).accept(sparseArray.valueAt(i2));
        }
        t040Var.d = -1;
        sparseArray.clear();
        if (z) {
            this.D = null;
            this.E = null;
            this.B = true;
            this.G = true;
        }
    }

    public final synchronized boolean y(int i) {
        synchronized (this) {
            this.s = 0;
            ngu nguVar = this.a;
            nguVar.f = (kl8) nguVar.e;
        }
        int i2 = this.q;
        if (i >= i2 && i <= this.p + i2) {
            int i3 = this.x;
            if (i3 != -1 && i >= i3) {
                return false;
            }
            int i4 = this.y;
            if (i4 != -1 && i >= i4) {
                return false;
            }
            this.t = Long.MIN_VALUE;
            this.s = i - i2;
            return true;
        }
        return false;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0093 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean z(long r12, boolean r14) {
        /*
            r11 = this;
            monitor-enter(r11)
            monitor-enter(r11)     // Catch: java.lang.Throwable -> L84
            r0 = 0
            r11.s = r0     // Catch: java.lang.Throwable -> L8c
            ngu r1 = r11.a     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r2 = r1.e     // Catch: java.lang.Throwable -> L8c
            kl8 r2 = (defpackage.kl8) r2     // Catch: java.lang.Throwable -> L8c
            r1.f = r2     // Catch: java.lang.Throwable -> L8c
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L89
            int r6 = r11.p(r0)     // Catch: java.lang.Throwable -> L7f
            long r1 = r11.u     // Catch: java.lang.Throwable -> L7f
            r3 = -9223372036854775808
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            long r4 = r11.w
            if (r3 == 0) goto L26
            long r4 = java.lang.Math.min(r4, r1)     // Catch: java.lang.Throwable -> L21
            goto L26
        L21:
            r0 = move-exception
            r12 = r0
            r3 = r11
            goto L95
        L26:
            int r1 = r11.s     // Catch: java.lang.Throwable -> L84
            int r2 = r11.p     // Catch: java.lang.Throwable -> L84
            r9 = 1
            if (r1 == r2) goto L2f
            r3 = r9
            goto L30
        L2f:
            r3 = r0
        L30:
            if (r3 == 0) goto L40
            long[] r3 = r11.n     // Catch: java.lang.Throwable -> L7f
            r7 = r3[r6]     // Catch: java.lang.Throwable -> L7f
            int r3 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r3 < 0) goto L40
            int r3 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r3 <= 0) goto L42
            if (r14 != 0) goto L42
        L40:
            r3 = r11
            goto L82
        L42:
            boolean r3 = r11.G     // Catch: java.lang.Throwable -> L7f
            r10 = -1
            if (r3 == 0) goto L66
            int r2 = r2 - r1
            r1 = r0
        L49:
            if (r1 >= r2) goto L5f
            long[] r3 = r11.n     // Catch: java.lang.Throwable -> L21
            r3 = r3[r6]     // Catch: java.lang.Throwable -> L21
            int r3 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r3 < 0) goto L55
            r2 = r1
            goto L63
        L55:
            int r6 = r6 + 1
            int r3 = r11.i     // Catch: java.lang.Throwable -> L21
            if (r6 != r3) goto L5c
            r6 = r0
        L5c:
            int r1 = r1 + 1
            goto L49
        L5f:
            if (r14 == 0) goto L62
            goto L63
        L62:
            r2 = r10
        L63:
            r3 = r11
            r4 = r12
            goto L6f
        L66:
            int r7 = r2 - r1
            r8 = 1
            r3 = r11
            r4 = r12
            int r2 = r3.l(r4, r6, r7, r8)     // Catch: java.lang.Throwable -> L7c
        L6f:
            if (r2 != r10) goto L73
            monitor-exit(r3)
            return r0
        L73:
            r3.t = r4     // Catch: java.lang.Throwable -> L7c
            int r11 = r3.s     // Catch: java.lang.Throwable -> L7c
            int r11 = r11 + r2
            r3.s = r11     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r3)
            return r9
        L7c:
            r0 = move-exception
        L7d:
            r12 = r0
            goto L95
        L7f:
            r0 = move-exception
            r3 = r11
            goto L7d
        L82:
            monitor-exit(r3)
            return r0
        L84:
            r0 = move-exception
            r3 = r11
        L86:
            r11 = r0
            r12 = r11
            goto L95
        L89:
            r0 = move-exception
            r3 = r11
            goto L86
        L8c:
            r0 = move-exception
            r3 = r11
        L8e:
            r11 = r0
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L93
            throw r11     // Catch: java.lang.Throwable -> L91
        L91:
            r0 = move-exception
            goto L86
        L93:
            r0 = move-exception
            goto L8e
        L95:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L7c
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qgu.z(long, boolean):boolean");
    }
}
