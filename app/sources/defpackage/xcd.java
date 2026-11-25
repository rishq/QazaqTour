package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xcd {
    public boolean a;
    public j76 d;
    public j76 e;
    public j76 f;
    public j76 g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int q;
    public final /* synthetic */ zcd r;
    public w86 b = null;
    public int c = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public xcd(zcd zcdVar, int i, j76 j76Var, j76 j76Var2, j76 j76Var3, j76 j76Var4, int i2) {
        this.r = zcdVar;
        this.a = i;
        this.d = j76Var;
        this.e = j76Var2;
        this.f = j76Var3;
        this.g = j76Var4;
        this.h = zcdVar.y0;
        this.i = zcdVar.w0;
        this.j = zcdVar.z0;
        this.k = zcdVar.x0;
        this.q = i2;
    }

    public final void a(w86 w86Var) {
        boolean z = this.a;
        int i = this.q;
        zcd zcdVar = this.r;
        if (z) {
            int iB0 = zcdVar.b0(w86Var, i);
            int iA0 = zcdVar.a0(w86Var, this.q);
            if (w86Var.U[1] == v86.MATCH_CONSTRAINT) {
                this.p++;
                iA0 = 0;
            }
            this.m = iA0 + (w86Var.i0 != 8 ? zcdVar.S0 : 0) + this.m;
            if (this.b == null || this.c < iB0) {
                this.b = w86Var;
                this.c = iB0;
                this.l = iB0;
            }
        } else {
            int iB1 = zcdVar.b0(w86Var, i);
            if (w86Var.U[0] == v86.MATCH_CONSTRAINT) {
                this.p++;
                iB1 = 0;
            }
            this.l = iB1 + (w86Var.i0 != 8 ? zcdVar.R0 : 0) + this.l;
            int iA1 = zcdVar.a0(w86Var, this.q);
            if (this.b == null || this.c < iA1) {
                this.b = w86Var;
                this.c = iA1;
                this.m = iA1;
            }
        }
        this.o++;
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0105 A[PHI: r5 r9
  0x0105: PHI (r5v25 int) = (r5v23 int), (r5v26 int) binds: [B:95:0x0115, B:88:0x0103] A[DONT_GENERATE, DONT_INLINE]
  0x0105: PHI (r9v24 float) = (r9v22 float), (r9v27 float) binds: [B:95:0x0115, B:88:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    public final void b(int i, boolean z, boolean z2) {
        zcd zcdVar;
        int i2;
        int i3;
        w86 w86Var;
        boolean z3;
        char c;
        int i4;
        float f;
        int i5;
        int i6 = this.o;
        int i7 = 0;
        while (true) {
            zcdVar = this.r;
            if (i7 >= i6 || (i5 = this.n + i7) >= zcdVar.d1) {
                break;
            }
            w86 w86Var2 = zcdVar.c1[i5];
            if (w86Var2 != null) {
                w86Var2.F();
            }
            i7++;
        }
        if (i6 == 0 || this.b == null) {
            return;
        }
        boolean z4 = z2 && i == 0;
        int i8 = -1;
        int i9 = -1;
        for (int i10 = 0; i10 < i6; i10++) {
            int i11 = this.n + (z ? (i6 - 1) - i10 : i10);
            if (i11 >= zcdVar.d1) {
                break;
            }
            w86 w86Var3 = zcdVar.c1[i11];
            if (w86Var3 != null && w86Var3.i0 == 0) {
                if (i8 == -1) {
                    i8 = i10;
                }
                i9 = i10;
            }
        }
        boolean z5 = this.a;
        w86 w86Var4 = this.b;
        if (!z5) {
            w86Var4.m0 = zcdVar.G0;
            j76 j76Var = w86Var4.M;
            j76 j76Var2 = w86Var4.K;
            int i12 = this.i;
            if (i > 0) {
                i12 += zcdVar.S0;
            }
            j76Var2.a(this.e, i12);
            if (z2) {
                j76Var.a(this.g, this.k);
            }
            if (i > 0) {
                this.e.d.M.a(j76Var2, 0);
            }
            if (zcdVar.U0 != 3 || w86Var4.F) {
                w86Var = w86Var4;
                break;
            }
            int i13 = 0;
            while (true) {
                if (i13 < i6) {
                    int i14 = this.n + (z ? (i6 - 1) - i13 : i13);
                    if (i14 < zcdVar.d1) {
                        w86Var = zcdVar.c1[i14];
                        if (w86Var.F) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                }
                w86Var = w86Var4;
                break;
            }
            int i15 = 0;
            w86 w86Var5 = null;
            while (i15 < i6) {
                int i16 = z ? (i6 - 1) - i15 : i15;
                int i17 = this.n + i16;
                if (i17 >= zcdVar.d1) {
                    return;
                }
                w86 w86Var6 = zcdVar.c1[i17];
                if (w86Var6 == null) {
                    i6 = i6;
                    z3 = z4;
                    i9 = i9;
                    c = 3;
                } else {
                    j76 j76Var3 = w86Var6.K;
                    j76 j76Var4 = w86Var6.M;
                    j76 j76Var5 = w86Var6.J;
                    z3 = z4;
                    if (i15 == 0) {
                        w86Var6.g(j76Var5, this.d, this.h);
                    }
                    if (i16 == 0) {
                        int i18 = zcdVar.F0;
                        float f2 = zcdVar.L0;
                        if (z) {
                            f2 = 1.0f - f2;
                        }
                        if (this.n == 0 && (i4 = zcdVar.H0) != -1) {
                            f = zcdVar.N0;
                            if (z) {
                                f = 1.0f - f;
                            }
                        } else if (!z2 || (i4 = zcdVar.J0) == -1) {
                            i4 = i18;
                            f = f2;
                        } else {
                            f = zcdVar.P0;
                            if (z) {
                                f = 1.0f - f;
                            }
                        }
                        w86Var6.l0 = i4;
                        w86Var6.f0 = f;
                    }
                    if (i15 == i6 - 1) {
                        w86Var6.g(w86Var6.L, this.f, this.j);
                    }
                    if (w86Var5 != null) {
                        j76 j76Var6 = w86Var5.L;
                        j76Var5.a(j76Var6, zcdVar.R0);
                        if (i15 == i8) {
                            int i19 = this.h;
                            if (j76Var5.h()) {
                                j76Var5.h = i19;
                            }
                        }
                        j76Var6.a(j76Var5, 0);
                        if (i15 == i9 + 1) {
                            int i20 = this.j;
                            if (j76Var6.h()) {
                                j76Var6.h = i20;
                            }
                        }
                    }
                    if (w86Var6 != w86Var4) {
                        byte b = zcdVar.U0;
                        c = 3;
                        if (b == 3 && w86Var.F && w86Var6 != w86Var && w86Var6.F) {
                            w86Var6.N.a(w86Var.N, 0);
                        } else if (b == 0) {
                            j76Var3.a(j76Var2, 0);
                        } else if (b == 1) {
                            j76Var4.a(j76Var, 0);
                        } else if (z3) {
                            j76Var3.a(this.e, this.i);
                            j76Var4.a(this.g, this.k);
                        } else {
                            j76Var3.a(j76Var2, 0);
                            j76Var4.a(j76Var, 0);
                        }
                    } else {
                        c = 3;
                    }
                    w86Var5 = w86Var6;
                }
                i15++;
                z4 = z3;
                i9 = i9;
                i6 = i6;
            }
            return;
        }
        int i21 = i6;
        boolean z6 = z4;
        int i22 = i9;
        w86Var4.l0 = zcdVar.F0;
        j76 j76Var7 = w86Var4.J;
        j76 j76Var8 = w86Var4.L;
        int i23 = this.h;
        if (i > 0) {
            i23 += zcdVar.R0;
        }
        if (z) {
            j76Var8.a(this.f, i23);
            if (z2) {
                j76Var7.a(this.d, this.j);
            }
            if (i > 0) {
                this.f.d.J.a(j76Var8, 0);
            }
        } else {
            j76Var7.a(this.d, i23);
            if (z2) {
                j76Var8.a(this.f, this.j);
            }
            if (i > 0) {
                this.d.d.L.a(j76Var7, 0);
            }
        }
        int i24 = 0;
        w86 w86Var7 = null;
        while (true) {
            int i25 = i21;
            if (i24 >= i25 || (i2 = this.n + i24) >= zcdVar.d1) {
                return;
            }
            w86 w86Var8 = zcdVar.c1[i2];
            if (w86Var8 == null) {
                i21 = i25;
            } else {
                j76 j76Var9 = w86Var8.J;
                j76 j76Var10 = w86Var8.K;
                j76 j76Var11 = w86Var8.L;
                if (i24 == 0) {
                    w86Var8.g(j76Var10, this.e, this.i);
                    int i26 = zcdVar.G0;
                    float f3 = zcdVar.M0;
                    if (this.n == 0) {
                        int i27 = zcdVar.I0;
                        i21 = i25;
                        i3 = -1;
                        if (i27 != -1) {
                            f3 = zcdVar.O0;
                        }
                        i26 = i27;
                        w86Var8.m0 = i26;
                        w86Var8.g0 = f3;
                    } else {
                        i21 = i25;
                        i3 = -1;
                    }
                    if (z2 && (i27 = zcdVar.K0) != i3) {
                        f3 = zcdVar.Q0;
                        i26 = i27;
                    }
                    w86Var8.m0 = i26;
                    w86Var8.g0 = f3;
                } else {
                    i21 = i25;
                }
                if (i24 == i21 - 1) {
                    w86Var8.g(w86Var8.M, this.g, this.k);
                }
                if (w86Var7 != null) {
                    j76 j76Var12 = w86Var7.M;
                    j76Var10.a(j76Var12, zcdVar.S0);
                    if (i24 == i8) {
                        int i28 = this.i;
                        if (j76Var10.h()) {
                            j76Var10.h = i28;
                        }
                    }
                    j76Var12.a(j76Var10, 0);
                    if (i24 == i22 + 1) {
                        int i29 = this.k;
                        if (j76Var12.h()) {
                            j76Var12.h = i29;
                        }
                    }
                }
                if (w86Var8 != w86Var4) {
                    byte b2 = zcdVar.T0;
                    if (z) {
                        if (b2 == 0) {
                            j76Var11.a(j76Var8, 0);
                        } else if (b2 == 1) {
                            j76Var9.a(j76Var7, 0);
                        } else if (b2 == 2) {
                            j76Var9.a(j76Var7, 0);
                            j76Var11.a(j76Var8, 0);
                        }
                    } else if (b2 == 0) {
                        j76Var9.a(j76Var7, 0);
                    } else if (b2 == 1) {
                        j76Var11.a(j76Var8, 0);
                    } else if (b2 == 2) {
                        if (z6) {
                            j76Var9.a(this.d, this.h);
                            j76Var11.a(this.f, this.j);
                        } else {
                            j76Var9.a(j76Var7, 0);
                            j76Var11.a(j76Var8, 0);
                        }
                    }
                }
                w86Var7 = w86Var8;
            }
            i24++;
        }
    }

    public final int c() {
        boolean z = this.a;
        int i = this.m;
        return z ? i - this.r.S0 : i;
    }

    public final int d() {
        boolean z = this.a;
        int i = this.l;
        return !z ? i - this.r.R0 : i;
    }

    public final void e(int i) {
        zcd zcdVar;
        int i2;
        int i3 = this.p;
        if (i3 == 0) {
            return;
        }
        int i4 = this.o;
        int i5 = i / i3;
        int i6 = 0;
        while (true) {
            zcdVar = this.r;
            if (i6 >= i4 || (i2 = this.n + i6) >= zcdVar.d1) {
                break;
            }
            w86 w86Var = zcdVar.c1[i2];
            if (this.a) {
                if (w86Var != null) {
                    v86[] v86VarArr = w86Var.U;
                    if (v86VarArr[1] == v86.MATCH_CONSTRAINT && w86Var.t == 0) {
                        int i7 = i5;
                        zcdVar.Z(w86Var, v86VarArr[0], w86Var.s(), v86.FIXED, i7);
                        i5 = i7;
                    }
                }
            } else if (w86Var != null) {
                v86[] v86VarArr2 = w86Var.U;
                if (v86VarArr2[0] == v86.MATCH_CONSTRAINT && w86Var.s == 0) {
                    zcdVar.Z(w86Var, v86.FIXED, i5, v86VarArr2[1], w86Var.m());
                }
            }
            i6++;
        }
        this.l = 0;
        this.m = 0;
        this.b = null;
        this.c = 0;
        int i8 = this.o;
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = this.n + i9;
            if (i10 >= zcdVar.d1) {
                return;
            }
            w86 w86Var2 = zcdVar.c1[i10];
            if (this.a) {
                int iB0 = zcdVar.b0(w86Var2, this.q);
                int iA0 = zcdVar.a0(w86Var2, this.q);
                int i11 = zcdVar.S0;
                if (w86Var2.i0 == 8) {
                    i11 = 0;
                }
                this.m = iA0 + i11 + this.m;
                if (this.b == null || this.c < iB0) {
                    this.b = w86Var2;
                    this.c = iB0;
                    this.l = iB0;
                }
            } else {
                int iS = w86Var2.s();
                int i12 = zcdVar.R0;
                if (w86Var2.i0 == 8) {
                    i12 = 0;
                }
                this.l = iS + i12 + this.l;
                int iA1 = zcdVar.a0(w86Var2, this.q);
                if (this.b == null || this.c < iA1) {
                    this.b = w86Var2;
                    this.c = iA1;
                    this.m = iA1;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(int i, j76 j76Var, j76 j76Var2, j76 j76Var3, j76 j76Var4, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.d = j76Var;
        this.e = j76Var2;
        this.f = j76Var3;
        this.g = j76Var4;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = i5;
        this.q = i6;
    }
}
