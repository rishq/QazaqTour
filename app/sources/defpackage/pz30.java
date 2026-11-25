package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pz30 implements cs30 {
    public final List a;
    public final rd50 b = new rd50(new byte[9400], 0);
    public final SparseIntArray c;
    public final ptr d;
    public final wku e;
    public final SparseArray f;
    public final SparseBooleanArray g;
    public final SparseBooleanArray h;
    public final kz30 i;
    public rt30 j;
    public es30 k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;

    public pz30(wku wkuVar, uh50 uh50Var, ptr ptrVar) {
        this.d = ptrVar;
        this.e = wkuVar;
        this.a = Collections.singletonList(uh50Var);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.g = sparseBooleanArray;
        this.h = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.f = sparseArray;
        this.c = new SparseIntArray();
        this.i = new kz30((byte) 1);
        this.k = es30.n1;
        this.o = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        int i = 0;
        while (true) {
            SparseArray sparseArray3 = this.f;
            if (i >= size) {
                sparseArray3.put(0, new oz30(new m330(this)));
                return;
            } else {
                sparseArray3.put(sparseArray2.keyAt(i), (tz30) sparseArray2.valueAt(i));
                i++;
            }
        }
    }

    @Override // defpackage.cs30
    public final List k() {
        m160 m160Var = o160.c;
        return g260.f;
    }

    /* JADX WARN: Code duplicated, block: B:155:0x0277  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [int] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [int] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.util.SparseArray] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [tz30] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.util.SparseBooleanArray] */
    @Override // defpackage.cs30
    public final int l(ds30 ds30Var, s5d s5dVar) throws EOFException, InterruptedIOException {
        ds30 ds30Var2;
        int i;
        ?? r3;
        long j;
        long jL0;
        long j2 = ((tr30) ds30Var).d;
        if (this.l) {
            long j3 = -9223372036854775807L;
            kz30 kz30Var = this.i;
            if (j2 != -1 && !kz30Var.c) {
                int i2 = this.o;
                rd50 rd50Var = kz30Var.b;
                if (i2 <= 0) {
                    kz30Var.b(ds30Var);
                    return 0;
                }
                if (kz30Var.e) {
                    if (kz30Var.g == -9223372036854775807L) {
                        kz30Var.b(ds30Var);
                        return 0;
                    }
                    if (kz30Var.d) {
                        long j4 = kz30Var.f;
                        if (j4 == -9223372036854775807L) {
                            kz30Var.b(ds30Var);
                            return 0;
                        }
                        uh50 uh50Var = kz30Var.a;
                        kz30Var.h = uh50Var.c(kz30Var.g) - uh50Var.b(j4);
                        kz30Var.b(ds30Var);
                        return 0;
                    }
                    tr30 tr30Var = (tr30) ds30Var;
                    int iMin = (int) Math.min(112800L, tr30Var.d);
                    if (tr30Var.e != 0) {
                        s5dVar.b = 0L;
                        return 1;
                    }
                    rd50Var.g(iMin);
                    tr30Var.g = 0;
                    tr30Var.B(rd50Var.a, 0, iMin, false);
                    int i3 = rd50Var.c;
                    for (int i4 = rd50Var.b; i4 < i3; i4++) {
                        if (rd50Var.a[i4] == 71) {
                            jL0 = x9j.l0(rd50Var, i4, i2);
                            if (jL0 != -9223372036854775807L) {
                                kz30Var.f = jL0;
                                kz30Var.d = true;
                                return 0;
                            }
                        }
                    }
                    jL0 = -9223372036854775807L;
                    kz30Var.f = jL0;
                    kz30Var.d = true;
                    return 0;
                }
                tr30 tr30Var2 = (tr30) ds30Var;
                long j5 = tr30Var2.d;
                int iMin2 = (int) Math.min(112800L, j5);
                long j6 = j5 - ((long) iMin2);
                if (tr30Var2.e != j6) {
                    s5dVar.b = j6;
                    return 1;
                }
                rd50Var.g(iMin2);
                tr30Var2.g = 0;
                tr30Var2.B(rd50Var.a, 0, iMin2, false);
                int i5 = rd50Var.b;
                int i6 = rd50Var.c;
                for (int i7 = i6 - 188; i7 >= i5; i7--) {
                    byte[] bArr = rd50Var.a;
                    int i8 = 0;
                    for (int i9 = -4; i9 <= 4; i9++) {
                        int i10 = (i9 * 188) + i7;
                        if (i10 >= i5 && i10 < i6 && bArr[i10] == 71) {
                            i8++;
                            if (i8 == 5) {
                                long jL1 = x9j.l0(rd50Var, i7, i2);
                                if (jL1 == -9223372036854775807L) {
                                    break;
                                }
                                j3 = jL1;
                                break;
                            }
                        } else {
                            i8 = 0;
                        }
                    }
                }
                kz30Var.g = j3;
                kz30Var.e = true;
                return 0;
            }
            if (this.m) {
                i = 1;
                j = 0;
            } else {
                this.m = true;
                long j7 = kz30Var.h;
                if (j7 != -9223372036854775807L) {
                    i = 1;
                    j = 0;
                    rt30 rt30Var = new rt30(new wku((byte) 11), new t040(this.o, kz30Var.a), j7, j7 + 1, 0L, j2, 188L, 940);
                    this.j = rt30Var;
                    this.k.w((pr30) rt30Var.b);
                } else {
                    i = 1;
                    j = 0;
                    this.k.w(new gs30(j7, 0L));
                }
            }
            if (this.n) {
                this.n = 0;
                m(j, j);
                if (((tr30) ds30Var).e != j) {
                    s5dVar.b = j;
                    return i;
                }
            }
            rt30 rt30Var2 = this.j;
            if (rt30Var2 != null && ((gb3) rt30Var2.d) != null) {
                return rt30Var2.d(ds30Var, s5dVar);
            }
            ds30Var2 = ds30Var;
        } else {
            ds30Var2 = ds30Var;
            i = 1;
            r3 = 0;
        }
        rd50 rd50Var2 = this.b;
        byte[] bArr2 = rd50Var2.a;
        if (9400 - rd50Var2.b < 188) {
            int iN = rd50Var2.n();
            if (iN > 0) {
                System.arraycopy(bArr2, rd50Var2.b, bArr2, r3, iN);
            }
            rd50Var2.h(iN, bArr2);
        }
        while (true) {
            int iN2 = rd50Var2.n();
            ?? r7 = this.f;
            if (iN2 >= 188) {
                int i11 = rd50Var2.b;
                int i12 = rd50Var2.c;
                byte[] bArr3 = rd50Var2.a;
                while (i11 < i12 && bArr3[i11] != 71) {
                    i11++;
                }
                rd50Var2.j(i11);
                int i13 = i11 + 188;
                int i14 = rd50Var2.c;
                if (i13 > i14) {
                    return r3;
                }
                int iO = rd50Var2.o();
                if ((8388608 & iO) != 0) {
                    rd50Var2.j(i13);
                    return r3;
                }
                ?? r6 = (4194304 & iO) != 0 ? 1 : r3;
                int i15 = iO & 32;
                int i16 = (iO >> 8) & 8191;
                ?? r8 = (iO & 16) != 0 ? (tz30) r7.get(i16) : 0;
                if (r8 == 0) {
                    rd50Var2.j(i13);
                    return r3;
                }
                int i17 = iO & 15;
                SparseIntArray sparseIntArray = this.c;
                int i18 = sparseIntArray.get(i16, i17 - 1);
                sparseIntArray.put(i16, i17);
                if (i18 == i17) {
                    rd50Var2.j(i13);
                    return r3;
                }
                if (i17 != ((i18 + 1) & 15)) {
                    r8.i();
                }
                if (i15 != 0) {
                    int iT = rd50Var2.t();
                    r6 = (r6 == true ? 1 : 0) | ((rd50Var2.t() & 64) != 0 ? 2 : r3);
                    rd50Var2.k(iT - 1);
                }
                boolean z = this.l;
                if (z || !this.h.get(i16, r3)) {
                    rd50Var2.i(i13);
                    r8.a(r6, rd50Var2);
                    rd50Var2.i(i14);
                    if (!z) {
                        if (this.l && j2 != -1) {
                            this.n = true;
                        }
                    }
                } else if (this.l) {
                    this.n = true;
                }
                rd50Var2.j(i13);
                return r3;
            }
            int i19 = rd50Var2.c;
            int iS = ((tr30) ds30Var2).s(bArr2, i19, 9400 - i19);
            if (iS == -1) {
                for (?? r9 = r3; r9 < r7.size(); r9++) {
                    tz30 tz30Var = (tz30) r7.valueAt(r9);
                    if (tz30Var instanceof jz30) {
                        jz30 jz30Var = (jz30) tz30Var;
                        if (jz30Var.c == 3 && jz30Var.j == -1) {
                            jz30Var.a(i, new rd50());
                        }
                    }
                    i = 1;
                }
                return -1;
            }
            rd50Var2.i(i19 + iS);
            i = 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    @Override // defpackage.cs30
    public final void m(long j, long j2) {
        rt30 rt30Var;
        long j3;
        SparseArray sparseArray = this.f;
        List list = this.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            uh50 uh50Var = (uh50) list.get(i);
            synchronized (uh50Var) {
                j3 = uh50Var.b;
            }
            if (j3 != -9223372036854775807L) {
                long jD = uh50Var.d();
                if (jD != -9223372036854775807L && jD != 0 && jD != j2) {
                    uh50Var.e(j2);
                }
            } else {
                uh50Var.e(j2);
            }
        }
        if (j2 != 0 && (rt30Var = this.j) != null) {
            rt30Var.e(j2);
        }
        this.b.g(0);
        this.c.clear();
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((tz30) sparseArray.valueAt(i2)).i();
        }
    }

    @Override // defpackage.cs30
    public final boolean n(ds30 ds30Var) throws EOFException, InterruptedIOException {
        byte[] bArr = this.b.a;
        tr30 tr30Var = (tr30) ds30Var;
        tr30Var.B(bArr, 0, 940, false);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    tr30Var.e(i);
                    return true;
                }
                if (bArr[(i2 * 188) + i] != 71) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    @Override // defpackage.cs30
    public final void o(es30 es30Var) {
        this.k = new tnt(es30Var, this.e);
    }
}
