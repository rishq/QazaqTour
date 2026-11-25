package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zjj implements j39 {
    public boolean b;
    public long c = 9223372034707292159L;
    public long d = 0;
    public final /* synthetic */ ckj e;

    public zjj(ckj ckjVar) {
        this.e = ckjVar;
    }

    public final boolean a() {
        return this.b;
    }

    @Override // defpackage.j39
    public final float b() {
        return this.e.b();
    }

    public final long c() {
        return this.c;
    }

    public final long d() {
        return this.d;
    }

    public final void f(s0g s0gVar, float f) {
        ckj ckjVar = this.e;
        uy2 uy2Var = ckjVar.n;
        if (uy2Var == null) {
            uy2Var = new uy2((byte) 5);
            ckjVar.n = uy2Var;
        }
        int iD = w52.D((s0g[]) uy2Var.b, s0gVar);
        if (iD >= 0) {
            float[] fArr = (float[]) uy2Var.c;
            if (fArr[iD] != f) {
                fArr[iD] = f;
                ((byte[]) uy2Var.d)[iD] = 1;
                return;
            } else {
                byte[] bArr = (byte[]) uy2Var.d;
                if (bArr[iD] == 2) {
                    bArr[iD] = 0;
                    return;
                }
                return;
            }
        }
        int i = uy2Var.a;
        s0g[] s0gVarArr = (s0g[]) uy2Var.b;
        if (i == s0gVarArr.length) {
            int i2 = i * 2;
            uy2Var.b = (s0g[]) Arrays.copyOf(s0gVarArr, i2);
            uy2Var.c = Arrays.copyOf((float[]) uy2Var.c, i2);
            uy2Var.d = Arrays.copyOf((byte[]) uy2Var.d, i2);
        }
        ((s0g[]) uy2Var.b)[i] = s0gVar;
        ((byte[]) uy2Var.d)[i] = 3;
        ((float[]) uy2Var.c)[i] = f;
        uy2Var.a++;
    }

    @Override // defpackage.j39
    public final float u0() {
        return this.e.u0();
    }
}
