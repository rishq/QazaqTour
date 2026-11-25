package defpackage;

import com.google.android.gms.internal.ads.zzaz;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class it30 implements cs30 {
    public final wku d;
    public int e;
    public jt30 g;
    public long j;
    public lt30 k;
    public int o;
    public boolean p;
    public final boolean c = true;
    public final rd50 a = new rd50(12);
    public final xm b = new xm();
    public es30 f = new kdw(10);
    public lt30[] i = new lt30[0];
    public long m = -1;
    public long n = -1;
    public int l = -1;
    public long h = -9223372036854775807L;

    public it30(wku wkuVar) {
        this.d = wkuVar;
    }

    @Override // defpackage.cs30
    public final List k() {
        m160 m160Var = o160.c;
        return g260.f;
    }

    /* JADX WARN: Code duplicated, block: B:189:0x03b2  */
    @Override // defpackage.cs30
    public final int l(ds30 ds30Var, s5d s5dVar) throws zzaz, EOFException, InterruptedIOException {
        boolean z;
        lt30 lt30Var;
        long j;
        int i;
        lt30 lt30Var2;
        long j2 = this.j;
        if (j2 != -1) {
            long j3 = ((tr30) ds30Var).e;
            if (j2 < j3 || j2 > 262144 + j3) {
                s5dVar.b = j2;
                z = true;
            } else {
                ((tr30) ds30Var).e((int) (j2 - j3));
                z = false;
            }
        } else {
            z = false;
        }
        this.j = -1L;
        if (z) {
            return 1;
        }
        int i2 = this.e;
        lt30 lt30Var3 = null;
        if (i2 == 0) {
            if (!n(ds30Var)) {
                throw zzaz.a(null, "AVI Header List not found");
            }
            ((tr30) ds30Var).e(12);
            this.e = 1;
            return 0;
        }
        xm xmVar = this.b;
        rd50 rd50Var = this.a;
        if (i2 == 1) {
            ((tr30) ds30Var).A(rd50Var.a, 0, 12, false);
            rd50Var.j(0);
            xmVar.a = rd50Var.p();
            xmVar.b = rd50Var.p();
            int i3 = xmVar.a;
            if (i3 != 1414744396) {
                throw zzaz.a(null, "LIST expected, found: " + i3);
            }
            int iP = rd50Var.p();
            if (iP == 1819436136) {
                this.l = xmVar.b;
                this.e = 2;
                return 0;
            }
            throw zzaz.a(null, "hdrl expected, found: " + iP);
        }
        if (i2 == 2) {
            int i4 = this.l - 4;
            rd50 rd50Var2 = new rd50(i4);
            ((tr30) ds30Var).A(rd50Var2.a, 0, i4, false);
            mt30 mt30VarC = mt30.c(1819436136, rd50Var2);
            int i5 = mt30VarC.b;
            if (i5 != 1819436136) {
                throw zzaz.a(null, "Unexpected header list type " + i5);
            }
            jt30 jt30Var = (jt30) mt30VarC.a(jt30.class);
            if (jt30Var == null) {
                throw zzaz.a(null, "AviHeader not found");
            }
            this.g = jt30Var;
            this.h = ((long) jt30Var.c) * ((long) jt30Var.a);
            ArrayList arrayList = new ArrayList();
            o160 o160Var = mt30VarC.a;
            int size = o160Var.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                zs30 zs30Var = (zs30) o160Var.get(i7);
                if (zs30Var.b() == 1819440243) {
                    mt30 mt30Var = (mt30) zs30Var;
                    int i8 = i6 + 1;
                    kt30 kt30Var = (kt30) mt30Var.a(kt30.class);
                    nt30 nt30Var = (nt30) mt30Var.a(nt30.class);
                    if (kt30Var == null) {
                        uwm.T("AviExtractor", "Missing Stream Header");
                    } else if (nt30Var == null) {
                        uwm.T("AviExtractor", "Missing Stream Format");
                    } else {
                        long jV = vi50.v(kt30Var.d, ((long) kt30Var.b) * 1000000, kt30Var.c, RoundingMode.DOWN);
                        r670 r670Var = nt30Var.a;
                        r570 r570Var = new r570(r670Var);
                        r570Var.b(i6);
                        int i9 = kt30Var.e;
                        if (i9 != 0) {
                            r570Var.m = i9;
                        }
                        ot30 ot30Var = (ot30) mt30Var.a(ot30.class);
                        if (ot30Var != null) {
                            r570Var.b = ot30Var.a;
                        }
                        int iB = x540.b(r670Var.m);
                        if (iB != 1) {
                            if (iB == 2) {
                                iB = 2;
                            }
                            if (lt30Var != null) {
                                arrayList.add(lt30Var);
                            }
                            i6 = i8;
                        }
                        xs30 xs30VarV = this.f.v(i6, iB);
                        xs30VarV.f(new r670(r570Var));
                        this.h = Math.max(this.h, jV);
                        lt30Var = new lt30(i6, kt30Var, xs30VarV);
                        if (lt30Var != null) {
                            arrayList.add(lt30Var);
                        }
                        i6 = i8;
                    }
                    lt30Var = null;
                    if (lt30Var != null) {
                        arrayList.add(lt30Var);
                    }
                    i6 = i8;
                }
            }
            this.i = (lt30[]) arrayList.toArray(new lt30[0]);
            this.f.u();
            this.e = 3;
            return 0;
        }
        int i10 = 4;
        if (i2 == 3) {
            long j4 = this.m;
            if (j4 != -1 && ((tr30) ds30Var).e != j4) {
                this.j = j4;
                return 0;
            }
            ((tr30) ds30Var).B(rd50Var.a, 0, 12, false);
            tr30 tr30Var = (tr30) ds30Var;
            tr30Var.g = 0;
            rd50Var.j(0);
            xmVar.a = rd50Var.p();
            xmVar.b = rd50Var.p();
            int iP2 = rd50Var.p();
            int i11 = xmVar.a;
            if (i11 == 1179011410) {
                tr30Var.e(12);
                return 0;
            }
            if (i11 != 1414744396 || iP2 != 1769369453) {
                this.j = tr30Var.e + ((long) xmVar.b) + 8;
                return 0;
            }
            long j5 = tr30Var.e;
            this.m = j5;
            long j6 = j5 + ((long) xmVar.b) + 8;
            this.n = j6;
            if (!this.p) {
                jt30 jt30Var2 = this.g;
                jt30Var2.getClass();
                if ((jt30Var2.b & 16) == 16) {
                    this.e = 4;
                    this.j = j6;
                    return 0;
                }
                this.f.w(new gs30(this.h, 0L));
                this.p = true;
            }
            this.j = tr30Var.e + 12;
            this.e = 6;
            return 0;
        }
        if (i2 == 4) {
            ((tr30) ds30Var).A(rd50Var.a, 0, 8, false);
            rd50Var.j(0);
            int iP3 = rd50Var.p();
            int iP4 = rd50Var.p();
            if (iP3 != 829973609) {
                this.j = ((tr30) ds30Var).e + ((long) iP4);
                return 0;
            }
            this.e = 5;
            this.o = iP4;
            return 0;
        }
        if (i2 != 5) {
            if (((tr30) ds30Var).e >= this.n) {
                return -1;
            }
            lt30 lt30Var4 = this.k;
            if (lt30Var4 != null) {
                xs30 xs30Var = lt30Var4.b;
                int i12 = lt30Var4.h;
                int iD = i12 - xs30Var.d(ds30Var, i12, false);
                lt30Var4.h = iD;
                boolean z2 = iD == 0;
                if (z2) {
                    if (lt30Var4.g > 0) {
                        int i13 = lt30Var4.i;
                        xs30Var.c((lt30Var4.e * ((long) i13)) / ((long) lt30Var4.f), Arrays.binarySearch(lt30Var4.n, i13) >= 0 ? 1 : 0, lt30Var4.g, 0, null);
                    }
                    lt30Var4.i++;
                }
                if (!z2) {
                    return 0;
                }
                this.k = null;
                return 0;
            }
            tr30 tr30Var2 = (tr30) ds30Var;
            if ((tr30Var2.e & 1) == 1) {
                tr30Var2.e(1);
            }
            tr30Var2.B(rd50Var.a, 0, 12, false);
            rd50Var.j(0);
            int iP5 = rd50Var.p();
            if (iP5 == 1414744396) {
                rd50Var.j(8);
                tr30Var2.e(rd50Var.p() != 1769369453 ? 8 : 12);
                tr30Var2.g = 0;
                return 0;
            }
            int iP6 = rd50Var.p();
            if (iP5 == 1263424842) {
                this.j = tr30Var2.e + ((long) iP6) + 8;
                return 0;
            }
            tr30Var2.e(8);
            tr30Var2.g = 0;
            for (lt30 lt30Var5 : this.i) {
                if (lt30Var5.c == iP5 || lt30Var5.d == iP5) {
                    lt30Var3 = lt30Var5;
                    break;
                }
            }
            if (lt30Var3 == null) {
                this.j = tr30Var2.e + ((long) iP6);
                return 0;
            }
            lt30Var3.g = iP6;
            lt30Var3.h = iP6;
            this.k = lt30Var3;
            return 0;
        }
        rd50 rd50Var3 = new rd50(this.o);
        ((tr30) ds30Var).A(rd50Var3.a, 0, this.o, false);
        if (rd50Var3.n() < 16) {
            j = 0;
        } else {
            int i14 = rd50Var3.b;
            rd50Var3.k(8);
            long jP = rd50Var3.p();
            long j7 = this.m;
            j = jP > j7 ? 0L : j7 + 8;
            rd50Var3.j(i14);
        }
        while (rd50Var3.n() >= 16) {
            int iP7 = rd50Var3.p();
            int iP8 = rd50Var3.p();
            long jP2 = ((long) rd50Var3.p()) + j;
            rd50Var3.k(i10);
            lt30[] lt30VarArr = this.i;
            int length = lt30VarArr.length;
            int i15 = 0;
            while (true) {
                if (i15 >= length) {
                    lt30Var2 = null;
                    break;
                }
                lt30Var2 = lt30VarArr[i15];
                if (lt30Var2.c == iP7 || lt30Var2.d == iP7) {
                    break;
                }
                i15++;
            }
            if (lt30Var2 != null) {
                boolean z3 = (iP8 & 16) == 16;
                if (lt30Var2.l == -1) {
                    lt30Var2.l = jP2;
                }
                if (z3) {
                    int i16 = lt30Var2.k;
                    int[] iArrCopyOf = lt30Var2.n;
                    if (i16 == iArrCopyOf.length) {
                        long[] jArr = lt30Var2.m;
                        lt30Var2.m = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                        int[] iArr = lt30Var2.n;
                        iArrCopyOf = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                        lt30Var2.n = iArrCopyOf;
                    }
                    long[] jArr2 = lt30Var2.m;
                    int i17 = lt30Var2.k;
                    jArr2[i17] = jP2;
                    iArrCopyOf[i17] = lt30Var2.j;
                    lt30Var2.k = i17 + 1;
                }
                lt30Var2.j++;
            }
            i10 = 4;
        }
        for (lt30 lt30Var6 : this.i) {
            lt30Var6.m = Arrays.copyOf(lt30Var6.m, lt30Var6.k);
            lt30Var6.n = Arrays.copyOf(lt30Var6.n, lt30Var6.k);
            if ((lt30Var6.c & 1651965952) == 1651965952 && lt30Var6.a.f != 0 && (i = lt30Var6.k) > 0) {
                lt30Var6.f = i;
            }
        }
        this.p = true;
        int length2 = this.i.length;
        es30 es30Var = this.f;
        long j8 = this.h;
        if (length2 == 0) {
            es30Var.w(new gs30(j8, 0L));
        } else {
            es30Var.w(new gs30(this, j8, (byte) 2));
        }
        this.e = 6;
        this.j = this.m;
        return 0;
    }

    @Override // defpackage.cs30
    public final void m(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (lt30 lt30Var : this.i) {
            if (lt30Var.k == 0) {
                lt30Var.i = 0;
            } else {
                lt30Var.i = lt30Var.n[vi50.k(lt30Var.m, j, true)];
            }
        }
        if (j == 0) {
            this.e = this.i.length != 0 ? 3 : 0;
        } else {
            this.e = 6;
        }
    }

    @Override // defpackage.cs30
    public final boolean n(ds30 ds30Var) {
        rd50 rd50Var = this.a;
        ds30Var.F(rd50Var.a, 0, 12);
        rd50Var.j(0);
        if (rd50Var.p() == 1179011410) {
            rd50Var.k(4);
            if (rd50Var.p() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.cs30
    public final void o(es30 es30Var) {
        this.e = 0;
        if (this.c) {
            es30Var = new tnt(es30Var, this.d);
        }
        this.f = es30Var;
        this.j = -1L;
    }
}
