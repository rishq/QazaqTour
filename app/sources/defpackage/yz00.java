package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.media3.common.ParserException;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yz00 implements c7c {
    public final byte a;
    public final int b;
    public final List c;
    public final lop d;
    public final SparseIntArray e;
    public final hs8 f;
    public final iox g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final mor k;
    public q5d l;
    public e7c m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public b010 r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public yz00(int i, int i2, iox ioxVar, pvy pvyVar, hs8 hs8Var) {
        this.f = hs8Var;
        this.a = i;
        this.b = i2;
        this.g = ioxVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(pvyVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(pvyVar);
        }
        this.d = new lop(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new mor((byte) 1);
        this.m = e7c.o0;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (b010) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new eav(new dgn(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.util.SparseArray] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.util.SparseBooleanArray] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [b010] */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) throws ParserException {
        d7c d7cVar2;
        ?? r1;
        int i;
        byte b;
        byte b2;
        byte b3;
        boolean z;
        long jU;
        long length = d7cVar.getLength();
        byte b4 = this.a;
        boolean z2 = b4 == 2;
        if (this.o) {
            long j = -9223372036854775807L;
            mor morVar = this.k;
            if (length != -1 && !z2 && !morVar.d) {
                int i2 = this.t;
                pvy pvyVar = morVar.b;
                lop lopVar = morVar.c;
                if (i2 <= 0) {
                    morVar.a(d7cVar);
                    return 0;
                }
                if (morVar.f) {
                    if (morVar.h == -9223372036854775807L) {
                        morVar.a(d7cVar);
                        return 0;
                    }
                    if (morVar.e) {
                        long j2 = morVar.g;
                        if (j2 == -9223372036854775807L) {
                            morVar.a(d7cVar);
                            return 0;
                        }
                        morVar.i = pvyVar.c(morVar.h) - pvyVar.b(j2);
                        morVar.a(d7cVar);
                        return 0;
                    }
                    int iMin = (int) Math.min(112800L, d7cVar.getLength());
                    if (d7cVar.getPosition() != 0) {
                        s5dVar.b = 0L;
                        return 1;
                    }
                    lopVar.J(iMin);
                    d7cVar.l();
                    d7cVar.J(lopVar.a, 0, iMin);
                    int i3 = lopVar.c;
                    for (int i4 = lopVar.b; i4 < i3; i4++) {
                        if (lopVar.a[i4] == 71) {
                            jU = isi.U(lopVar, i4, i2);
                            if (jU != -9223372036854775807L) {
                                morVar.g = jU;
                                morVar.e = true;
                                return 0;
                            }
                        }
                    }
                    jU = -9223372036854775807L;
                    morVar.g = jU;
                    morVar.e = true;
                    return 0;
                }
                long length2 = d7cVar.getLength();
                int iMin2 = (int) Math.min(112800L, length2);
                long j3 = length2 - ((long) iMin2);
                if (d7cVar.getPosition() != j3) {
                    s5dVar.b = j3;
                    return 1;
                }
                lopVar.J(iMin2);
                d7cVar.l();
                d7cVar.J(lopVar.a, 0, iMin2);
                int i5 = lopVar.b;
                int i6 = lopVar.c;
                for (int i7 = i6 - 188; i7 >= i5; i7--) {
                    byte[] bArr = lopVar.a;
                    int i8 = 0;
                    for (int i9 = -4; i9 <= 4; i9++) {
                        int i10 = (i9 * 188) + i7;
                        if (i10 >= i5 && i10 < i6 && bArr[i10] == 71) {
                            i8++;
                            if (i8 == 5) {
                                long jU2 = isi.U(lopVar, i7, i2);
                                if (jU2 == -9223372036854775807L) {
                                    break;
                                }
                                j = jU2;
                                break;
                            }
                        } else {
                            i8 = 0;
                        }
                    }
                }
                morVar.h = j;
                morVar.f = true;
                return 0;
            }
            if (this.p) {
                i = 1;
                z = false;
                b = b4;
            } else {
                this.p = true;
                long j4 = morVar.i;
                if (j4 != -9223372036854775807L) {
                    i = 1;
                    z = false;
                    b = b4;
                    q5d q5dVar = new q5d(new e0t(), new t040(this.t, morVar.b), j4, j4 + 1, 0L, length, 188L, 940);
                    this.l = q5dVar;
                    this.m.m((fb3) q5dVar.b);
                } else {
                    i = 1;
                    z = false;
                    b = b4;
                    this.m.m(new yw2(j4));
                }
            }
            if (this.q) {
                this.q = z;
                c(0L, 0L);
                if (d7cVar.getPosition() != 0) {
                    s5dVar.b = 0L;
                    return i;
                }
            }
            q5d q5dVar2 = this.l;
            if (q5dVar2 != null && ((gb3) q5dVar2.d) != null) {
                return q5dVar2.a(d7cVar, s5dVar);
            }
            d7cVar2 = d7cVar;
            r1 = z;
        } else {
            d7cVar2 = d7cVar;
            r1 = 0;
            i = 1;
            b = b4;
        }
        lop lopVar2 = this.d;
        byte[] bArr2 = lopVar2.a;
        if (9400 - lopVar2.b < 188) {
            int iA = lopVar2.a();
            if (iA > 0) {
                System.arraycopy(bArr2, lopVar2.b, bArr2, r1, iA);
            }
            lopVar2.K(iA, bArr2);
        }
        while (true) {
            int iA2 = lopVar2.a();
            ?? r7 = this.h;
            if (iA2 >= 188) {
                int i11 = lopVar2.b;
                int i12 = lopVar2.c;
                byte[] bArr3 = lopVar2.a;
                int i13 = i11;
                while (i13 < i12 && bArr3[i13] != 71) {
                    i13++;
                }
                lopVar2.M(i13);
                int i14 = i13 + 188;
                if (i14 > i12) {
                    int i15 = (i13 - i11) + this.s;
                    this.s = i15;
                    b2 = b;
                    b3 = 2;
                    if (b2 == 2 && i15 > 376) {
                        throw ParserException.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b2 = b;
                    b3 = 2;
                    this.s = r1;
                }
                int i16 = lopVar2.c;
                if (i14 > i16) {
                    return r1;
                }
                int iM = lopVar2.m();
                if ((8388608 & iM) != 0) {
                    lopVar2.M(i14);
                    return r1;
                }
                ?? r10 = (4194304 & iM) != 0 ? 1 : r1;
                int i17 = (2096896 & iM) >> 8;
                ?? r14 = (iM & 32) != 0 ? 1 : r1;
                ?? r8 = (iM & 16) != 0 ? (b010) r7.get(i17) : 0;
                if (r8 == 0) {
                    lopVar2.M(i14);
                    return r1;
                }
                if (b2 != b3) {
                    int i18 = iM & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        lopVar2.M(i14);
                        return r1;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        r8.e();
                    }
                }
                if (r14 != 0) {
                    int iZ = lopVar2.z();
                    r10 = (r10 == true ? 1 : 0) | ((lopVar2.z() & 64) != 0 ? b3 : r1);
                    lopVar2.N(iZ - 1);
                }
                boolean z3 = this.o;
                if (b2 == b3 || z3 || !this.j.get(i17, r1)) {
                    lopVar2.L(i14);
                    r8.a(r10, lopVar2);
                    lopVar2.L(i16);
                }
                if (b2 != b3 && !z3 && this.o && length != -1) {
                    this.q = true;
                }
                lopVar2.M(i14);
                return r1;
            }
            int i20 = lopVar2.c;
            int i21 = d7cVar2.read(bArr2, i20, 9400 - i20);
            if (i21 == -1) {
                for (?? r4 = r1; r4 < r7.size(); r4++) {
                    b010 b010Var = (b010) r7.valueAt(r4);
                    if (b010Var instanceof l3q) {
                        l3q l3qVar = (l3q) b010Var;
                        ?? r3 = (!z2 || l3qVar.d()) ? i : r1;
                        int i22 = l3qVar.c;
                        if (((i22 == 3 && l3qVar.j == -1) || i22 == i) && ((!z2 || !(l3qVar.a instanceof tgf)) && r3 != 0)) {
                            l3qVar.a(1, new lop());
                        }
                    }
                    i = 1;
                }
                return -1;
            }
            lopVar2.L(i20 + i21);
            i = 1;
        }
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) throws EOFException, InterruptedIOException {
        byte[] bArr = this.d.a;
        ym8 ym8Var = (ym8) d7cVar;
        ym8Var.g(bArr, 0, 940, false);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    ym8Var.f(i, false);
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

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        q5d q5dVar;
        long j3;
        SparseArray sparseArray = this.h;
        List list = this.c;
        ln1.F(this.a != 2);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            pvy pvyVar = (pvy) list.get(i);
            synchronized (pvyVar) {
                j3 = pvyVar.b;
            }
            boolean z = j3 == -9223372036854775807L;
            if (!z) {
                long jD = pvyVar.d();
                z = (jD == -9223372036854775807L || jD == 0 || jD == j2) ? false : true;
            }
            if (z) {
                pvyVar.f(j2);
            }
        }
        if (j2 != 0 && (q5dVar = this.l) != null) {
            q5dVar.c(j2);
        }
        this.d.J(0);
        this.e.clear();
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((b010) sparseArray.valueAt(i2)).e();
        }
        this.s = 0;
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        if ((this.b & 1) == 0) {
            e7cVar = new rc2(e7cVar, this.g);
        }
        this.m = e7cVar;
    }

    @Override // defpackage.c7c
    public final void release() {
    }
}
