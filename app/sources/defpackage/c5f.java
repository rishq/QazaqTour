package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c5f extends po20 {
    public x86 F0;
    public w86[] G0;
    public boolean H0;
    public int I0;
    public int J0;
    public int K0;
    public int L0;
    public float M0;
    public float N0;
    public String O0;
    public String P0;
    public String Q0;
    public String R0;
    public int S0;
    public int T0;
    public boolean[][] U0;
    public HashSet V0;
    public int[][] W0;
    public int X0;
    public int[][] Y0;
    public int Z0;

    public static void a0(w86 w86Var) {
        w86Var.n0[1] = -1.0f;
        w86Var.K.j();
        w86Var.M.j();
        w86Var.N.j();
    }

    public static float[] j0(int i, String str) {
        if (str == null || str.trim().isEmpty()) {
            return null;
        }
        String[] strArrSplit = str.split(",");
        float[] fArr = new float[i];
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 < strArrSplit.length) {
                try {
                    fArr[i2] = Float.parseFloat(strArrSplit[i2]);
                } catch (Exception e) {
                    System.err.println("Error parsing `" + strArrSplit[i2] + "`: " + e.getMessage());
                    fArr[i2] = 1.0f;
                }
            } else {
                fArr[i2] = 1.0f;
            }
        }
        return fArr;
    }

    @Override // defpackage.po20
    public final void Y(int i, int i2, int i3, int i4) {
        int[][] iArrI0;
        this.F0 = (x86) this.V;
        if (this.I0 >= 1 && this.K0 >= 1) {
            this.T0 = 0;
            String str = this.R0;
            if (str != null && !str.trim().isEmpty() && (iArrI0 = i0(this.R0, false)) != null) {
                e0(iArrI0);
            }
            String str2 = this.Q0;
            if (str2 != null && !str2.trim().isEmpty()) {
                this.Y0 = i0(this.Q0, true);
            }
            int iMax = Math.max(this.I0, this.K0);
            w86[] w86VarArr = this.G0;
            if (w86VarArr == null) {
                this.G0 = new w86[iMax];
                int i5 = 0;
                while (true) {
                    w86[] w86VarArr2 = this.G0;
                    if (i5 >= w86VarArr2.length) {
                        break;
                    }
                    w86 w86Var = new w86();
                    v86[] v86VarArr = w86Var.U;
                    v86 v86Var = v86.MATCH_CONSTRAINT;
                    v86VarArr[0] = v86Var;
                    v86VarArr[1] = v86Var;
                    w86Var.k = String.valueOf(w86Var.hashCode());
                    w86VarArr2[i5] = w86Var;
                    i5++;
                }
            } else if (iMax != w86VarArr.length) {
                w86[] w86VarArr3 = new w86[iMax];
                for (int i6 = 0; i6 < iMax; i6++) {
                    w86[] w86VarArr4 = this.G0;
                    if (i6 < w86VarArr4.length) {
                        w86VarArr3[i6] = w86VarArr4[i6];
                    } else {
                        w86 w86Var2 = new w86();
                        v86[] v86VarArr2 = w86Var2.U;
                        v86 v86Var2 = v86.MATCH_CONSTRAINT;
                        v86VarArr2[0] = v86Var2;
                        v86VarArr2[1] = v86Var2;
                        w86Var2.k = String.valueOf(w86Var2.hashCode());
                        w86VarArr3[i6] = w86Var2;
                    }
                }
                while (true) {
                    w86[] w86VarArr5 = this.G0;
                    if (iMax >= w86VarArr5.length) {
                        break;
                    }
                    w86 w86Var3 = w86VarArr5[iMax];
                    this.F0.u0.remove(w86Var3);
                    w86Var3.E();
                    iMax++;
                }
                this.G0 = w86VarArr3;
            }
            int[][] iArr = this.Y0;
            if (iArr != null) {
                f0(iArr);
            }
        }
        x86 x86Var = this.F0;
        w86[] w86VarArr6 = this.G0;
        x86Var.getClass();
        for (w86 w86Var4 : w86VarArr6) {
            x86Var.W(w86Var4);
        }
    }

    public final void b0(w86 w86Var, int i, int i2, int i3, int i4) {
        w86Var.J.a(this.G0[i2].J, 0);
        w86Var.K.a(this.G0[i].K, 0);
        w86Var.L.a(this.G0[(i2 + i4) - 1].L, 0);
        w86Var.M.a(this.G0[(i + i3) - 1].M, 0);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x013d  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b4  */
    @Override // defpackage.w86
    public final void c(xci xciVar, boolean z) {
        int i;
        int i2;
        c5f c5fVar;
        int[][] iArr;
        int i3;
        super.c(xciVar, z);
        int iMax = Math.max(this.I0, this.K0);
        w86 w86Var = this.G0[0];
        float[] fArrJ0 = j0(this.I0, this.O0);
        int i4 = this.I0;
        j76 j76Var = this.M;
        j76 j76Var2 = this.K;
        if (i4 == 1) {
            a0(w86Var);
            w86Var.K.a(j76Var2, 0);
            w86Var.M.a(j76Var, 0);
        } else {
            int i5 = 0;
            while (true) {
                i = this.I0;
                if (i5 >= i) {
                    break;
                }
                w86 w86Var2 = this.G0[i5];
                a0(w86Var2);
                j76 j76Var3 = w86Var2.K;
                if (fArrJ0 != null) {
                    w86Var2.n0[1] = fArrJ0[i5];
                }
                if (i5 > 0) {
                    j76Var3.a(this.G0[i5 - 1].M, 0);
                } else {
                    j76Var3.a(j76Var2, 0);
                }
                int i6 = this.I0 - 1;
                j76 j76Var4 = w86Var2.M;
                if (i5 < i6) {
                    j76Var4.a(this.G0[i5 + 1].K, 0);
                } else {
                    j76Var4.a(j76Var, 0);
                }
                if (i5 > 0) {
                    j76Var3.g = (int) this.N0;
                }
                i5++;
            }
            while (i < iMax) {
                w86 w86Var3 = this.G0[i];
                a0(w86Var3);
                w86Var3.K.a(j76Var2, 0);
                w86Var3.M.a(j76Var, 0);
                i++;
            }
        }
        int iMax2 = Math.max(this.I0, this.K0);
        w86 w86Var4 = this.G0[0];
        float[] fArrJ1 = j0(this.K0, this.P0);
        int i7 = this.K0;
        j76 j76Var5 = this.L;
        j76 j76Var6 = this.J;
        if (i7 == 1) {
            float[] fArr = w86Var4.n0;
            j76 j76Var7 = w86Var4.L;
            j76 j76Var8 = w86Var4.J;
            fArr[0] = -1.0f;
            j76Var8.j();
            j76Var7.j();
            j76Var8.a(j76Var6, 0);
            j76Var7.a(j76Var5, 0);
        } else {
            int i8 = 0;
            while (true) {
                i2 = this.K0;
                if (i8 >= i2) {
                    break;
                }
                w86 w86Var5 = this.G0[i8];
                float[] fArr2 = w86Var5.n0;
                j76 j76Var9 = w86Var5.L;
                j76 j76Var10 = w86Var5.J;
                fArr2[0] = -1.0f;
                j76Var10.j();
                j76Var9.j();
                if (fArrJ1 != null) {
                    w86Var5.n0[0] = fArrJ1[i8];
                }
                if (i8 > 0) {
                    j76Var10.a(this.G0[i8 - 1].L, 0);
                } else {
                    j76Var10.a(j76Var6, 0);
                }
                if (i8 < this.K0 - 1) {
                    j76Var9.a(this.G0[i8 + 1].J, 0);
                } else {
                    j76Var9.a(j76Var5, 0);
                }
                if (i8 > 0) {
                    j76Var10.g = (int) this.M0;
                }
                i8++;
            }
            while (i2 < iMax2) {
                w86 w86Var6 = this.G0[i2];
                float[] fArr3 = w86Var6.n0;
                j76 j76Var11 = w86Var6.L;
                j76 j76Var12 = w86Var6.J;
                fArr3[0] = -1.0f;
                j76Var12.j();
                j76Var11.j();
                j76Var12.a(j76Var6, 0);
                j76Var11.a(j76Var5, 0);
                i2++;
            }
        }
        int i9 = 0;
        while (i9 < this.v0) {
            if (this.V0.contains(this.u0[i9].k)) {
                c5fVar = this;
            } else {
                boolean z2 = false;
                int i10 = 0;
                while (!z2) {
                    i10 = this.T0;
                    if (i10 >= this.I0 * this.K0) {
                        i10 = -1;
                        break;
                    }
                    int iD0 = this.d0(i10);
                    int iC0 = this.c0(this.T0);
                    boolean[] zArr = this.U0[iD0];
                    if (zArr[iC0]) {
                        zArr[iC0] = false;
                        z2 = true;
                    }
                    this.T0++;
                }
                int iD1 = this.d0(i10);
                int iC1 = this.c0(i10);
                if (i10 == -1) {
                    return;
                }
                if ((this.X0 & 2) <= 0 || (iArr = this.Y0) == null || (i3 = this.Z0) >= iArr.length) {
                    c5fVar = this;
                    c5fVar.b0(c5fVar.u0[i9], iD1, iC1, 1, 1);
                } else {
                    int[] iArr2 = iArr[i3];
                    if (iArr2[0] == i10) {
                        this.U0[iD1][iC1] = true;
                        if (this.h0(iD1, iC1, iArr2[1], iArr2[2])) {
                            w86 w86Var7 = this.u0[i9];
                            int[] iArr3 = this.Y0[this.Z0];
                            c5fVar = this;
                            c5fVar.b0(w86Var7, iD1, iC1, iArr3[1], iArr3[2]);
                            c5fVar.Z0++;
                        } else {
                            c5fVar = this;
                        }
                    } else {
                        c5fVar = this;
                        c5fVar.b0(c5fVar.u0[i9], iD1, iC1, 1, 1);
                    }
                }
            }
            i9++;
            this = c5fVar;
        }
    }

    public final int c0(int i) {
        return this.S0 == 1 ? i / this.I0 : i % this.K0;
    }

    public final int d0(int i) {
        return this.S0 == 1 ? i % this.I0 : i / this.K0;
    }

    public final void e0(int[][] iArr) {
        for (int[] iArr2 : iArr) {
            if (!h0(d0(iArr2[0]), c0(iArr2[0]), iArr2[1], iArr2[2])) {
                return;
            }
        }
    }

    public final void f0(int[][] iArr) {
        if ((this.X0 & 2) > 0) {
            return;
        }
        int i = 0;
        while (i < iArr.length) {
            int iD0 = this.d0(iArr[i][0]);
            int iC0 = this.c0(iArr[i][0]);
            int[] iArr2 = iArr[i];
            if (!this.h0(iD0, iC0, iArr2[1], iArr2[2])) {
                return;
            }
            w86 w86Var = this.u0[i];
            int[] iArr3 = iArr[i];
            c5f c5fVar = this;
            c5fVar.b0(w86Var, iD0, iC0, iArr3[1], iArr3[2]);
            c5fVar.V0.add(c5fVar.u0[i].k);
            i++;
            this = c5fVar;
        }
    }

    public final void g0() {
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, this.I0, this.K0);
        this.U0 = zArr;
        for (boolean[] zArr2 : zArr) {
            Arrays.fill(zArr2, true);
        }
        int i = this.v0;
        if (i > 0) {
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i, 4);
            this.W0 = iArr;
            for (int[] iArr2 : iArr) {
                Arrays.fill(iArr2, -1);
            }
        }
    }

    public final boolean h0(int i, int i2, int i3, int i4) {
        for (int i5 = i; i5 < i + i3; i5++) {
            for (int i6 = i2; i6 < i2 + i4; i6++) {
                boolean[][] zArr = this.U0;
                if (i5 < zArr.length && i6 < zArr[0].length) {
                    boolean[] zArr2 = zArr[i5];
                    if (zArr2[i6]) {
                        zArr2[i6] = false;
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final int[][] i0(String str, boolean z) {
        int i;
        int i2;
        try {
            String[] strArrSplit = str.split(",");
            Arrays.sort(strArrSplit, new p((byte) 17));
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, strArrSplit.length, 3);
            if (this.I0 != 1 && this.K0 != 1) {
                for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                    String[] strArrSplit2 = strArrSplit[i3].trim().split(ServerSentEventKt.COLON);
                    String[] strArrSplit3 = strArrSplit2[1].split("x");
                    iArr[i3][0] = Integer.parseInt(strArrSplit2[0]);
                    if ((this.X0 & 1) > 0) {
                        iArr[i3][1] = Integer.parseInt(strArrSplit3[1]);
                        iArr[i3][2] = Integer.parseInt(strArrSplit3[0]);
                    } else {
                        iArr[i3][1] = Integer.parseInt(strArrSplit3[0]);
                        iArr[i3][2] = Integer.parseInt(strArrSplit3[1]);
                    }
                }
                return iArr;
            }
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < strArrSplit.length; i6++) {
                String[] strArrSplit4 = strArrSplit[i6].trim().split(ServerSentEventKt.COLON);
                iArr[i6][0] = Integer.parseInt(strArrSplit4[0]);
                int[] iArr2 = iArr[i6];
                iArr2[1] = 1;
                iArr2[2] = 1;
                if (this.K0 == 1) {
                    iArr2[1] = Integer.parseInt(strArrSplit4[1]);
                    i4 += iArr[i6][1];
                    if (z) {
                        i4--;
                    }
                }
                if (this.I0 == 1) {
                    iArr[i6][2] = Integer.parseInt(strArrSplit4[1]);
                    i5 += iArr[i6][2];
                    if (z) {
                        i5--;
                    }
                }
            }
            if (i4 != 0 && !this.H0 && (i2 = this.I0 + i4) <= 50 && this.J0 != i2) {
                this.J0 = i2;
                k0();
                g0();
            }
            if (i5 != 0 && !this.H0 && (i = this.K0 + i5) <= 50 && this.L0 != i) {
                this.L0 = i;
                k0();
                g0();
            }
            this.H0 = true;
            return iArr;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void k0() {
        int i;
        int i2 = this.J0;
        if (i2 != 0 && (i = this.L0) != 0) {
            this.I0 = i2;
            this.K0 = i;
            return;
        }
        int i3 = this.L0;
        if (i3 > 0) {
            this.K0 = i3;
            this.I0 = ((this.v0 + i3) - 1) / i3;
        } else if (i2 > 0) {
            this.I0 = i2;
            this.K0 = ((this.v0 + i2) - 1) / i2;
        } else {
            int iSqrt = (int) (Math.sqrt(this.v0) + 1.5d);
            this.I0 = iSqrt;
            this.K0 = ((this.v0 + iSqrt) - 1) / iSqrt;
        }
    }
}
