package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p5r extends n52 {
    public zrw[] f;
    public int g;
    public fzq h;

    @Override // defpackage.n52
    public final zrw d(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.g; i2++) {
            zrw[] zrwVarArr = this.f;
            zrw zrwVar = zrwVarArr[i2];
            if (!zArr[zrwVar.c]) {
                fzq fzqVar = this.h;
                fzqVar.c = zrwVar;
                int i3 = 8;
                if (i != -1) {
                    zrw zrwVar2 = zrwVarArr[i];
                    while (i3 >= 0) {
                        float f = zrwVar2.i[i3];
                        float f2 = ((zrw) fzqVar.c).i[i3];
                        if (f2 != f) {
                            if (f2 >= f) {
                                break;
                            }
                            i = i2;
                            break;
                            break;
                        }
                        i3--;
                    }
                } else {
                    while (i3 >= 0) {
                        float f3 = ((zrw) fzqVar.c).i[i3];
                        if (f3 > 0.0f) {
                            break;
                        }
                        if (f3 < 0.0f) {
                            i = i2;
                            break;
                        }
                        i3--;
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f[i];
    }

    @Override // defpackage.n52
    public final boolean e() {
        return this.g == 0;
    }

    @Override // defpackage.n52
    public final void i(xci xciVar, n52 n52Var, boolean z) {
        zrw zrwVar = n52Var.a;
        if (zrwVar == null) {
            return;
        }
        float[] fArr = zrwVar.i;
        y42 y42Var = n52Var.d;
        int iD = y42Var.d();
        for (int i = 0; i < iD; i++) {
            zrw zrwVarE = y42Var.e(i);
            float f = y42Var.f(i);
            fzq fzqVar = this.h;
            fzqVar.c = zrwVarE;
            if (zrwVarE.b) {
                boolean z2 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr2 = ((zrw) fzqVar.c).i;
                    float f2 = (fArr[i2] * f) + fArr2[i2];
                    fArr2[i2] = f2;
                    if (Math.abs(f2) < 1.0E-4f) {
                        ((zrw) fzqVar.c).i[i2] = 0.0f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((p5r) fzqVar.d).k((zrw) fzqVar.c);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f3 = fArr[i3];
                    if (f3 != 0.0f) {
                        float f4 = f3 * f;
                        if (Math.abs(f4) < 1.0E-4f) {
                            f4 = 0.0f;
                        }
                        ((zrw) fzqVar.c).i[i3] = f4;
                    } else {
                        ((zrw) fzqVar.c).i[i3] = 0.0f;
                    }
                }
                j(zrwVarE);
            }
            this.b = (n52Var.b * f) + this.b;
        }
        k(zrwVar);
    }

    public final void j(zrw zrwVar) {
        int i = this.g + 1;
        zrw[] zrwVarArr = this.f;
        if (i > zrwVarArr.length) {
            zrw[] zrwVarArr2 = (zrw[]) Arrays.copyOf(zrwVarArr, zrwVarArr.length * 2);
            this.f = zrwVarArr2;
        }
        zrw[] zrwVarArr3 = this.f;
        int i2 = this.g;
        zrwVarArr3[i2] = zrwVar;
        int i3 = i2 + 1;
        this.g = i3;
        if (i3 > 1) {
            int i4 = zrwVar.c;
        }
        zrwVar.b = true;
        zrwVar.a(this);
    }

    public final void k(zrw zrwVar) {
        int i = 0;
        while (i < this.g) {
            if (this.f[i] == zrwVar) {
                while (true) {
                    int i2 = this.g;
                    if (i >= i2 - 1) {
                        this.g = i2 - 1;
                        zrwVar.b = false;
                        return;
                    } else {
                        zrw[] zrwVarArr = this.f;
                        int i3 = i + 1;
                        zrwVarArr[i] = zrwVarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.n52
    public final String toString() {
        fzq fzqVar = this.h;
        String strG = cy3.g(this.b, ") : ", new StringBuilder(" goal -> ("));
        for (int i = 0; i < this.g; i++) {
            fzqVar.c = this.f[i];
            strG = strG + fzqVar + ServerSentEventKt.SPACE;
        }
        return strG;
    }
}
