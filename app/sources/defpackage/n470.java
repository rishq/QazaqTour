package defpackage;

import android.util.SparseArray;
import com.google.android.gms.internal.ads.zzqr;
import com.google.android.gms.internal.ads.zzrb;
import com.google.android.gms.internal.ads.zzs;
import java.io.EOFException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class n470 implements xs30 {
    public final yyd a;
    public j470 d;
    public r670 e;
    public int m;
    public int n;
    public int o;
    public int p;
    public boolean t;
    public r670 w;
    public boolean y;
    public iq60 z;
    public final v42 b = new v42((byte) 5);
    public int f = 1000;
    public long[] g = new long[1000];
    public long[] h = new long[1000];
    public long[] k = new long[1000];
    public int[] j = new int[1000];
    public int[] i = new int[1000];
    public ws30[] l = new ws30[1000];
    public final t040 c = new t040(new sz50(12));
    public long q = Long.MIN_VALUE;
    public long r = Long.MIN_VALUE;
    public long s = Long.MIN_VALUE;
    public boolean v = true;
    public boolean u = true;
    public boolean x = true;

    public n470(m670 m670Var, m330 m330Var) {
        this.a = new yyd(m670Var);
    }

    @Override // defpackage.xs30
    public final void a(rd50 rd50Var, int i, int i2) {
        while (i > 0) {
            yyd yydVar = this.a;
            int iD = yydVar.d(i);
            kl8 kl8Var = (kl8) yydVar.e;
            d670 d670Var = (d670) kl8Var.d;
            byte[] bArr = d670Var.a;
            long j = yydVar.a - kl8Var.b;
            d670Var.getClass();
            rd50Var.f(bArr, (int) j, iD);
            i -= iD;
            long j2 = yydVar.a + ((long) iD);
            yydVar.a = j2;
            kl8 kl8Var2 = (kl8) yydVar.e;
            if (j2 == kl8Var2.c) {
                yydVar.e = (kl8) kl8Var2.e;
            }
        }
    }

    @Override // defpackage.xs30
    public final void b(int i, rd50 rd50Var) {
        a(rd50Var, i, 0);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00bf A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:21:0x003f, B:23:0x0044, B:27:0x005a, B:30:0x0061, B:34:0x0069, B:39:0x00a4, B:60:0x0111, B:62:0x011a, B:41:0x00bf, B:43:0x00c3, B:45:0x00d7, B:49:0x00e0, B:50:0x00e5, B:52:0x00eb, B:56:0x00f9, B:58:0x00fe, B:59:0x010e, B:68:0x0188), top: B:71:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c3 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:21:0x003f, B:23:0x0044, B:27:0x005a, B:30:0x0061, B:34:0x0069, B:39:0x00a4, B:60:0x0111, B:62:0x011a, B:41:0x00bf, B:43:0x00c3, B:45:0x00d7, B:49:0x00e0, B:50:0x00e5, B:52:0x00eb, B:56:0x00f9, B:58:0x00fe, B:59:0x010e, B:68:0x0188), top: B:71:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d7 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:21:0x003f, B:23:0x0044, B:27:0x005a, B:30:0x0061, B:34:0x0069, B:39:0x00a4, B:60:0x0111, B:62:0x011a, B:41:0x00bf, B:43:0x00c3, B:45:0x00d7, B:49:0x00e0, B:50:0x00e5, B:52:0x00eb, B:56:0x00f9, B:58:0x00fe, B:59:0x010e, B:68:0x0188), top: B:71:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00df  */
    /* JADX WARN: Code duplicated, block: B:52:0x00eb A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:21:0x003f, B:23:0x0044, B:27:0x005a, B:30:0x0061, B:34:0x0069, B:39:0x00a4, B:60:0x0111, B:62:0x011a, B:41:0x00bf, B:43:0x00c3, B:45:0x00d7, B:49:0x00e0, B:50:0x00e5, B:52:0x00eb, B:56:0x00f9, B:58:0x00fe, B:59:0x010e, B:68:0x0188), top: B:71:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fe A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:21:0x003f, B:23:0x0044, B:27:0x005a, B:30:0x0061, B:34:0x0069, B:39:0x00a4, B:60:0x0111, B:62:0x011a, B:41:0x00bf, B:43:0x00c3, B:45:0x00d7, B:49:0x00e0, B:50:0x00e5, B:52:0x00eb, B:56:0x00f9, B:58:0x00fe, B:59:0x010e, B:68:0x0188), top: B:71:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0187  */
    @Override // defpackage.xs30
    public final void c(long j, int i, int i2, int i3, ws30 ws30Var) {
        r670 r670Var;
        t040 t040Var;
        int i4;
        SparseArray sparseArray;
        int iKeyAt;
        boolean z;
        boolean z2;
        if (this.u) {
            if ((i & 1) == 0) {
                return;
            } else {
                this.u = false;
            }
        }
        if (this.x) {
            if (j < this.q) {
                return;
            }
            if ((i & 1) == 0) {
                if (!this.y) {
                    uwm.T("SampleQueue", "Overriding unexpected non-sync sample for format: ".concat(String.valueOf(this.w)));
                    this.y = true;
                }
                i |= 1;
            }
        }
        long j2 = (this.a.a - ((long) i2)) - ((long) i3);
        synchronized (this) {
            try {
                int i5 = this.m;
                if (i5 > 0) {
                    int i6 = i(i5 - 1);
                    i150.d(this.h[i6] + ((long) this.i[i6]) <= j2);
                }
                this.t = (536870912 & i) != 0;
                this.s = Math.max(this.s, j);
                int i7 = i(this.m);
                this.k[i7] = j;
                this.h[i7] = j2;
                this.i[i7] = i2;
                this.j[i7] = i;
                this.l[i7] = ws30Var;
                this.g[i7] = 0;
                if (((SparseArray) this.c.c).size() == 0) {
                    r670Var = this.w;
                    if (r670Var != null) {
                        throw null;
                    }
                    t040Var = this.c;
                    i4 = this.n + this.m;
                    m470 m470Var = new m470(r670Var);
                    sparseArray = (SparseArray) t040Var.c;
                    if (t040Var.d == -1) {
                        if (sparseArray.size() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        i150.f(z2);
                        t040Var.d = 0;
                    }
                    if (sparseArray.size() > 0) {
                        iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                        if (i4 >= iKeyAt) {
                            z = true;
                        } else {
                            z = false;
                        }
                        i150.d(z);
                        if (iKeyAt == i4) {
                            ((sz50) t040Var.e).mo635a(sparseArray.valueAt(sparseArray.size() - 1));
                        }
                    }
                    sparseArray.append(i4, m470Var);
                } else {
                    SparseArray sparseArray2 = (SparseArray) this.c.c;
                    if (!((m470) sparseArray2.valueAt(sparseArray2.size() - 1)).a.equals(this.w)) {
                        r670Var = this.w;
                        if (r670Var != null) {
                            throw null;
                        }
                        t040Var = this.c;
                        i4 = this.n + this.m;
                        m470 m470Var2 = new m470(r670Var);
                        sparseArray = (SparseArray) t040Var.c;
                        if (t040Var.d == -1) {
                            if (sparseArray.size() == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            i150.f(z2);
                            t040Var.d = 0;
                        }
                        if (sparseArray.size() > 0) {
                            iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                            if (i4 >= iKeyAt) {
                                z = true;
                            } else {
                                z = false;
                            }
                            i150.d(z);
                            if (iKeyAt == i4) {
                                ((sz50) t040Var.e).mo635a(sparseArray.valueAt(sparseArray.size() - 1));
                            }
                        }
                        sparseArray.append(i4, m470Var2);
                    }
                }
                int i8 = this.m + 1;
                this.m = i8;
                int i9 = this.f;
                if (i8 == i9) {
                    int i10 = i9 + 1000;
                    long[] jArr = new long[i10];
                    long[] jArr2 = new long[i10];
                    long[] jArr3 = new long[i10];
                    int[] iArr = new int[i10];
                    int[] iArr2 = new int[i10];
                    ws30[] ws30VarArr = new ws30[i10];
                    int i11 = this.o;
                    int i12 = i9 - i11;
                    System.arraycopy(this.h, i11, jArr2, 0, i12);
                    System.arraycopy(this.k, this.o, jArr3, 0, i12);
                    System.arraycopy(this.j, this.o, iArr, 0, i12);
                    System.arraycopy(this.i, this.o, iArr2, 0, i12);
                    System.arraycopy(this.l, this.o, ws30VarArr, 0, i12);
                    System.arraycopy(this.g, this.o, jArr, 0, i12);
                    int i13 = this.o;
                    System.arraycopy(this.h, 0, jArr2, i12, i13);
                    System.arraycopy(this.k, 0, jArr3, i12, i13);
                    System.arraycopy(this.j, 0, iArr, i12, i13);
                    System.arraycopy(this.i, 0, iArr2, i12, i13);
                    System.arraycopy(this.l, 0, ws30VarArr, i12, i13);
                    System.arraycopy(this.g, 0, jArr, i12, i13);
                    this.h = jArr2;
                    this.k = jArr3;
                    this.j = iArr;
                    this.i = iArr2;
                    this.l = ws30VarArr;
                    this.g = jArr;
                    this.o = 0;
                    this.f = i10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xs30
    public final int d(qt60 qt60Var, int i, boolean z) {
        return e(qt60Var, i, z);
    }

    @Override // defpackage.xs30
    public final int e(qt60 qt60Var, int i, boolean z) throws EOFException {
        yyd yydVar = this.a;
        int iD = yydVar.d(i);
        kl8 kl8Var = (kl8) yydVar.e;
        d670 d670Var = (d670) kl8Var.d;
        byte[] bArr = d670Var.a;
        long j = yydVar.a - kl8Var.b;
        d670Var.getClass();
        int iS = qt60Var.s(bArr, (int) j, iD);
        if (iS == -1) {
            if (z) {
                return -1;
            }
            k530.g();
            return 0;
        }
        long j2 = yydVar.a + ((long) iS);
        yydVar.a = j2;
        kl8 kl8Var2 = (kl8) yydVar.e;
        if (j2 == kl8Var2.c) {
            yydVar.e = (kl8) kl8Var2.e;
        }
        return iS;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0055 A[Catch: all -> 0x0053, TryCatch #0 {all -> 0x0053, blocks: (B:4:0x0002, B:8:0x0010, B:13:0x0022, B:15:0x003c, B:19:0x0057, B:18:0x0055), top: B:29:0x0002 }] */
    @Override // defpackage.xs30
    public final void f(r670 r670Var) {
        boolean z;
        synchronized (this) {
            z = false;
            try {
                this.v = false;
                r670 r670Var2 = this.w;
                int i = vi50.a;
                if (!Objects.equals(r670Var, r670Var2)) {
                    if (((SparseArray) this.c.c).size() == 0) {
                        this.w = r670Var;
                    } else {
                        SparseArray sparseArray = (SparseArray) this.c.c;
                        if (((m470) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(r670Var)) {
                            SparseArray sparseArray2 = (SparseArray) this.c.c;
                            r670Var = ((m470) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                            this.w = r670Var;
                        } else {
                            this.w = r670Var;
                        }
                    }
                    this.x = x540.f(r670Var.m, r670Var.j) & this.x;
                    this.y = false;
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        j470 j470Var = this.d;
        if (j470Var == null || !z) {
            return;
        }
        j470Var.n.post(j470Var.l);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0085 */
    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean g(long r11, boolean r13) {
        /*
            r10 = this;
            monitor-enter(r10)
            monitor-enter(r10)     // Catch: java.lang.Throwable -> L76
            r0 = 0
            r10.p = r0     // Catch: java.lang.Throwable -> L7e
            yyd r1 = r10.a     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r2 = r1.c     // Catch: java.lang.Throwable -> L7e
            kl8 r2 = (defpackage.kl8) r2     // Catch: java.lang.Throwable -> L7e
            r1.d = r2     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L7b
            int r6 = r10.i(r0)     // Catch: java.lang.Throwable -> L71
            int r1 = r10.p     // Catch: java.lang.Throwable -> L76
            int r7 = r10.m     // Catch: java.lang.Throwable -> L76
            r2 = 1
            if (r1 == r7) goto L1b
            r1 = r2
            goto L1c
        L1b:
            r1 = r0
        L1c:
            if (r1 == 0) goto L30
            long[] r1 = r10.k     // Catch: java.lang.Throwable -> L71
            r3 = r1[r6]     // Catch: java.lang.Throwable -> L71
            int r1 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r1 < 0) goto L30
            long r3 = r10.s     // Catch: java.lang.Throwable -> L71
            int r1 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r1 <= 0) goto L32
            if (r13 == 0) goto L30
            r13 = r2
            goto L32
        L30:
            r3 = r10
            goto L74
        L32:
            boolean r1 = r10.x     // Catch: java.lang.Throwable -> L71
            r9 = -1
            if (r1 == 0) goto L5b
            r1 = r0
        L38:
            if (r1 >= r7) goto L54
            long[] r3 = r10.k     // Catch: java.lang.Throwable -> L4c
            r3 = r3[r6]     // Catch: java.lang.Throwable -> L4c
            int r3 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r3 >= 0) goto L50
            int r6 = r6 + 1
            int r3 = r10.f     // Catch: java.lang.Throwable -> L4c
            if (r6 != r3) goto L49
            r6 = r0
        L49:
            int r1 = r1 + 1
            goto L38
        L4c:
            r0 = move-exception
            r11 = r0
            r3 = r10
            goto L87
        L50:
            r3 = r10
            r4 = r11
            r7 = r1
            goto L62
        L54:
            r3 = r10
            r4 = r11
            if (r13 == 0) goto L59
            goto L62
        L59:
            r7 = r9
            goto L62
        L5b:
            r8 = 1
            r3 = r10
            r4 = r11
            int r7 = r3.h(r4, r6, r7, r8)     // Catch: java.lang.Throwable -> L6e
        L62:
            if (r7 != r9) goto L65
            goto L74
        L65:
            r3.q = r4     // Catch: java.lang.Throwable -> L6e
            int r10 = r3.p     // Catch: java.lang.Throwable -> L6e
            int r10 = r10 + r7
            r3.p = r10     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r3)
            return r2
        L6e:
            r0 = move-exception
        L6f:
            r11 = r0
            goto L87
        L71:
            r0 = move-exception
            r3 = r10
            goto L6f
        L74:
            monitor-exit(r3)
            return r0
        L76:
            r0 = move-exception
            r3 = r10
        L78:
            r10 = r0
            r11 = r10
            goto L87
        L7b:
            r0 = move-exception
            r3 = r10
            goto L78
        L7e:
            r0 = move-exception
            r3 = r10
        L80:
            r10 = r0
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L85
            throw r10     // Catch: java.lang.Throwable -> L83
        L83:
            r0 = move-exception
            goto L78
        L85:
            r0 = move-exception
            goto L80
        L87:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L6e
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n470.g(long, boolean):boolean");
    }

    public final int h(long j, int i, int i2, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.k[i];
            if (j2 > j) {
                break;
            }
            if (!z || (this.j[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.f) {
                i = 0;
            }
        }
        return i3;
    }

    public final int i(int i) {
        int i2 = this.o + i;
        int i3 = this.f;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final long j(int i) {
        long j = this.r;
        long jMax = Long.MIN_VALUE;
        int i2 = 0;
        if (i != 0) {
            int i3 = i(i - 1);
            for (int i4 = 0; i4 < i; i4++) {
                jMax = Math.max(jMax, this.k[i3]);
                if ((this.j[i3] & 1) != 0) {
                    break;
                }
                i3--;
                if (i3 == -1) {
                    i3 = this.f - 1;
                }
            }
        }
        this.r = Math.max(j, jMax);
        this.m -= i;
        int i5 = this.n + i;
        this.n = i5;
        int i6 = this.o + i;
        this.o = i6;
        int i7 = this.f;
        if (i6 >= i7) {
            this.o = i6 - i7;
        }
        int i8 = this.p - i;
        this.p = i8;
        if (i8 < 0) {
            this.p = 0;
        }
        t040 t040Var = this.c;
        SparseArray sparseArray = (SparseArray) t040Var.c;
        while (i2 < sparseArray.size() - 1) {
            int i9 = i2 + 1;
            if (i5 < sparseArray.keyAt(i9)) {
                break;
            }
            ((sz50) t040Var.e).mo635a(sparseArray.valueAt(i2));
            sparseArray.removeAt(i2);
            int i10 = t040Var.d;
            if (i10 > 0) {
                t040Var.d = i10 - 1;
            }
            i2 = i9;
        }
        if (this.m != 0) {
            return this.h[this.o];
        }
        int i11 = this.o;
        if (i11 == 0) {
            i11 = this.f;
        }
        int i12 = i11 - 1;
        return this.h[i12] + ((long) this.i[i12]);
    }

    public final void k(r670 r670Var, f000 f000Var) {
        r670 r670Var2 = this.e;
        zzs zzsVar = r670Var2 == null ? null : r670Var2.q;
        this.e = r670Var;
        zzs zzsVar2 = r670Var.q;
        int i = zzsVar2 != null ? 1 : 0;
        r570 r570Var = new r570(r670Var);
        r570Var.I = i;
        f000Var.c = new r670(r570Var);
        f000Var.d = this.z;
        if (r670Var2 != null) {
            int i2 = vi50.a;
            if (Objects.equals(zzsVar, zzsVar2)) {
                return;
            }
        }
        iq60 iq60Var = zzsVar2 != null ? new iq60(new zzqr(new zzrb())) : null;
        this.z = iq60Var;
        f000Var.d = iq60Var;
    }

    public final void l() {
        long j;
        yyd yydVar = this.a;
        synchronized (this) {
            int i = this.m;
            j = i == 0 ? -1L : j(i);
        }
        yydVar.c(j);
    }

    public final void m(boolean z) {
        yyd yydVar = this.a;
        kl8 kl8Var = (kl8) yydVar.c;
        if (((d670) kl8Var.d) != null) {
            m670 m670Var = (m670) yydVar.f;
            synchronized (m670Var) {
                kl8 kl8Var2 = kl8Var;
                while (kl8Var2 != null) {
                    try {
                        d670[] d670VarArr = m670Var.d;
                        int i = m670Var.c;
                        m670Var.c = i + 1;
                        d670 d670Var = (d670) kl8Var2.d;
                        d670Var.getClass();
                        d670VarArr[i] = d670Var;
                        m670Var.b--;
                        kl8Var2 = (kl8) kl8Var2.e;
                        if (kl8Var2 == null || ((d670) kl8Var2.d) == null) {
                            kl8Var2 = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                m670Var.notifyAll();
            }
            kl8Var.d = null;
            kl8Var.e = null;
        }
        kl8 kl8Var3 = (kl8) yydVar.c;
        i150.f(((d670) kl8Var3.d) == null);
        kl8Var3.b = 0L;
        kl8Var3.c = 65536L;
        kl8 kl8Var4 = (kl8) yydVar.c;
        yydVar.d = kl8Var4;
        yydVar.e = kl8Var4;
        yydVar.a = 0L;
        ((m670) yydVar.f).b();
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.u = true;
        this.q = Long.MIN_VALUE;
        this.r = Long.MIN_VALUE;
        this.s = Long.MIN_VALUE;
        this.t = false;
        t040 t040Var = this.c;
        SparseArray sparseArray = (SparseArray) t040Var.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((sz50) t040Var.e).mo635a(sparseArray.valueAt(i2));
        }
        t040Var.d = -1;
        sparseArray.clear();
        if (z) {
            this.w = null;
            this.v = true;
            this.x = true;
        }
    }

    public final synchronized boolean n(boolean z) {
        int i = this.p;
        boolean z2 = false;
        if (i != this.m) {
            if (((m470) this.c.x(this.n + i)).a != this.e) {
                return true;
            }
            int i2 = i(this.p);
            if (this.z != null) {
                int i3 = this.j[i2];
            } else {
                z2 = true;
            }
            return z2;
        }
        if (z || this.t) {
            z2 = true;
        } else {
            r670 r670Var = this.w;
            if (r670Var != null) {
                if (r670Var == this.e) {
                    return false;
                }
                z2 = true;
            }
        }
        return z2;
    }
}
