package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zcd extends po20 {
    public w86[] c1;
    public int F0 = -1;
    public int G0 = -1;
    public int H0 = -1;
    public int I0 = -1;
    public int J0 = -1;
    public int K0 = -1;
    public float L0 = 0.5f;
    public float M0 = 0.5f;
    public float N0 = 0.5f;
    public float O0 = 0.5f;
    public float P0 = 0.5f;
    public float Q0 = 0.5f;
    public int R0 = 0;
    public int S0 = 0;
    public byte T0 = 2;
    public byte U0 = 2;
    public int V0 = 0;
    public int W0 = -1;
    public boolean X0 = false;
    public final ArrayList Y0 = new ArrayList();
    public w86[] Z0 = null;
    public w86[] a1 = null;
    public int[] b1 = null;
    public int d1 = 0;

    /* JADX WARN: Code duplicated, block: B:73:0x0102  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.po20
    public final void Y(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int[] iArr;
        int i8;
        int i9;
        xcd xcdVar;
        char c;
        int i10;
        int i11;
        int i12;
        int iCeil;
        Object obj;
        w86 w86Var;
        int i13;
        int i14;
        int i15;
        int i16;
        if (this.v0 > 0) {
            w86 w86Var2 = this.V;
            e83 e83Var = w86Var2 != null ? ((x86) w86Var2).y0 : null;
            if (e83Var == null) {
                this.B0 = 0;
                this.C0 = 0;
                this.A0 = false;
                return;
            }
            for (int i17 = 0; i17 < this.v0; i17++) {
                w86 w86Var3 = this.u0[i17];
                if (w86Var3 != null && !(w86Var3 instanceof ldf)) {
                    v86 v86VarL = w86Var3.l(0);
                    v86 v86VarL2 = w86Var3.l(1);
                    v86 v86Var = v86.MATCH_CONSTRAINT;
                    if (v86VarL != v86Var || w86Var3.s == 1 || v86VarL2 != v86Var || w86Var3.t == 1) {
                        if (v86VarL == v86Var) {
                            v86VarL = v86.WRAP_CONTENT;
                        }
                        if (v86VarL2 == v86Var) {
                            v86VarL2 = v86.WRAP_CONTENT;
                        }
                        d83 d83Var = this.D0;
                        d83Var.a = v86VarL;
                        d83Var.b = v86VarL2;
                        d83Var.c = w86Var3.s();
                        d83Var.d = w86Var3.m();
                        e83Var.b(w86Var3, d83Var);
                        w86Var3.T(d83Var.e);
                        w86Var3.O(d83Var.f);
                        w86Var3.K(d83Var.g);
                    }
                }
            }
        }
        int i18 = this.y0;
        int i19 = this.z0;
        int i20 = this.w0;
        int i21 = this.x0;
        int[] iArr2 = new int[2];
        int i22 = (i2 - i18) - i19;
        boolean z = this.X0;
        if (z) {
            i22 = (i4 - i20) - i21;
        }
        int i23 = i22;
        int i24 = this.F0;
        if (z) {
            if (i24 == -1) {
                this.F0 = 0;
            }
            if (this.G0 == -1) {
                this.G0 = 0;
            }
        } else {
            if (i24 == -1) {
                this.F0 = 0;
            }
            if (this.G0 == -1) {
                this.G0 = 0;
            }
        }
        w86[] w86VarArr = this.u0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        while (true) {
            i5 = this.v0;
            if (i25 >= i5) {
                break;
            }
            if (this.u0[i25].i0 == 8) {
                i26++;
            }
            i25++;
        }
        if (i26 > 0) {
            w86VarArr = new w86[i5 - i26];
            int i28 = 0;
            for (int i29 = 0; i29 < this.v0; i29++) {
                w86 w86Var4 = this.u0[i29];
                if (w86Var4.i0 != 8) {
                    w86VarArr[i28] = w86Var4;
                    i28++;
                }
            }
            i5 = i28;
        }
        w86[] w86VarArr2 = w86VarArr;
        this.c1 = w86VarArr2;
        this.d1 = i5;
        int i30 = this.V0;
        ArrayList arrayList = this.Y0;
        if (i30 != 0) {
            j76 j76Var = this.K;
            j76 j76Var2 = this.J;
            i8 = i18;
            j76 j76Var3 = this.L;
            j76 j76Var4 = this.M;
            if (i30 == 1) {
                i7 = i21;
                iArr = iArr2;
                i9 = i19;
                i6 = i20;
                boolean z2 = this.X0;
                if (i5 != 0) {
                    arrayList.clear();
                    xcd xcdVar2 = new xcd(this, z2 ? 1 : 0, this.J, this.K, this.L, this.M, i23);
                    arrayList.add(xcdVar2);
                    if (z2) {
                        i10 = 0;
                        int i31 = 0;
                        int i32 = 0;
                        while (i32 < i5) {
                            w86 w86Var5 = w86VarArr2[i32];
                            int iA0 = a0(w86Var5, i23);
                            if (w86Var5.U[1] == v86.MATCH_CONSTRAINT) {
                                i10++;
                            }
                            int i33 = i10;
                            boolean z3 = (i31 == i23 || (this.S0 + i31) + iA0 > i23) && xcdVar2.b != null;
                            if (!z3 && i32 > 0 && (i11 = this.W0) > 0 && i32 % i11 == 0) {
                                z3 = true;
                            }
                            if (z3) {
                                xcdVar2 = new xcd(this, z2 ? 1 : 0, this.J, this.K, this.L, this.M, i23);
                                xcdVar2.n = i32;
                                arrayList.add(xcdVar2);
                            } else {
                                if (i32 > 0) {
                                    i31 = this.S0 + iA0 + i31;
                                }
                                xcdVar2.a(w86Var5);
                                i32++;
                                i10 = i33;
                            }
                            i31 = iA0;
                            xcdVar2.a(w86Var5);
                            i32++;
                            i10 = i33;
                        }
                    } else {
                        i10 = 0;
                        int i34 = 0;
                        int i35 = 0;
                        while (i35 < i5) {
                            w86 w86Var6 = w86VarArr2[i35];
                            int iB0 = b0(w86Var6, i23);
                            if (w86Var6.U[0] == v86.MATCH_CONSTRAINT) {
                                i10++;
                            }
                            int i36 = i10;
                            boolean z4 = (i34 == i23 || (this.R0 + i34) + iB0 > i23) && xcdVar2.b != null;
                            if (!z4 && i35 > 0 && (i12 = this.W0) > 0 && i35 % i12 == 0) {
                                z4 = true;
                            }
                            if (z4) {
                                xcdVar2 = new xcd(this, z2 ? 1 : 0, this.J, this.K, this.L, this.M, i23);
                                xcdVar2.n = i35;
                                arrayList.add(xcdVar2);
                            } else {
                                if (i35 > 0) {
                                    i34 = this.R0 + iB0 + i34;
                                }
                                xcdVar2.a(w86Var6);
                                i35++;
                                i10 = i36;
                            }
                            i34 = iB0;
                            xcdVar2.a(w86Var6);
                            i35++;
                            i10 = i36;
                        }
                    }
                    int size = arrayList.size();
                    int i37 = this.y0;
                    int i38 = this.w0;
                    int i39 = this.z0;
                    int i40 = this.x0;
                    v86[] v86VarArr = this.U;
                    v86 v86Var2 = v86VarArr[0];
                    v86 v86Var3 = v86.WRAP_CONTENT;
                    boolean z5 = v86Var2 == v86Var3 || v86VarArr[1] == v86Var3;
                    if (i10 > 0 && z5) {
                        for (int i41 = 0; i41 < size; i41++) {
                            xcd xcdVar3 = (xcd) arrayList.get(i41);
                            if (z2) {
                                xcdVar3.e(i23 - xcdVar3.c());
                            } else {
                                xcdVar3.e(i23 - xcdVar3.d());
                            }
                        }
                    }
                    int i42 = i37;
                    int i43 = i38;
                    int i44 = i39;
                    int i45 = i40;
                    j76 j76Var5 = j76Var2;
                    j76 j76Var6 = j76Var;
                    int iMax = 0;
                    int i46 = 0;
                    j76 j76Var7 = j76Var3;
                    j76 j76Var8 = j76Var4;
                    for (int i47 = 0; i47 < size; i47++) {
                        xcd xcdVar4 = (xcd) arrayList.get(i47);
                        if (z2) {
                            if (i47 < size - 1) {
                                j76Var7 = ((xcd) arrayList.get(i47 + 1)).b.J;
                                i44 = 0;
                            } else {
                                i44 = this.z0;
                                j76Var7 = j76Var3;
                            }
                            j76 j76Var9 = xcdVar4.b.L;
                            xcdVar4.f(z2 ? 1 : 0, j76Var5, j76Var6, j76Var7, j76Var8, i42, i43, i44, i45, i23);
                            int iD = xcdVar4.d() + iMax;
                            int iMax2 = Math.max(i46, xcdVar4.c());
                            if (i47 > 0) {
                                iD += this.R0;
                            }
                            i46 = iMax2;
                            iMax = iD;
                            j76Var5 = j76Var9;
                            i42 = 0;
                        } else {
                            if (i47 < size - 1) {
                                j76Var8 = ((xcd) arrayList.get(i47 + 1)).b.K;
                                i45 = 0;
                            } else {
                                i45 = this.x0;
                                j76Var8 = j76Var4;
                            }
                            j76 j76Var10 = xcdVar4.b.M;
                            xcdVar4.f(z2 ? 1 : 0, j76Var5, j76Var6, j76Var7, j76Var8, i42, i43, i44, i45, i23);
                            iMax = Math.max(iMax, xcdVar4.d());
                            int iC = xcdVar4.c() + i46;
                            if (i47 > 0) {
                                iC += this.S0;
                            }
                            i46 = iC;
                            j76Var6 = j76Var10;
                            i43 = 0;
                        }
                    }
                    iArr[0] = iMax;
                    iArr[1] = i46;
                }
            } else if (i30 == 2) {
                i7 = i21;
                iArr = iArr2;
                i9 = i19;
                i6 = i20;
                boolean z6 = this.X0;
                int iCeil2 = this.W0;
                if (z6) {
                    if (iCeil2 <= 0) {
                        int i48 = 0;
                        int i49 = 0;
                        for (int i50 = 0; i50 < i5; i50++) {
                            if (i50 > 0) {
                                i48 += this.S0;
                            }
                            w86 w86Var7 = w86VarArr2[i50];
                            if (w86Var7 != null) {
                                int iA1 = a0(w86Var7, i23) + i48;
                                if (iA1 > i23) {
                                    break;
                                }
                                i49++;
                                i48 = iA1;
                            }
                        }
                        iCeil2 = i49;
                    }
                    iCeil = 0;
                } else {
                    if (iCeil2 <= 0) {
                        int i51 = 0;
                        iCeil = 0;
                        for (int i52 = 0; i52 < i5; i52++) {
                            if (i52 > 0) {
                                i51 += this.R0;
                            }
                            w86 w86Var8 = w86VarArr2[i52];
                            if (w86Var8 != null) {
                                int iB1 = b0(w86Var8, i23) + i51;
                                if (iB1 > i23) {
                                    break;
                                }
                                iCeil++;
                                i51 = iB1;
                            }
                        }
                    } else {
                        iCeil = iCeil2;
                    }
                    iCeil2 = 0;
                }
                if (this.b1 == null) {
                    this.b1 = new int[2];
                }
                boolean z7 = (iCeil2 == 0 && z6) || (iCeil == 0 && !z6);
                while (!z7) {
                    if (z6) {
                        iCeil = (int) Math.ceil(i5 / iCeil2);
                    } else {
                        iCeil2 = (int) Math.ceil(i5 / iCeil);
                    }
                    w86[] w86VarArr3 = this.a1;
                    if (w86VarArr3 == null || w86VarArr3.length < iCeil) {
                        obj = null;
                        this.a1 = new w86[iCeil];
                    } else {
                        obj = null;
                        Arrays.fill(w86VarArr3, (Object) null);
                    }
                    w86[] w86VarArr4 = this.Z0;
                    if (w86VarArr4 == null || w86VarArr4.length < iCeil2) {
                        this.Z0 = new w86[iCeil2];
                    } else {
                        Arrays.fill(w86VarArr4, obj);
                    }
                    for (int i53 = 0; i53 < iCeil; i53++) {
                        for (int i54 = 0; i54 < iCeil2; i54++) {
                            int i55 = (i54 * iCeil) + i53;
                            if (z6) {
                                i55 = (i53 * iCeil2) + i54;
                            }
                            if (i55 < w86VarArr2.length && (w86Var = w86VarArr2[i55]) != null) {
                                int iB2 = b0(w86Var, i23);
                                w86 w86Var9 = this.a1[i53];
                                if (w86Var9 == null || w86Var9.s() < iB2) {
                                    this.a1[i53] = w86Var;
                                }
                                int iA2 = a0(w86Var, i23);
                                w86 w86Var10 = this.Z0[i54];
                                if (w86Var10 == null || w86Var10.m() < iA2) {
                                    this.Z0[i54] = w86Var;
                                }
                            }
                        }
                    }
                    int iB3 = 0;
                    for (int i56 = 0; i56 < iCeil; i56++) {
                        w86 w86Var11 = this.a1[i56];
                        if (w86Var11 != null) {
                            if (i56 > 0) {
                                iB3 += this.R0;
                            }
                            iB3 = b0(w86Var11, i23) + iB3;
                        }
                    }
                    int iA3 = 0;
                    for (int i57 = 0; i57 < iCeil2; i57++) {
                        w86 w86Var12 = this.Z0[i57];
                        if (w86Var12 != null) {
                            if (i57 > 0) {
                                iA3 += this.S0;
                            }
                            iA3 = a0(w86Var12, i23) + iA3;
                        }
                    }
                    iArr[0] = iB3;
                    iArr[1] = iA3;
                    if (z6) {
                        if (iA3 <= i23 || iCeil2 <= 1) {
                            z7 = true;
                        } else {
                            iCeil2--;
                        }
                    } else if (iB3 <= i23 || iCeil <= 1) {
                        z7 = true;
                    } else {
                        iCeil--;
                    }
                }
                int[] iArr3 = this.b1;
                iArr3[0] = iCeil;
                iArr3[1] = iCeil2;
                c = 1;
            } else if (i30 != 3) {
                i7 = i21;
                iArr = iArr2;
                i9 = i19;
                i6 = i20;
            } else {
                boolean z8 = this.X0;
                if (i5 == 0) {
                    i7 = i21;
                    iArr = iArr2;
                    i9 = i19;
                    i6 = i20;
                } else {
                    arrayList.clear();
                    iArr = iArr2;
                    i6 = i20;
                    i7 = i21;
                    xcd xcdVar5 = new xcd(this, z8 ? 1 : 0, this.J, this.K, this.L, this.M, i23);
                    arrayList.add(xcdVar5);
                    if (z8) {
                        i9 = i19;
                        int i58 = 0;
                        int i59 = 0;
                        int i60 = 0;
                        int i61 = 0;
                        while (i61 < i5) {
                            i58++;
                            w86 w86Var13 = w86VarArr2[i61];
                            int iA4 = a0(w86Var13, i23);
                            boolean z9 = z8;
                            if (w86Var13.U[1] == v86.MATCH_CONSTRAINT) {
                                i59++;
                            }
                            int i62 = i59;
                            boolean z10 = (i60 == i23 || (this.S0 + i60) + iA4 > i23) && xcdVar5.b != null;
                            if (!z10 && i61 > 0 && (i14 = this.W0) > 0 && i58 > i14) {
                                z10 = true;
                            }
                            if (z10) {
                                j76 j76Var11 = this.L;
                                j76 j76Var12 = this.M;
                                j76 j76Var13 = this.J;
                                j76 j76Var14 = this.K;
                                z8 = z9 ? 1 : 0;
                                xcdVar5 = new xcd(this, z8 ? 1 : 0, j76Var13, j76Var14, j76Var11, j76Var12, i23);
                                xcdVar5.n = i61;
                                arrayList.add(xcdVar5);
                                i60 = iA4;
                                i58 = 1;
                            } else {
                                z8 = z9 ? 1 : 0;
                                i60 = i61 > 0 ? this.S0 + iA4 + i60 : iA4;
                            }
                            xcdVar5.a(w86Var13);
                            i61++;
                            i59 = i62;
                        }
                        i13 = i59;
                    } else {
                        int i63 = 0;
                        int i64 = 0;
                        i13 = 0;
                        int i65 = 0;
                        while (i63 < i5) {
                            i64++;
                            int i66 = i19;
                            w86 w86Var14 = w86VarArr2[i63];
                            int iB4 = b0(w86Var14, i23);
                            boolean z11 = z8;
                            int i67 = i63;
                            if (w86Var14.U[0] == v86.MATCH_CONSTRAINT) {
                                i13++;
                            }
                            int i68 = i13;
                            boolean z12 = (i65 == i23 || (this.R0 + i65) + iB4 > i23) && xcdVar5.b != null;
                            if (!z12 && i67 > 0 && (i16 = this.W0) > 0 && i64 > i16) {
                                z12 = true;
                            }
                            if (z12) {
                                j76 j76Var15 = this.L;
                                j76 j76Var16 = this.M;
                                j76 j76Var17 = this.J;
                                j76 j76Var18 = this.K;
                                z8 = z11 ? 1 : 0;
                                i15 = i67;
                                xcdVar5 = new xcd(this, z8 ? 1 : 0, j76Var17, j76Var18, j76Var15, j76Var16, i23);
                                xcdVar5.n = i15;
                                arrayList.add(xcdVar5);
                                i65 = iB4;
                                i64 = 1;
                            } else {
                                z8 = z11 ? 1 : 0;
                                i15 = i67;
                                i65 = i15 > 0 ? this.R0 + iB4 + i65 : iB4;
                            }
                            xcdVar5.a(w86Var14);
                            i63 = i15 + 1;
                            i13 = i68;
                            i19 = i66;
                        }
                        i9 = i19;
                    }
                    int size2 = arrayList.size();
                    int i69 = this.y0;
                    int i70 = this.w0;
                    int i71 = this.z0;
                    int i72 = this.x0;
                    v86[] v86VarArr2 = this.U;
                    v86 v86Var4 = v86VarArr2[0];
                    v86 v86Var5 = v86.WRAP_CONTENT;
                    boolean z13 = v86Var4 == v86Var5 || v86VarArr2[1] == v86Var5;
                    if (i13 > 0 && z13) {
                        for (int i73 = 0; i73 < size2; i73++) {
                            xcd xcdVar6 = (xcd) arrayList.get(i73);
                            if (z8) {
                                xcdVar6.e(i23 - xcdVar6.c());
                            } else {
                                xcdVar6.e(i23 - xcdVar6.d());
                            }
                        }
                    }
                    int i74 = i69;
                    int i75 = i70;
                    int i76 = i71;
                    int i77 = i72;
                    j76 j76Var19 = j76Var2;
                    j76 j76Var20 = j76Var;
                    int iMax3 = 0;
                    int i78 = 0;
                    j76 j76Var21 = j76Var3;
                    j76 j76Var22 = j76Var4;
                    for (int i79 = 0; i79 < size2; i79++) {
                        xcd xcdVar7 = (xcd) arrayList.get(i79);
                        if (z8) {
                            if (i79 < size2 - 1) {
                                j76Var21 = ((xcd) arrayList.get(i79 + 1)).b.J;
                                i76 = 0;
                            } else {
                                i76 = this.z0;
                                j76Var21 = j76Var3;
                            }
                            j76 j76Var23 = xcdVar7.b.L;
                            xcdVar7.f(z8 ? 1 : 0, j76Var19, j76Var20, j76Var21, j76Var22, i74, i75, i76, i77, i23);
                            int iD2 = xcdVar7.d() + iMax3;
                            int iMax4 = Math.max(i78, xcdVar7.c());
                            if (i79 > 0) {
                                iD2 += this.R0;
                            }
                            i78 = iMax4;
                            iMax3 = iD2;
                            j76Var19 = j76Var23;
                            i74 = 0;
                        } else {
                            if (i79 < size2 - 1) {
                                j76Var22 = ((xcd) arrayList.get(i79 + 1)).b.K;
                                i77 = 0;
                            } else {
                                i77 = this.x0;
                                j76Var22 = j76Var4;
                            }
                            j76 j76Var24 = xcdVar7.b.M;
                            xcdVar7.f(z8 ? 1 : 0, j76Var19, j76Var20, j76Var21, j76Var22, i74, i75, i76, i77, i23);
                            iMax3 = Math.max(iMax3, xcdVar7.d());
                            int iC2 = xcdVar7.c() + i78;
                            if (i79 > 0) {
                                iC2 += this.S0;
                            }
                            i78 = iC2;
                            j76Var20 = j76Var24;
                            i75 = 0;
                        }
                    }
                    iArr[0] = iMax3;
                    iArr[1] = i78;
                }
            }
            c = 1;
        } else {
            i6 = i20;
            i7 = i21;
            iArr = iArr2;
            i8 = i18;
            i9 = i19;
            boolean z14 = this.X0;
            if (i5 == 0) {
                c = 1;
            } else {
                if (arrayList.size() == 0) {
                    xcdVar = new xcd(this, z14 ? 1 : 0, this.J, this.K, this.L, this.M, i23);
                    arrayList.add(xcdVar);
                } else {
                    xcd xcdVar8 = (xcd) arrayList.get(0);
                    xcdVar8.c = 0;
                    xcdVar8.b = null;
                    xcdVar8.l = 0;
                    xcdVar8.m = 0;
                    xcdVar8.n = 0;
                    xcdVar8.o = 0;
                    xcdVar8.p = 0;
                    xcdVar8.f(z14 ? 1 : 0, this.J, this.K, this.L, this.M, this.y0, this.w0, this.z0, this.x0, i23);
                    xcdVar = xcdVar8;
                }
                for (int i80 = 0; i80 < i5; i80++) {
                    xcdVar.a(w86VarArr2[i80]);
                }
                i27 = 0;
                iArr[0] = xcdVar.d();
                c = 1;
                iArr[1] = xcdVar.c();
            }
        }
        int iMin = iArr[i27] + i8 + i9;
        int iMin2 = iArr[c] + i6 + i7;
        if (i == 1073741824) {
            iMin = i2;
        } else if (i == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i2);
        } else if (i != 0) {
            iMin = i27;
        }
        if (i3 == 1073741824) {
            iMin2 = i4;
        } else if (i3 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i4);
        } else if (i3 != 0) {
            iMin2 = i27;
        }
        this.B0 = iMin;
        this.C0 = iMin2;
        T(iMin);
        O(iMin2);
        this.A0 = this.v0 > 0 ? c : i27;
    }

    public final int a0(w86 w86Var, int i) {
        w86 w86Var2;
        if (w86Var == null) {
            return 0;
        }
        if (w86Var.U[1] == v86.MATCH_CONSTRAINT) {
            int i2 = w86Var.t;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (w86Var.A * i);
                if (i3 != w86Var.m()) {
                    w86Var.g = true;
                    Z(w86Var, w86Var.U[0], w86Var.s(), v86.FIXED, i3);
                }
                return i3;
            }
            w86Var2 = w86Var;
            if (i2 == 1) {
                return w86Var2.m();
            }
            if (i2 == 3) {
                return (int) ((w86Var2.s() * w86Var2.Y) + 0.5f);
            }
        } else {
            w86Var2 = w86Var;
        }
        return w86Var2.m();
    }

    public final int b0(w86 w86Var, int i) {
        w86 w86Var2;
        if (w86Var == null) {
            return 0;
        }
        if (w86Var.U[0] == v86.MATCH_CONSTRAINT) {
            int i2 = w86Var.s;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (w86Var.x * i);
                if (i3 != w86Var.s()) {
                    w86Var.g = true;
                    Z(w86Var, v86.FIXED, i3, w86Var.U[1], w86Var.m());
                }
                return i3;
            }
            w86Var2 = w86Var;
            if (i2 == 1) {
                return w86Var2.s();
            }
            if (i2 == 3) {
                return (int) ((w86Var2.m() * w86Var2.Y) + 0.5f);
            }
        } else {
            w86Var2 = w86Var;
        }
        return w86Var2.s();
    }

    @Override // defpackage.w86
    public final void c(xci xciVar, boolean z) {
        w86 w86Var;
        float f;
        int i;
        super.c(xciVar, z);
        w86 w86Var2 = this.V;
        boolean z2 = w86Var2 != null && ((x86) w86Var2).z0;
        int i2 = this.V0;
        ArrayList arrayList = this.Y0;
        if (i2 != 0) {
            if (i2 == 1) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    ((xcd) arrayList.get(i3)).b(i3, z2, i3 == size + (-1));
                    i3++;
                }
            } else if (i2 != 2) {
                if (i2 == 3) {
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        ((xcd) arrayList.get(i4)).b(i4, z2, i4 == size2 + (-1));
                        i4++;
                    }
                }
            } else if (this.b1 != null && this.a1 != null && this.Z0 != null) {
                for (int i5 = 0; i5 < this.d1; i5++) {
                    this.c1[i5].F();
                }
                int[] iArr = this.b1;
                int i6 = iArr[0];
                int i7 = iArr[1];
                float f2 = this.L0;
                w86 w86Var3 = null;
                int i8 = 0;
                while (i8 < i6) {
                    if (z2) {
                        i = (i6 - i8) - 1;
                        f = 1.0f - this.L0;
                    } else {
                        f = f2;
                        i = i8;
                    }
                    w86 w86Var4 = this.a1[i];
                    if (w86Var4 != null) {
                        j76 j76Var = w86Var4.J;
                        if (w86Var4.i0 != 8) {
                            if (i8 == 0) {
                                w86Var4.g(j76Var, this.J, this.y0);
                                w86Var4.l0 = this.F0;
                                w86Var4.f0 = f;
                            }
                            if (i8 == i6 - 1) {
                                w86Var4.g(w86Var4.L, this.L, this.z0);
                            }
                            if (i8 > 0 && w86Var3 != null) {
                                j76 j76Var2 = w86Var3.L;
                                w86Var4.g(j76Var, j76Var2, this.R0);
                                w86Var3.g(j76Var2, j76Var, 0);
                            }
                            w86Var3 = w86Var4;
                        }
                    }
                    i8++;
                    f2 = f;
                }
                for (int i9 = 0; i9 < i7; i9++) {
                    w86 w86Var5 = this.Z0[i9];
                    if (w86Var5 != null) {
                        j76 j76Var3 = w86Var5.K;
                        if (w86Var5.i0 != 8) {
                            if (i9 == 0) {
                                w86Var5.g(j76Var3, this.K, this.w0);
                                w86Var5.m0 = this.G0;
                                w86Var5.g0 = this.M0;
                            }
                            if (i9 == i7 - 1) {
                                w86Var5.g(w86Var5.M, this.M, this.x0);
                            }
                            if (i9 > 0 && w86Var3 != null) {
                                j76 j76Var4 = w86Var3.M;
                                w86Var5.g(j76Var3, j76Var4, this.S0);
                                w86Var3.g(j76Var4, j76Var3, 0);
                            }
                            w86Var3 = w86Var5;
                        }
                    }
                }
                for (int i10 = 0; i10 < i6; i10++) {
                    for (int i11 = 0; i11 < i7; i11++) {
                        int i12 = (i11 * i6) + i10;
                        if (this.X0) {
                            i12 = (i10 * i7) + i11;
                        }
                        w86[] w86VarArr = this.c1;
                        if (i12 < w86VarArr.length && (w86Var = w86VarArr[i12]) != null && w86Var.i0 != 8) {
                            w86 w86Var6 = this.a1[i10];
                            w86 w86Var7 = this.Z0[i11];
                            if (w86Var != w86Var6) {
                                w86Var.g(w86Var.J, w86Var6.J, 0);
                                w86Var.g(w86Var.L, w86Var6.L, 0);
                            }
                            if (w86Var != w86Var7) {
                                w86Var.g(w86Var.K, w86Var7.K, 0);
                                w86Var.g(w86Var.M, w86Var7.M, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((xcd) arrayList.get(0)).b(0, z2, true);
        }
        this.A0 = false;
    }

    @Override // defpackage.knf, defpackage.w86
    public final void h(w86 w86Var, HashMap map) {
        super.h(w86Var, map);
        zcd zcdVar = (zcd) w86Var;
        this.F0 = zcdVar.F0;
        this.G0 = zcdVar.G0;
        this.H0 = zcdVar.H0;
        this.I0 = zcdVar.I0;
        this.J0 = zcdVar.J0;
        this.K0 = zcdVar.K0;
        this.L0 = zcdVar.L0;
        this.M0 = zcdVar.M0;
        this.N0 = zcdVar.N0;
        this.O0 = zcdVar.O0;
        this.P0 = zcdVar.P0;
        this.Q0 = zcdVar.Q0;
        this.R0 = zcdVar.R0;
        this.S0 = zcdVar.S0;
        this.T0 = zcdVar.T0;
        this.U0 = zcdVar.U0;
        this.V0 = zcdVar.V0;
        this.W0 = zcdVar.W0;
        this.X0 = zcdVar.X0;
    }
}
