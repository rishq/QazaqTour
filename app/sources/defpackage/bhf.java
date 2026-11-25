package defpackage;

import androidx.media3.common.a;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bhf implements f0a, zy30 {
    public String a;
    public boolean b;
    public final boolean[] c;
    public long d;
    public long e;
    public final Object f;
    public Object g;
    public Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Object m;
    public final Object n;

    public bhf(mxt mxtVar) {
        this.f = mxtVar;
        this.c = new boolean[3];
        this.i = new ujl(32, (byte) 1);
        this.j = new ujl(33, (byte) 1);
        this.k = new ujl(34, (byte) 1);
        this.l = new ujl(39, (byte) 1);
        this.m = new ujl(40, (byte) 1);
        this.e = -9223372036854775807L;
        this.n = new rd50();
    }

    @Override // defpackage.f0a
    public void a(lop lopVar) {
        int i;
        ((jbz) this.g).getClass();
        String str = va20.a;
        while (lopVar.a() > 0) {
            int i2 = lopVar.b;
            int i3 = lopVar.c;
            byte[] bArr = lopVar.a;
            this.d += (long) lopVar.a();
            ((jbz) this.g).g(lopVar.a(), lopVar);
            while (i2 < i3) {
                int iZ = kf60.z(bArr, i2, i3, this.c);
                if (iZ == i3) {
                    m(bArr, i2, i3);
                    return;
                }
                int i4 = (bArr[iZ + 3] & 126) >> 1;
                if (iZ <= 0 || bArr[iZ - 1] != 0) {
                    i = 3;
                } else {
                    iZ--;
                    i = 4;
                }
                int i5 = iZ;
                int i6 = i;
                int i7 = i5 - i2;
                if (i7 > 0) {
                    m(bArr, i2, i5);
                }
                int i8 = i3 - i5;
                long j = this.d - ((long) i8);
                l(j, i8, i7 < 0 ? -i7 : 0, this.e);
                n(j, i8, i4, this.e);
                i2 = i5 + i6;
            }
        }
    }

    @Override // defpackage.zy30
    public void b(boolean z) {
        i150.c((xs30) this.g);
        int i = vi50.a;
        if (z) {
            ((uy2) ((mxt) this.f).d).t(0);
            ahf ahfVar = (ahf) this.h;
            long j = this.d;
            ahfVar.l = ahfVar.b;
            ahfVar.b((int) (j - ahfVar.a));
            ahfVar.j = ahfVar.a;
            ahfVar.a = j;
            ahfVar.b(0);
            ahfVar.h = false;
        }
    }

    @Override // defpackage.zy30
    public void c() {
        this.d = 0L;
        this.e = -9223372036854775807L;
        cm60.Q(this.c);
        ((ujl) this.i).f();
        ((ujl) this.j).f();
        ((ujl) this.k).f();
        ((ujl) this.l).f();
        ((ujl) this.m).f();
        ((uy2) ((mxt) this.f).d).t(0);
        ahf ahfVar = (ahf) this.h;
        if (ahfVar != null) {
            ahfVar.e = false;
            ahfVar.f = false;
            ahfVar.g = false;
            ahfVar.h = false;
            ahfVar.i = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:54:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:57:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:65:0x020c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0240  */
    /* JADX WARN: Code duplicated, block: B:95:0x0251  */
    @Override // defpackage.zy30
    public void d(rd50 rd50Var) {
        uy2 uy2Var;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        uy2 uy2Var2 = (uy2) ((mxt) this.f).d;
        ujl ujlVar = (ujl) this.k;
        ujl ujlVar2 = (ujl) this.j;
        ujl ujlVar3 = (ujl) this.i;
        ujl ujlVar4 = (ujl) this.m;
        ujl ujlVar5 = (ujl) this.l;
        rd50 rd50Var2 = (rd50) this.n;
        i150.c((xs30) this.g);
        int i2 = vi50.a;
        while (rd50Var.n() > 0) {
            int i3 = rd50Var.b;
            int i4 = rd50Var.c;
            byte[] bArr = rd50Var.a;
            this.d += (long) rd50Var.n();
            ((xs30) this.g).b(rd50Var.n(), rd50Var);
            while (i3 < i4) {
                int iH = cm60.H(bArr, i3, i4, this.c);
                if (iH == i4) {
                    o(bArr, i3, i4);
                    return;
                }
                int i5 = iH + 3;
                int i6 = bArr[i5] & 126;
                int i7 = iH - i3;
                if (i7 > 0) {
                    o(bArr, i3, iH);
                }
                int i8 = i4 - iH;
                long j = this.d - ((long) i8);
                int i9 = i7 < 0 ? -i7 : 0;
                uy2 uy2Var3 = uy2Var2;
                long j2 = this.e;
                ahf ahfVar = (ahf) this.h;
                int i10 = i4;
                boolean z4 = this.b;
                if (ahfVar.i && ahfVar.f) {
                    ahfVar.l = ahfVar.b;
                    ahfVar.i = false;
                } else {
                    if (ahfVar.g || ahfVar.f) {
                        if (z4 && ahfVar.h) {
                            ahfVar.b(((int) (j - ahfVar.a)) + i8);
                        }
                        ahfVar.j = ahfVar.a;
                        ahfVar.k = ahfVar.d;
                        ahfVar.l = ahfVar.b;
                        ahfVar.h = true;
                    }
                    if (this.b) {
                        uy2Var = uy2Var3;
                    } else {
                        ujlVar3.h(i9);
                        ujlVar2.h(i9);
                        ujlVar.h(i9);
                        if (!ujlVar3.c && ujlVar2.c && ujlVar.c) {
                            String str = this.a;
                            int i11 = ujlVar3.e;
                            byte[] bArr2 = new byte[ujlVar2.e + i11 + ujlVar.e];
                            System.arraycopy(ujlVar3.d, 0, bArr2, 0, i11);
                            System.arraycopy(ujlVar2.d, 0, bArr2, ujlVar3.e, ujlVar2.e);
                            System.arraycopy(ujlVar.d, 0, bArr2, ujlVar3.e + ujlVar2.e, ujlVar.e);
                            String strC = null;
                            eo50 eo50VarK = cm60.K(ujlVar2.d, 3, ujlVar2.e, null);
                            sm50 sm50Var = eo50VarK.b;
                            if (sm50Var != null) {
                                int i12 = sm50Var.f;
                                int[] iArr = sm50Var.e;
                                strC = i250.c(sm50Var.a, sm50Var.b, sm50Var.c, sm50Var.d, iArr, i12);
                            }
                            r570 r570Var = new r570();
                            r570Var.a = str;
                            r570Var.a("video/mp2t");
                            r570Var.c("video/hevc");
                            r570Var.i = strC;
                            r570Var.s = eo50VarK.e;
                            r570Var.t = eo50VarK.f;
                            r570Var.z = new ur60(eo50VarK.i, eo50VarK.j, eo50VarK.k, null, eo50VarK.c + 8, eo50VarK.d + 8);
                            r570Var.w = eo50VarK.g;
                            r570Var.n = eo50VarK.h;
                            r570Var.A = eo50VarK.a + 1;
                            r570Var.o = Collections.singletonList(bArr2);
                            r670 r670Var = new r670(r570Var);
                            ((xs30) this.g).f(r670Var);
                            int i13 = r670Var.o;
                            if (i13 == -1) {
                                ea20.q();
                                return;
                            }
                            uy2Var3.getClass();
                            i150.f(i13 >= 0);
                            uy2Var = uy2Var3;
                            uy2Var.a = i13;
                            uy2Var.t(i13);
                            this.b = true;
                        } else {
                            uy2Var = uy2Var3;
                        }
                    }
                    if (ujlVar5.h(i9)) {
                        rd50Var2.h(cm60.J(ujlVar5.e, ujlVar5.d), ujlVar5.d);
                        rd50Var2.k(5);
                        uy2Var.s(j2, rd50Var2);
                    }
                    if (ujlVar4.h(i9)) {
                        rd50Var2.h(cm60.J(ujlVar4.e, ujlVar4.d), ujlVar4.d);
                        rd50Var2.k(5);
                        uy2Var.s(j2, rd50Var2);
                    }
                    i = i6 >> 1;
                    long j3 = this.e;
                    ahf ahfVar2 = (ahf) this.h;
                    boolean z5 = this.b;
                    ahfVar2.f = false;
                    ahfVar2.g = false;
                    ahfVar2.d = j3;
                    ahfVar2.c = 0;
                    ahfVar2.a = j;
                    if (i >= 32 || i == 40) {
                        z = true;
                        z2 = false;
                    } else {
                        if (!ahfVar2.h || ahfVar2.i) {
                            z2 = false;
                        } else {
                            if (z5) {
                                ahfVar2.b(i8);
                            }
                            z2 = false;
                            ahfVar2.h = false;
                        }
                        if (i <= 35 || i == 39) {
                            z = true;
                            ahfVar2.g = !ahfVar2.i;
                            ahfVar2.i = true;
                        } else {
                            z = true;
                        }
                    }
                    if (i >= 16 || i > 21) {
                        z3 = z2;
                    } else {
                        z3 = z;
                    }
                    ahfVar2.b = z3;
                    if (!z3 && i > 9) {
                        z = z2;
                    }
                    ahfVar2.e = z;
                    if (!this.b) {
                        ujlVar3.g(i);
                        ujlVar2.g(i);
                        ujlVar.g(i);
                    }
                    ujlVar5.g(i);
                    ujlVar4.g(i);
                    uy2Var2 = uy2Var;
                    i3 = i5;
                    i4 = i10;
                    bArr = bArr;
                }
                bArr = bArr;
                if (this.b) {
                    ujlVar3.h(i9);
                    ujlVar2.h(i9);
                    ujlVar.h(i9);
                    if (!ujlVar3.c) {
                        uy2Var = uy2Var3;
                    } else {
                        uy2Var = uy2Var3;
                    }
                } else {
                    uy2Var = uy2Var3;
                }
                if (ujlVar5.h(i9)) {
                    rd50Var2.h(cm60.J(ujlVar5.e, ujlVar5.d), ujlVar5.d);
                    rd50Var2.k(5);
                    uy2Var.s(j2, rd50Var2);
                }
                if (ujlVar4.h(i9)) {
                    rd50Var2.h(cm60.J(ujlVar4.e, ujlVar4.d), ujlVar4.d);
                    rd50Var2.k(5);
                    uy2Var.s(j2, rd50Var2);
                }
                i = i6 >> 1;
                long j4 = this.e;
                ahf ahfVar3 = (ahf) this.h;
                boolean z6 = this.b;
                ahfVar3.f = false;
                ahfVar3.g = false;
                ahfVar3.d = j4;
                ahfVar3.c = 0;
                ahfVar3.a = j;
                if (i >= 32) {
                    z = true;
                    z2 = false;
                } else {
                    z = true;
                    z2 = false;
                }
                if (i >= 16) {
                    z3 = z2;
                } else {
                    z3 = z2;
                }
                ahfVar3.b = z3;
                if (!z3) {
                    z = z2;
                }
                ahfVar3.e = z;
                if (!this.b) {
                    ujlVar3.g(i);
                    ujlVar2.g(i);
                    ujlVar.g(i);
                }
                ujlVar5.g(i);
                ujlVar4.g(i);
                uy2Var2 = uy2Var;
                i3 = i5;
                i4 = i10;
                bArr = bArr;
            }
        }
    }

    @Override // defpackage.f0a
    public void e() {
        this.d = 0L;
        this.e = -9223372036854775807L;
        kf60.v(this.c);
        ((ujl) this.i).c();
        ((ujl) this.j).c();
        ((ujl) this.k).c();
        ((ujl) this.l).c();
        ((ujl) this.m).c();
        ((uy2) ((tnt) this.f).d).e(0);
        ahf ahfVar = (ahf) this.h;
        if (ahfVar != null) {
            ahfVar.e = false;
            ahfVar.f = false;
            ahfVar.g = false;
            ahfVar.h = false;
            ahfVar.i = false;
        }
    }

    @Override // defpackage.f0a
    public void f() {
        ((jbz) this.g).getClass();
        String str = va20.a;
        ((uy2) ((tnt) this.f).d).e(0);
        l(this.d, 0, 0, this.e);
        n(this.d, 0, 48, this.e);
    }

    @Override // defpackage.f0a
    public void g(e7c e7cVar, a010 a010Var) {
        a010Var.a();
        a010Var.b();
        this.a = a010Var.e;
        a010Var.b();
        jbz jbzVarI = e7cVar.I(a010Var.d, 2);
        this.g = jbzVarI;
        this.h = new ahf(jbzVarI);
        ((tnt) this.f).h(e7cVar, a010Var);
    }

    @Override // defpackage.zy30
    public void h(int i, long j) {
        this.e = j;
    }

    @Override // defpackage.zy30
    public void i(es30 es30Var, a010 a010Var) {
        a010Var.c();
        a010Var.d();
        this.a = a010Var.e;
        a010Var.d();
        xs30 xs30VarV = es30Var.v(a010Var.d, 2);
        this.g = xs30VarV;
        this.h = new ahf(xs30VarV);
        ((mxt) this.f).E(es30Var, a010Var);
    }

    @Override // defpackage.f0a
    public void k(int i, long j) {
        this.e = j;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x014c  */
    public void l(long j, int i, int i2, long j2) {
        ujl ujlVar = (ujl) this.k;
        ujl ujlVar2 = (ujl) this.j;
        ujl ujlVar3 = (ujl) this.i;
        ujl ujlVar4 = (ujl) this.m;
        ujl ujlVar5 = (ujl) this.l;
        uy2 uy2Var = (uy2) ((tnt) this.f).d;
        lop lopVar = (lop) this.n;
        ahf ahfVar = (ahf) this.h;
        boolean z = this.b;
        if (ahfVar.i && ahfVar.f) {
            ahfVar.l = ahfVar.b;
            ahfVar.i = false;
        } else if (ahfVar.g || ahfVar.f) {
            if (z && ahfVar.h) {
                ahfVar.a(i + ((int) (j - ahfVar.a)));
            }
            ahfVar.j = ahfVar.a;
            ahfVar.k = ahfVar.d;
            ahfVar.l = ahfVar.b;
            ahfVar.h = true;
        }
        if (!this.b) {
            ujlVar3.b(i2);
            ujlVar2.b(i2);
            ujlVar.b(i2);
            if (ujlVar3.c && ujlVar2.c && ujlVar.c) {
                String str = this.a;
                int i3 = ujlVar3.e;
                byte[] bArr = new byte[ujlVar2.e + i3 + ujlVar.e];
                System.arraycopy(ujlVar3.d, 0, bArr, 0, i3);
                System.arraycopy(ujlVar2.d, 0, bArr, ujlVar3.e, ujlVar2.e);
                System.arraycopy(ujlVar.d, 0, bArr, ujlVar3.e + ujlVar2.e, ujlVar.e);
                yjl yjlVarL = kf60.L(ujlVar2.d, 3, ujlVar2.e, null);
                wjl wjlVar = yjlVarL.b;
                String strA = wjlVar != null ? gs4.a(wjlVar.a, wjlVar.b, wjlVar.c, wjlVar.d, wjlVar.e, wjlVar.f) : null;
                nud nudVar = new nud();
                nudVar.a = str;
                nudVar.n = b4l.n("video/mp2t");
                nudVar.o = b4l.n("video/hevc");
                nudVar.k = strA;
                nudVar.v = yjlVarL.e;
                nudVar.w = yjlVarL.f;
                nudVar.y = yjlVarL.g;
                nudVar.z = yjlVarL.h;
                nudVar.G = new xz4(yjlVarL.k, yjlVarL.l, yjlVarL.m, null, yjlVarL.c + 8, yjlVarL.d + 8);
                nudVar.D = yjlVarL.i;
                nudVar.q = yjlVarL.j;
                nudVar.H = yjlVarL.a + 1;
                nudVar.r = Collections.singletonList(bArr);
                a aVar = new a(nudVar);
                ((jbz) this.g).d(aVar);
                int i4 = aVar.r;
                ln1.F(i4 != -1);
                uy2Var.m(i4);
                this.b = true;
            }
        }
        if (ujlVar5.b(i2)) {
            lopVar.K(kf60.U(ujlVar5.e, ujlVar5.d), ujlVar5.d);
            lopVar.N(5);
            uy2Var.a(j2, lopVar);
        }
        if (ujlVar4.b(i2)) {
            lopVar.K(kf60.U(ujlVar4.e, ujlVar4.d), ujlVar4.d);
            lopVar.N(5);
            uy2Var.a(j2, lopVar);
        }
    }

    public void m(byte[] bArr, int i, int i2) {
        ahf ahfVar = (ahf) this.h;
        if (ahfVar.e) {
            int i3 = ahfVar.c;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                ahfVar.f = (bArr[i4] & 128) != 0;
                ahfVar.e = false;
            } else {
                ahfVar.c = (i2 - i) + i3;
            }
        }
        if (!this.b) {
            ((ujl) this.i).a(bArr, i, i2);
            ((ujl) this.j).a(bArr, i, i2);
            ((ujl) this.k).a(bArr, i, i2);
        }
        ((ujl) this.l).a(bArr, i, i2);
        ((ujl) this.m).a(bArr, i, i2);
    }

    public void n(long j, int i, int i2, long j2) {
        ahf ahfVar = (ahf) this.h;
        boolean z = this.b;
        ahfVar.f = false;
        ahfVar.g = false;
        ahfVar.d = j2;
        ahfVar.c = 0;
        ahfVar.a = j;
        if (i2 >= 32 && i2 != 40) {
            if (ahfVar.h && !ahfVar.i) {
                if (z) {
                    ahfVar.a(i);
                }
                ahfVar.h = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                ahfVar.g = !ahfVar.i;
                ahfVar.i = true;
            }
        }
        boolean z2 = i2 >= 16 && i2 <= 21;
        ahfVar.b = z2;
        ahfVar.e = z2 || i2 <= 9;
        if (!this.b) {
            ((ujl) this.i).d(i2);
            ((ujl) this.j).d(i2);
            ((ujl) this.k).d(i2);
        }
        ((ujl) this.l).d(i2);
        ((ujl) this.m).d(i2);
    }

    public void o(byte[] bArr, int i, int i2) {
        ahf ahfVar = (ahf) this.h;
        if (ahfVar.e) {
            int i3 = ahfVar.c;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                ahfVar.f = (bArr[i4] & 128) != 0;
                ahfVar.e = false;
            } else {
                ahfVar.c = (i2 - i) + i3;
            }
        }
        if (!this.b) {
            ((ujl) this.i).e(bArr, i, i2);
            ((ujl) this.j).e(bArr, i, i2);
            ((ujl) this.k).e(bArr, i, i2);
        }
        ((ujl) this.l).e(bArr, i, i2);
        ((ujl) this.m).e(bArr, i, i2);
    }

    public bhf(tnt tntVar) {
        this.f = tntVar;
        this.c = new boolean[3];
        this.i = new ujl(32, (byte) 0);
        this.j = new ujl(33, (byte) 0);
        this.k = new ujl(34, (byte) 0);
        this.l = new ujl(39, (byte) 0);
        this.m = new ujl(40, (byte) 0);
        this.e = -9223372036854775807L;
        this.n = new lop();
    }
}
