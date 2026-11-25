package defpackage;

import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wgf implements f0a, zy30 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public static final float[] m = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final boolean[] a;
    public long b;
    public String c;
    public boolean d;
    public long e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public Object j;
    public Object k;

    public wgf(g620 g620Var) {
        this.f = g620Var;
        this.a = new boolean[4];
        ugf ugfVar = new ugf();
        ugfVar.e = new byte[128];
        this.h = ugfVar;
        this.e = -9223372036854775807L;
        this.i = new ujl(178, (byte) 1);
        this.g = new rd50();
    }

    /* JADX WARN: Code duplicated, block: B:107:0x028a  */
    /* JADX WARN: Code duplicated, block: B:110:0x028f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0291  */
    @Override // defpackage.f0a
    public void a(lop lopVar) {
        lop lopVar2;
        int i;
        int i2;
        lop lopVar3;
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        int i4;
        float f;
        lopVar = lopVar;
        lop lopVar4 = (lop) this.g;
        ugf ugfVar = (ugf) this.h;
        ujl ujlVar = (ujl) this.i;
        ((vgf) this.j).getClass();
        ((jbz) this.k).getClass();
        int i5 = lopVar.b;
        int i6 = lopVar.c;
        byte[] bArr = lopVar.a;
        this.b += (long) lopVar.a();
        ((jbz) this.k).g(lopVar.a(), lopVar);
        while (true) {
            int iZ = kf60.z(bArr, i5, i6, this.a);
            if (iZ == i6) {
                if (!this.d) {
                    ugfVar.a(bArr, i5, i6);
                }
                ((vgf) this.j).a(bArr, i5, i6);
                if (ujlVar != null) {
                    ujlVar.a(bArr, i5, i6);
                    return;
                }
                return;
            }
            int i7 = iZ + 3;
            byte b = lopVar.a[i7];
            int i8 = b & 255;
            int i9 = iZ - i5;
            if (this.d) {
                lopVar2 = lopVar4;
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    ugfVar.a(bArr, i5, iZ);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b2 = ugfVar.b;
                if (b2 != 0) {
                    i = i6;
                    i2 = i7;
                    if (b2 == 1) {
                        lopVar2 = lopVar4;
                        i4 = 0;
                        if (i8 != 181) {
                            sm30.I("H263Reader", "Unexpected start code value");
                            ugfVar.a = false;
                            ugfVar.c = 0;
                            ugfVar.b = (byte) 0;
                        } else {
                            ugfVar.b = (byte) 2;
                        }
                    } else if (b2 != 2) {
                        int i11 = i10;
                        if (b2 == 3) {
                            lopVar2 = lopVar4;
                            if ((b & 240) != 32) {
                                sm30.I("H263Reader", "Unexpected start code value");
                                i4 = 0;
                                ugfVar.a = false;
                                ugfVar.c = 0;
                                ugfVar.b = (byte) 0;
                            } else {
                                i4 = 0;
                                ugfVar.d = ugfVar.c;
                                ugfVar.b = (byte) 4;
                            }
                        } else {
                            if (b2 != 4) {
                                ea20.q();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                ugfVar.c -= i11;
                                ugfVar.a = false;
                                jbz jbzVar = (jbz) this.k;
                                int i12 = ugfVar.d;
                                String str = this.c;
                                str.getClass();
                                byte[] bArrCopyOf = Arrays.copyOf(ugfVar.e, ugfVar.c);
                                lopVar2 = lopVar4;
                                xb4 xb4Var = new xb4(bArrCopyOf, bArrCopyOf.length, (byte) 1);
                                xb4Var.p(i12);
                                xb4Var.p(4);
                                xb4Var.n();
                                xb4Var.o(8);
                                if (xb4Var.f()) {
                                    xb4Var.o(4);
                                    xb4Var.o(3);
                                }
                                int iG = xb4Var.g(4);
                                if (iG == 15) {
                                    int iG2 = xb4Var.g(8);
                                    int iG3 = xb4Var.g(8);
                                    if (iG3 == 0) {
                                        sm30.I("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                    } else {
                                        f = iG2 / iG3;
                                    }
                                } else if (iG < 7) {
                                    f = l[iG];
                                } else {
                                    sm30.I("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                }
                                if (xb4Var.f()) {
                                    xb4Var.o(2);
                                    xb4Var.o(1);
                                    if (xb4Var.f()) {
                                        xb4Var.o(15);
                                        xb4Var.n();
                                        xb4Var.o(15);
                                        xb4Var.n();
                                        xb4Var.o(15);
                                        xb4Var.n();
                                        xb4Var.o(3);
                                        xb4Var.o(11);
                                        xb4Var.n();
                                        xb4Var.o(15);
                                        xb4Var.n();
                                    }
                                }
                                if (xb4Var.g(2) != 0) {
                                    sm30.I("H263Reader", "Unhandled video object layer shape");
                                }
                                xb4Var.n();
                                int iG4 = xb4Var.g(16);
                                xb4Var.n();
                                if (xb4Var.f()) {
                                    if (iG4 == 0) {
                                        sm30.I("H263Reader", "Invalid vop_increment_time_resolution");
                                    } else {
                                        int i13 = 0;
                                        for (int i14 = iG4 - 1; i14 > 0; i14 >>= 1) {
                                            i13++;
                                        }
                                        xb4Var.o(i13);
                                    }
                                }
                                xb4Var.n();
                                int iG5 = xb4Var.g(13);
                                xb4Var.n();
                                int iG6 = xb4Var.g(13);
                                xb4Var.n();
                                xb4Var.n();
                                nud nudVar = new nud();
                                nudVar.a = str;
                                nudVar.n = b4l.n("video/mp2t");
                                nudVar.o = b4l.n("video/mp4v-es");
                                nudVar.v = iG5;
                                nudVar.w = iG6;
                                nudVar.D = f;
                                nudVar.r = Collections.singletonList(bArrCopyOf);
                                yjx.s(nudVar, jbzVar);
                                this.d = true;
                            } else {
                                lopVar2 = lopVar4;
                                i4 = 0;
                            }
                        }
                    } else {
                        lopVar2 = lopVar4;
                        i4 = 0;
                        if (i8 > 31) {
                            sm30.I("H263Reader", "Unexpected start code value");
                            ugfVar.a = false;
                            ugfVar.c = 0;
                            ugfVar.b = (byte) 0;
                        } else {
                            ugfVar.b = (byte) 3;
                        }
                    }
                } else {
                    lopVar2 = lopVar4;
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        ugfVar.b = (byte) 1;
                        ugfVar.a = true;
                    }
                }
                ugfVar.a(ugf.f, i4, 3);
            }
            ((vgf) this.j).a(bArr, i5, iZ);
            if (ujlVar != null) {
                if (i9 > 0) {
                    ujlVar.a(bArr, i5, iZ);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (ujlVar.b(i3)) {
                    int iU = kf60.U(ujlVar.e, ujlVar.d);
                    String str2 = va20.a;
                    lopVar3 = lopVar2;
                    lopVar3.K(iU, ujlVar.d);
                    ((hys) this.f).g(this.e, lopVar3);
                } else {
                    lopVar3 = lopVar2;
                }
                if (i8 == 178) {
                    lopVar = lopVar;
                    z = true;
                    if (lopVar.a[iZ + 2] == 1) {
                        ujlVar.d(i8);
                    }
                }
                int i15 = i - iZ;
                ((vgf) this.j).b(i15, this.b - ((long) i15), this.d);
                vgf vgfVar = (vgf) this.j;
                long j = this.e;
                vgfVar.d = i8;
                vgfVar.c = false;
                if (i8 != 182 || i8 == 179) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                vgfVar.a = z2;
                if (i8 == 182) {
                    z3 = z;
                } else {
                    z3 = false;
                }
                vgfVar.b = z3;
                vgfVar.e = 0;
                vgfVar.g = j;
                lopVar4 = lopVar3;
                i6 = i;
                i5 = i2;
            } else {
                lopVar3 = lopVar2;
            }
            z = true;
            int i16 = i - iZ;
            ((vgf) this.j).b(i16, this.b - ((long) i16), this.d);
            vgf vgfVar2 = (vgf) this.j;
            long j2 = this.e;
            vgfVar2.d = i8;
            vgfVar2.c = false;
            if (i8 != 182) {
                z2 = z;
            } else {
                z2 = z;
            }
            vgfVar2.a = z2;
            if (i8 == 182) {
                z3 = z;
            } else {
                z3 = false;
            }
            vgfVar2.b = z3;
            vgfVar2.e = 0;
            vgfVar2.g = j2;
            lopVar4 = lopVar3;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // defpackage.zy30
    public void b(boolean z) {
        i150.c((vgf) this.j);
        if (z) {
            ((vgf) this.j).d(0, this.b, this.d);
            vgf vgfVar = (vgf) this.j;
            vgfVar.a = false;
            vgfVar.b = false;
            vgfVar.c = false;
            vgfVar.d = -1;
        }
    }

    @Override // defpackage.zy30
    public void c() {
        cm60.Q(this.a);
        ugf ugfVar = (ugf) this.h;
        ugfVar.a = false;
        ugfVar.c = 0;
        ugfVar.b = (byte) 0;
        vgf vgfVar = (vgf) this.j;
        if (vgfVar != null) {
            vgfVar.a = false;
            vgfVar.b = false;
            vgfVar.c = false;
            vgfVar.d = -1;
        }
        ((ujl) this.i).f();
        this.b = 0L;
        this.e = -9223372036854775807L;
    }

    @Override // defpackage.zy30
    public void d(rd50 rd50Var) {
        rd50 rd50Var2;
        int i;
        int i2;
        int i3;
        rd50 rd50Var3;
        rd50 rd50Var4;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        float f;
        rd50 rd50Var5 = rd50Var;
        rd50 rd50Var6 = (rd50) this.g;
        ugf ugfVar = (ugf) this.h;
        ujl ujlVar = (ujl) this.i;
        i150.c((vgf) this.j);
        i150.c((xs30) this.k);
        int i6 = rd50Var5.b;
        int i7 = rd50Var5.c;
        byte[] bArr = rd50Var5.a;
        this.b += (long) rd50Var5.n();
        ((xs30) this.k).b(rd50Var5.n(), rd50Var5);
        while (true) {
            int iH = cm60.H(bArr, i6, i7, this.a);
            if (iH == i7) {
                break;
            }
            int i8 = iH + 3;
            byte b = rd50Var5.a[i8];
            int i9 = b & 255;
            int i10 = iH - i6;
            if (this.d) {
                rd50Var2 = rd50Var6;
                i = i7;
                i2 = i8;
            } else {
                if (i10 > 0) {
                    ugfVar.b(bArr, i6, iH);
                }
                int i11 = i10 < 0 ? -i10 : 0;
                byte b2 = ugfVar.b;
                if (b2 != 0) {
                    i = i7;
                    i2 = i8;
                    if (b2 == 1) {
                        rd50Var2 = rd50Var6;
                        i5 = 0;
                        if (i9 != 181) {
                            uwm.T("H263Reader", "Unexpected start code value");
                            ugfVar.a = false;
                            ugfVar.c = 0;
                            ugfVar.b = (byte) 0;
                        } else {
                            ugfVar.b = (byte) 2;
                        }
                    } else if (b2 == 2) {
                        rd50Var2 = rd50Var6;
                        i5 = 0;
                        if (i9 > 31) {
                            uwm.T("H263Reader", "Unexpected start code value");
                            ugfVar.a = false;
                            ugfVar.c = 0;
                            ugfVar.b = (byte) 0;
                        } else {
                            ugfVar.b = (byte) 3;
                        }
                    } else if (b2 == 3) {
                        rd50Var2 = rd50Var6;
                        if ((b & 240) != 32) {
                            uwm.T("H263Reader", "Unexpected start code value");
                            i5 = 0;
                            ugfVar.a = false;
                            ugfVar.c = 0;
                            ugfVar.b = (byte) 0;
                        } else {
                            i5 = 0;
                            ugfVar.d = ugfVar.c;
                            ugfVar.b = (byte) 4;
                        }
                    } else if (i9 == 179 || i9 == 181) {
                        ugfVar.c -= i11;
                        ugfVar.a = false;
                        xs30 xs30Var = (xs30) this.k;
                        int i12 = ugfVar.d;
                        String str = this.c;
                        str.getClass();
                        byte[] bArrCopyOf = Arrays.copyOf(ugfVar.e, ugfVar.c);
                        rd50Var2 = rd50Var6;
                        xb4 xb4Var = new xb4(bArrCopyOf, bArrCopyOf.length, (byte) 4);
                        xb4Var.L(i12);
                        xb4Var.L(4);
                        xb4Var.J();
                        xb4Var.K(8);
                        if (xb4Var.M()) {
                            xb4Var.K(4);
                            xb4Var.K(3);
                        }
                        int iV = xb4Var.v(4);
                        if (iV == 15) {
                            int iV2 = xb4Var.v(8);
                            int iV3 = xb4Var.v(8);
                            if (iV3 == 0) {
                                uwm.T("H263Reader", "Invalid aspect ratio");
                                f = 1.0f;
                            } else {
                                f = iV2 / iV3;
                            }
                        } else if (iV < 7) {
                            f = m[iV];
                        } else {
                            uwm.T("H263Reader", "Invalid aspect ratio");
                            f = 1.0f;
                        }
                        if (xb4Var.M()) {
                            xb4Var.K(2);
                            xb4Var.K(1);
                            if (xb4Var.M()) {
                                xb4Var.K(15);
                                xb4Var.J();
                                xb4Var.K(15);
                                xb4Var.J();
                                xb4Var.K(15);
                                xb4Var.J();
                                xb4Var.K(3);
                                xb4Var.K(11);
                                xb4Var.J();
                                xb4Var.K(15);
                                xb4Var.J();
                            }
                        }
                        if (xb4Var.v(2) != 0) {
                            uwm.T("H263Reader", "Unhandled video object layer shape");
                        }
                        xb4Var.J();
                        int iV4 = xb4Var.v(16);
                        xb4Var.J();
                        if (xb4Var.M()) {
                            if (iV4 == 0) {
                                uwm.T("H263Reader", "Invalid vop_increment_time_resolution");
                            } else {
                                int i13 = iV4 - 1;
                                int i14 = 0;
                                while (i13 > 0) {
                                    i13 >>= 1;
                                    i14++;
                                }
                                xb4Var.K(i14);
                            }
                        }
                        xb4Var.J();
                        int iV5 = xb4Var.v(13);
                        xb4Var.J();
                        int iV6 = xb4Var.v(13);
                        xb4Var.J();
                        xb4Var.J();
                        r570 r570Var = new r570();
                        r570Var.a = str;
                        r570Var.a("video/mp2t");
                        r570Var.c("video/mp4v-es");
                        r570Var.s = iV5;
                        r570Var.t = iV6;
                        r570Var.w = f;
                        r570Var.o = Collections.singletonList(bArrCopyOf);
                        xs30Var.f(new r670(r570Var));
                        this.d = true;
                    } else {
                        rd50Var2 = rd50Var6;
                        i5 = 0;
                    }
                } else {
                    rd50Var2 = rd50Var6;
                    i = i7;
                    i2 = i8;
                    i5 = 0;
                    if (i9 == 176) {
                        ugfVar.b = (byte) 1;
                        ugfVar.a = true;
                    }
                }
                ugfVar.b(ugf.g, i5, 3);
            }
            ((vgf) this.j).c(bArr, i6, iH);
            if (i10 > 0) {
                ujlVar.e(bArr, i6, iH);
                i3 = 0;
            } else {
                i3 = -i10;
            }
            if (ujlVar.h(i3)) {
                int iJ = cm60.J(ujlVar.e, ujlVar.d);
                int i15 = vi50.a;
                rd50Var3 = rd50Var2;
                rd50Var3.h(iJ, ujlVar.d);
                ((g620) this.f).q(this.e, rd50Var3);
            } else {
                rd50Var3 = rd50Var2;
            }
            if (i9 == 178) {
                rd50Var4 = rd50Var;
                z = true;
                if (rd50Var4.a[iH + 2] == 1) {
                    ujlVar.g(178);
                }
                i9 = 178;
            } else {
                rd50Var4 = rd50Var;
                z = true;
            }
            int i16 = i - iH;
            ((vgf) this.j).d(i16, this.b - ((long) i16), this.d);
            vgf vgfVar = (vgf) this.j;
            long j = this.e;
            vgfVar.d = i9;
            vgfVar.c = false;
            if (i9 == 182) {
                i4 = i9;
                z2 = z;
            } else if (i9 == 179) {
                z2 = z;
                i4 = 179;
            } else {
                i4 = i9;
                z2 = false;
            }
            vgfVar.a = z2;
            vgfVar.b = i4 == 182 ? z : false;
            vgfVar.e = 0;
            vgfVar.g = j;
            rd50Var5 = rd50Var4;
            rd50Var6 = rd50Var3;
            i7 = i;
            i6 = i2;
        }
        if (!this.d) {
            ugfVar.b(bArr, i6, i7);
        }
        ((vgf) this.j).c(bArr, i6, i7);
        ujlVar.e(bArr, i6, i7);
    }

    @Override // defpackage.f0a
    public void e() {
        kf60.v(this.a);
        ugf ugfVar = (ugf) this.h;
        ugfVar.a = false;
        ugfVar.c = 0;
        ugfVar.b = (byte) 0;
        vgf vgfVar = (vgf) this.j;
        if (vgfVar != null) {
            vgfVar.a = false;
            vgfVar.b = false;
            vgfVar.c = false;
            vgfVar.d = -1;
        }
        ujl ujlVar = (ujl) this.i;
        if (ujlVar != null) {
            ujlVar.c();
        }
        this.b = 0L;
        this.e = -9223372036854775807L;
    }

    @Override // defpackage.f0a
    public void f() {
        ((vgf) this.j).getClass();
        ((vgf) this.j).b(0, this.b, this.d);
        vgf vgfVar = (vgf) this.j;
        vgfVar.a = false;
        vgfVar.b = false;
        vgfVar.c = false;
        vgfVar.d = -1;
    }

    @Override // defpackage.f0a
    public void g(e7c e7cVar, a010 a010Var) {
        a010Var.a();
        a010Var.b();
        this.c = a010Var.e;
        a010Var.b();
        jbz jbzVarI = e7cVar.I(a010Var.d, 2);
        this.k = jbzVarI;
        this.j = new vgf(jbzVarI);
        ((hys) this.f).j(e7cVar, a010Var);
    }

    @Override // defpackage.zy30
    public void h(int i, long j) {
        this.e = j;
    }

    @Override // defpackage.zy30
    public void i(es30 es30Var, a010 a010Var) {
        a010Var.c();
        a010Var.d();
        this.c = a010Var.e;
        a010Var.d();
        xs30 xs30VarV = es30Var.v(a010Var.d, 2);
        this.k = xs30VarV;
        this.j = new vgf(xs30VarV);
        ((g620) this.f).A(es30Var, a010Var);
    }

    @Override // defpackage.f0a
    public void k(int i, long j) {
        this.e = j;
    }

    public wgf(hys hysVar) {
        this.f = hysVar;
        this.a = new boolean[4];
        ugf ugfVar = new ugf();
        ugfVar.e = new byte[128];
        this.h = ugfVar;
        this.e = -9223372036854775807L;
        this.i = new ujl(178, (byte) 0);
        this.g = new lop();
    }
}
