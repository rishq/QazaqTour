package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class de20 implements yd20 {
    public final igl b;
    public final jgl c;
    public final short d;
    public final ux9 e;
    public int[] f = xd20.a;
    public float[] g;
    public af1 h;
    public af1 i;
    public af1 j;
    public af1 k;
    public float[] l;
    public float[] m;
    public mpd n;

    /* JADX WARN: Multi-variable type inference failed */
    public de20(igl iglVar, jgl jglVar, int i, ux9 ux9Var) {
        this.b = iglVar;
        this.c = jglVar;
        this.d = i;
        this.e = ux9Var;
        float[] fArr = xd20.b;
        this.g = fArr;
        this.l = fArr;
        this.m = fArr;
        this.n = xd20.c;
    }

    public final float a(int i, int i2, boolean z) {
        ux9 ux9VarA;
        float f;
        igl iglVar = this.b;
        if (i >= iglVar.b - 1) {
            f = i2;
        } else {
            int iE = iglVar.e(i);
            int iE2 = iglVar.e(i + 1);
            if (i2 != iE) {
                int i3 = iE2 - iE;
                ce20 ce20Var = (ce20) this.c.b(iE);
                if (ce20Var == null || (ux9VarA = ce20Var.a()) == null) {
                    ux9VarA = this.e;
                }
                float f2 = i3;
                float fD = ux9VarA.d((i2 - iE) / f2);
                return z ? fD : ((f2 * fD) + iE) / 1000.0f;
            }
            f = iE;
        }
        return f / 1000.0f;
    }

    public final void d(af1 af1Var, af1 af1Var2, af1 af1Var3) {
        float[] fArr;
        boolean z = this.n != xd20.c;
        af1 af1Var4 = this.h;
        jgl jglVar = this.c;
        igl iglVar = this.b;
        if (af1Var4 == null) {
            this.h = af1Var.c();
            this.i = af1Var3.c();
            int i = iglVar.b;
            float[] fArr2 = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr2[i2] = iglVar.e(i2) / 1000.0f;
            }
            this.g = fArr2;
            int i3 = iglVar.b;
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                if (!nie.y(0)) {
                    z = true;
                }
                iArr[i4] = 0;
            }
            this.f = iArr;
        }
        if (z) {
            if (this.n != xd20.c && Intrinsics.f(this.j, af1Var) && Intrinsics.f(this.k, af1Var2)) {
                return;
            }
            this.j = af1Var;
            this.k = af1Var2;
            int iB = af1Var.b() + (af1Var.b() % 2);
            this.l = new float[iB];
            this.m = new float[iB];
            int i5 = iglVar.b;
            float[][] fArr3 = new float[i5][];
            for (int i6 = 0; i6 < i5; i6++) {
                int iE = iglVar.e(i6);
                ce20 ce20Var = (ce20) jglVar.b(iE);
                if (iE == 0 && ce20Var == null) {
                    fArr = new float[iB];
                    for (int i7 = 0; i7 < iB; i7++) {
                        fArr[i7] = af1Var.a(i7);
                    }
                } else if (iE == this.d && ce20Var == null) {
                    fArr = new float[iB];
                    for (int i8 = 0; i8 < iB; i8++) {
                        fArr[i8] = af1Var2.a(i8);
                    }
                } else {
                    ce20Var.getClass();
                    af1 af1VarB = ce20Var.b();
                    float[] fArr4 = new float[iB];
                    for (int i9 = 0; i9 < iB; i9++) {
                        fArr4[i9] = af1VarB.a(i9);
                    }
                    fArr = fArr4;
                }
                fArr3[i6] = fArr;
            }
            this.n = new mpd(this.f, this.g, fArr3);
        }
    }

    @Override // defpackage.yd20
    public final int j() {
        return 0;
    }

    @Override // defpackage.yd20
    public final int k() {
        return this.d;
    }

    @Override // defpackage.wd20
    public final af1 o(long j, af1 af1Var, af1 af1Var2, af1 af1Var3) {
        long j2 = j / 1000000;
        int[] iArr = xd20.a;
        long j3 = this.d;
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 > j3) {
            j2 = j3;
        }
        if (j2 < 0) {
            return af1Var3;
        }
        d(af1Var, af1Var2, af1Var3);
        af1 af1Var4 = this.i;
        af1Var4.getClass();
        int i = 0;
        if (this.n != xd20.c) {
            int i2 = (int) j2;
            int iC = igl.c(this.b, i2);
            if (iC < -1) {
                iC = -(iC + 2);
            }
            float fA = a(iC, i2, false);
            float[] fArr = this.m;
            this.n.q(fA, fArr);
            int length = fArr.length;
            while (i < length) {
                af1Var4.e(i, fArr[i]);
                i++;
            }
        } else {
            af1 af1VarU = u((j2 - 1) * 1000000, af1Var, af1Var2, af1Var3);
            af1 af1VarU2 = u(j2 * 1000000, af1Var, af1Var2, af1Var3);
            int iB = af1VarU.b();
            while (i < iB) {
                af1Var4.e(i, (af1VarU.a(i) - af1VarU2.a(i)) * 1000.0f);
                i++;
            }
        }
        return af1Var4;
    }

    @Override // defpackage.wd20
    public final af1 u(long j, af1 af1Var, af1 af1Var2, af1 af1Var3) {
        af1 af1VarB;
        af1 af1VarB2;
        long j2 = j / 1000000;
        int[] iArr = xd20.a;
        short s = this.d;
        long j3 = s;
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 <= j3) {
            j3 = j2;
        }
        int i = (int) j3;
        jgl jglVar = this.c;
        ce20 ce20Var = (ce20) jglVar.b(i);
        if (ce20Var != null) {
            return ce20Var.b();
        }
        if (i >= s) {
            return af1Var2;
        }
        if (i <= 0) {
            return af1Var;
        }
        d(af1Var, af1Var2, af1Var3);
        af1 af1Var4 = this.h;
        af1Var4.getClass();
        mpd mpdVar = this.n;
        mpd mpdVar2 = xd20.c;
        igl iglVar = this.b;
        int i2 = 0;
        if (mpdVar != mpdVar2) {
            int iC = igl.c(iglVar, i);
            if (iC < -1) {
                iC = -(iC + 2);
            }
            float fA = a(iC, i, false);
            float[] fArr = this.l;
            this.n.p(fA, fArr);
            int length = fArr.length;
            while (i2 < length) {
                af1Var4.e(i2, fArr[i2]);
                i2++;
            }
        } else {
            int iC2 = igl.c(iglVar, i);
            if (iC2 < -1) {
                iC2 = -(iC2 + 2);
            }
            float fA2 = a(iC2, i, true);
            ce20 ce20Var2 = (ce20) jglVar.b(iglVar.e(iC2));
            if (ce20Var2 != null && (af1VarB2 = ce20Var2.b()) != null) {
                af1Var = af1VarB2;
            }
            ce20 ce20Var3 = (ce20) jglVar.b(iglVar.e(iC2 + 1));
            if (ce20Var3 != null && (af1VarB = ce20Var3.b()) != null) {
                af1Var2 = af1VarB;
            }
            int iB = af1Var4.b();
            while (i2 < iB) {
                af1Var4.e(i2, (af1Var2.a(i2) * fA2) + ((1.0f - fA2) * af1Var.a(i2)));
                i2++;
            }
        }
        return af1Var4;
    }
}
