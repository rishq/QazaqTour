package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class n52 {
    public final y42 d;
    public zrw a = null;
    public float b = 0.0f;
    public final ArrayList c = new ArrayList();
    public boolean e = false;

    public n52(rt60 rt60Var) {
        this.d = new y42(this, rt60Var);
    }

    public final void a(xci xciVar, int i) {
        zrw zrwVarJ = xciVar.j(i);
        y42 y42Var = this.d;
        y42Var.g(zrwVarJ, 1.0f);
        y42Var.g(xciVar.j(i), -1.0f);
    }

    public final void b(zrw zrwVar, zrw zrwVar2, zrw zrwVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        y42 y42Var = this.d;
        if (z) {
            y42Var.g(zrwVar, 1.0f);
            y42Var.g(zrwVar2, -1.0f);
            y42Var.g(zrwVar3, -1.0f);
        } else {
            y42Var.g(zrwVar, -1.0f);
            y42Var.g(zrwVar2, 1.0f);
            y42Var.g(zrwVar3, 1.0f);
        }
    }

    public final void c(zrw zrwVar, zrw zrwVar2, zrw zrwVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        y42 y42Var = this.d;
        if (z) {
            y42Var.g(zrwVar, 1.0f);
            y42Var.g(zrwVar2, -1.0f);
            y42Var.g(zrwVar3, 1.0f);
        } else {
            y42Var.g(zrwVar, -1.0f);
            y42Var.g(zrwVar2, 1.0f);
            y42Var.g(zrwVar3, -1.0f);
        }
    }

    public zrw d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.a == null && this.b == 0.0f && this.d.d() == 0;
    }

    public final zrw f(boolean[] zArr, zrw zrwVar) {
        yrw yrwVar;
        y42 y42Var = this.d;
        int iD = y42Var.d();
        zrw zrwVar2 = null;
        float f = 0.0f;
        for (int i = 0; i < iD; i++) {
            float f2 = y42Var.f(i);
            if (f2 < 0.0f) {
                zrw zrwVarE = y42Var.e(i);
                if ((zArr == null || !zArr[zrwVarE.c]) && zrwVarE != zrwVar && (((yrwVar = zrwVarE.j) == yrw.SLACK || yrwVar == yrw.ERROR) && f2 < f)) {
                    f = f2;
                    zrwVar2 = zrwVarE;
                }
            }
        }
        return zrwVar2;
    }

    public final void g(zrw zrwVar) {
        zrw zrwVar2 = this.a;
        y42 y42Var = this.d;
        if (zrwVar2 != null) {
            y42Var.g(zrwVar2, -1.0f);
            this.a.d = -1;
            this.a = null;
        }
        float fH = y42Var.h(zrwVar, true) * (-1.0f);
        this.a = zrwVar;
        if (fH == 1.0f) {
            return;
        }
        this.b /= fH;
        int i = y42Var.h;
        for (int i2 = 0; i != -1 && i2 < y42Var.a; i2++) {
            float[] fArr = y42Var.g;
            fArr[i] = fArr[i] / fH;
            i = y42Var.f[i];
        }
    }

    public final void h(xci xciVar, zrw zrwVar, boolean z) {
        if (zrwVar.g) {
            y42 y42Var = this.d;
            float fC = y42Var.c(zrwVar);
            this.b = (zrwVar.f * fC) + this.b;
            y42Var.h(zrwVar, z);
            if (z) {
                zrwVar.b(this);
            }
            if (y42Var.d() == 0) {
                this.e = true;
                xciVar.b = true;
            }
        }
    }

    public void i(xci xciVar, n52 n52Var, boolean z) {
        y42 y42Var = this.d;
        y42Var.getClass();
        float fC = y42Var.c(n52Var.a);
        y42Var.h(n52Var.a, z);
        y42 y42Var2 = n52Var.d;
        int iD = y42Var2.d();
        for (int i = 0; i < iD; i++) {
            zrw zrwVarE = y42Var2.e(i);
            y42Var.a(zrwVarE, y42Var2.c(zrwVarE) * fC, z);
        }
        this.b = (n52Var.b * fC) + this.b;
        if (z) {
            n52Var.a.b(this);
        }
        if (this.a == null || y42Var.d() != 0) {
            return;
        }
        this.e = true;
        xciVar.b = true;
    }

    public String toString() {
        boolean z;
        String strConcat = (this.a == null ? "0" : "" + this.a).concat(" = ");
        if (this.b != 0.0f) {
            strConcat = strConcat + this.b;
            z = true;
        } else {
            z = false;
        }
        y42 y42Var = this.d;
        int iD = y42Var.d();
        for (int i = 0; i < iD; i++) {
            zrw zrwVarE = y42Var.e(i);
            if (zrwVarE != null) {
                float f = y42Var.f(i);
                if (f != 0.0f) {
                    String string = zrwVarE.toString();
                    if (z) {
                        if (f > 0.0f) {
                            strConcat = strConcat.concat(" + ");
                        } else {
                            strConcat = strConcat.concat(" - ");
                            f *= -1.0f;
                        }
                    } else if (f < 0.0f) {
                        strConcat = strConcat.concat("- ");
                        f *= -1.0f;
                    }
                    strConcat = f == 1.0f ? strConcat.concat(string) : strConcat + f + ServerSentEventKt.SPACE + string;
                    z = true;
                }
            }
        }
        return !z ? strConcat.concat("0.0") : strConcat;
    }
}
