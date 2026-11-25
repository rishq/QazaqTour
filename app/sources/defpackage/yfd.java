package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yfd extends inf {
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public boolean H0;
    public float I0;
    public float J0;
    public float K0;
    public float L0;
    public zcd n0;
    public HashMap o0;
    public HashMap p0;
    public HashMap q0;
    public int r0;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public int w0;
    public int x0;
    public byte y0;
    public byte z0;

    public yfd(r5x r5xVar, p5x p5xVar) {
        super(r5xVar, p5xVar);
        this.r0 = 0;
        this.s0 = -1;
        this.t0 = -1;
        this.u0 = -1;
        this.v0 = -1;
        this.w0 = -1;
        this.x0 = -1;
        this.y0 = (byte) 2;
        this.z0 = (byte) 2;
        this.A0 = 0;
        this.B0 = 0;
        this.C0 = 0;
        this.D0 = 0;
        this.E0 = 0;
        this.F0 = 0;
        this.G0 = -1;
        this.H0 = false;
        this.I0 = 0.5f;
        this.J0 = 0.5f;
        this.K0 = 0.5f;
        this.L0 = 0.5f;
        if (p5xVar == p5x.VERTICAL_FLOW) {
            this.H0 = true;
        }
    }

    @Override // defpackage.inf, defpackage.e86, defpackage.gls
    public final void apply() {
        s();
        b(this.n0);
        zcd zcdVar = this.n0;
        zcdVar.X0 = this.H0;
        zcdVar.V0 = this.r0;
        int i = this.G0;
        if (i != -1) {
            zcdVar.W0 = i;
        }
        int i2 = this.C0;
        if (i2 != 0) {
            zcdVar.y0 = i2;
        }
        int i3 = this.E0;
        if (i3 != 0) {
            zcdVar.w0 = i3;
        }
        int i4 = this.D0;
        if (i4 != 0) {
            zcdVar.z0 = i4;
        }
        int i5 = this.F0;
        if (i5 != 0) {
            zcdVar.x0 = i5;
        }
        int i6 = this.B0;
        if (i6 != 0) {
            zcdVar.R0 = i6;
        }
        int i7 = this.A0;
        if (i7 != 0) {
            zcdVar.S0 = i7;
        }
        float f = this.h;
        if (f != 0.5f) {
            zcdVar.L0 = f;
        }
        float f2 = this.K0;
        if (f2 != 0.5f) {
            zcdVar.N0 = f2;
        }
        float f3 = this.L0;
        if (f3 != 0.5f) {
            zcdVar.P0 = f3;
        }
        float f4 = this.i;
        if (f4 != 0.5f) {
            zcdVar.M0 = f4;
        }
        float f5 = this.I0;
        if (f5 != 0.5f) {
            zcdVar.O0 = f5;
        }
        float f6 = this.J0;
        if (f6 != 0.5f) {
            zcdVar.Q0 = f6;
        }
        byte b = this.z0;
        if (b != 2) {
            zcdVar.T0 = b;
        }
        byte b2 = this.y0;
        if (b2 != 2) {
            zcdVar.U0 = b2;
        }
        int i8 = this.s0;
        if (i8 != -1) {
            zcdVar.G0 = i8;
        }
        int i9 = this.t0;
        if (i9 != -1) {
            zcdVar.I0 = i9;
        }
        int i10 = this.u0;
        if (i10 != -1) {
            zcdVar.K0 = i10;
        }
        int i11 = this.v0;
        if (i11 != -1) {
            zcdVar.F0 = i11;
        }
        int i12 = this.w0;
        if (i12 != -1) {
            zcdVar.H0 = i12;
        }
        int i13 = this.x0;
        if (i13 != -1) {
            zcdVar.J0 = i13;
        }
        r();
    }

    @Override // defpackage.inf
    public final knf s() {
        zcd zcdVar = this.n0;
        if (zcdVar != null) {
            return zcdVar;
        }
        zcd zcdVar2 = new zcd();
        this.n0 = zcdVar2;
        return zcdVar2;
    }
}
