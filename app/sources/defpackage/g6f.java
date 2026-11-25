package defpackage;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g6f extends inf {
    public int A0;
    public c5f n0;
    public int o0;
    public int p0;
    public int q0;
    public int r0;
    public int s0;
    public int t0;
    public float u0;
    public float v0;
    public String w0;
    public String x0;
    public String y0;
    public String z0;

    public g6f(r5x r5xVar, p5x p5xVar) {
        super(r5xVar, p5xVar);
        this.o0 = 0;
        this.p0 = 0;
        this.q0 = 0;
        if (p5xVar == p5x.ROW) {
            this.s0 = 1;
        } else if (p5xVar == p5x.COLUMN) {
            this.t0 = 1;
        }
    }

    @Override // defpackage.inf, defpackage.e86, defpackage.gls
    public final void apply() {
        s();
        c5f c5fVar = this.n0;
        int i = this.r0;
        c5fVar.getClass();
        if ((i == 0 || i == 1) && c5fVar.S0 != i) {
            c5fVar.S0 = i;
        }
        int i2 = this.s0;
        if (i2 != 0) {
            c5f c5fVar2 = this.n0;
            if (i2 > 50) {
                c5fVar2.getClass();
            } else if (c5fVar2.J0 != i2) {
                c5fVar2.J0 = i2;
                c5fVar2.k0();
                c5fVar2.g0();
            }
        }
        int i3 = this.t0;
        if (i3 != 0) {
            c5f c5fVar3 = this.n0;
            if (i3 > 50) {
                c5fVar3.getClass();
            } else if (c5fVar3.L0 != i3) {
                c5fVar3.L0 = i3;
                c5fVar3.k0();
                c5fVar3.g0();
            }
        }
        float f = this.u0;
        if (f != 0.0f) {
            c5f c5fVar4 = this.n0;
            if (f < 0.0f) {
                c5fVar4.getClass();
            } else if (c5fVar4.M0 != f) {
                c5fVar4.M0 = f;
            }
        }
        float f2 = this.v0;
        if (f2 != 0.0f) {
            c5f c5fVar5 = this.n0;
            if (f2 < 0.0f) {
                c5fVar5.getClass();
            } else if (c5fVar5.N0 != f2) {
                c5fVar5.N0 = f2;
            }
        }
        String str = this.w0;
        if (str != null && !str.isEmpty()) {
            c5f c5fVar6 = this.n0;
            String str2 = this.w0;
            String str3 = c5fVar6.O0;
            if (str3 == null || !str3.equals(str2)) {
                c5fVar6.O0 = str2;
            }
        }
        String str4 = this.x0;
        if (str4 != null && !str4.isEmpty()) {
            c5f c5fVar7 = this.n0;
            String str5 = this.x0;
            String str6 = c5fVar7.P0;
            if (str6 == null || !str6.equals(str5)) {
                c5fVar7.P0 = str5;
            }
        }
        String str7 = this.y0;
        if (str7 != null && !str7.isEmpty()) {
            c5f c5fVar8 = this.n0;
            String str8 = this.y0;
            String str9 = c5fVar8.Q0;
            if (str9 == null || !str9.equals(str8.toString())) {
                c5fVar8.H0 = false;
                c5fVar8.Q0 = str8.toString();
            }
        }
        String str10 = this.z0;
        if (str10 != null && !str10.isEmpty()) {
            c5f c5fVar9 = this.n0;
            String str11 = this.z0;
            String str12 = c5fVar9.R0;
            if (str12 == null || !str12.equals(str11)) {
                c5fVar9.H0 = false;
                c5fVar9.R0 = str11;
            }
        }
        c5f c5fVar10 = this.n0;
        c5fVar10.X0 = this.A0;
        int i4 = this.o0;
        c5fVar10.y0 = i4;
        c5fVar10.z0 = i4;
        c5fVar10.w0 = this.p0;
        c5fVar10.x0 = this.q0;
        r();
    }

    @Override // defpackage.inf
    public final knf s() {
        int[][] iArrI0;
        int[][] iArrI1;
        boolean[][] zArr;
        c5f c5fVar = this.n0;
        if (c5fVar == null) {
            c5fVar = new c5f();
            c5fVar.H0 = false;
            c5fVar.T0 = 0;
            c5fVar.V0 = new HashSet();
            c5fVar.Z0 = 0;
            c5fVar.k0();
            int[][] iArr = c5fVar.W0;
            boolean z = iArr != null && iArr.length == c5fVar.v0 && (zArr = c5fVar.U0) != null && zArr.length == c5fVar.I0 && zArr[0].length == c5fVar.K0;
            if (!z) {
                c5fVar.g0();
            }
            if (z) {
                for (int i = 0; i < c5fVar.U0.length; i++) {
                    int i2 = 0;
                    while (true) {
                        boolean[][] zArr2 = c5fVar.U0;
                        if (i2 < zArr2[0].length) {
                            zArr2[i][i2] = true;
                            i2++;
                        }
                    }
                }
                for (int i3 = 0; i3 < c5fVar.W0.length; i3++) {
                    int i4 = 0;
                    while (true) {
                        int[][] iArr2 = c5fVar.W0;
                        if (i4 < iArr2[0].length) {
                            iArr2[i3][i4] = -1;
                            i4++;
                        }
                    }
                }
            }
            c5fVar.T0 = 0;
            String str = c5fVar.R0;
            if (str != null && !str.trim().isEmpty() && (iArrI1 = c5fVar.i0(c5fVar.R0, false)) != null) {
                c5fVar.e0(iArrI1);
            }
            String str2 = c5fVar.Q0;
            if (str2 != null && !str2.trim().isEmpty() && (iArrI0 = c5fVar.i0(c5fVar.Q0, true)) != null) {
                c5fVar.f0(iArrI0);
            }
            this.n0 = c5fVar;
        }
        return c5fVar;
    }
}
