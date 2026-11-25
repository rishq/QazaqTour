package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yyo implements rl3 {
    public final h0p b;
    public final rl3 c;
    public final huh d;

    public yyo(h0p h0pVar, rl3 rl3Var, huh huhVar) {
        this.b = h0pVar;
        this.c = rl3Var;
        this.d = huhVar;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0012  */
    @Override // defpackage.rl3
    public final float a(float f, float f2, float f3) {
        int iO;
        int iO2;
        int iO3;
        float fA = this.c.a(f, f2, f3);
        boolean z = false;
        if (f <= 0.0f) {
            float f4 = f + f2;
            Map map = hp20.a;
            if (f4 <= 1.0f) {
                z = true;
            }
        } else if (f + f2 > f3) {
            z = true;
        }
        float fAbs = Math.abs(fA);
        huh huhVar = this.d;
        h0p h0pVar = this.b;
        if (fAbs != 0.0f && z) {
            if (huhVar == huh.Rtl && h0pVar.k().e == lbo.Horizontal) {
                iO3 = h0pVar.o() + (-h0pVar.f);
            } else {
                iO3 = h0pVar.f;
            }
            float fO = iO3 * (-1.0f);
            while (fA > 0.0f && fO < fA) {
                fO += h0pVar.o();
            }
            while (fA < 0.0f && fO > fA) {
                fO -= h0pVar.o();
            }
            return fO;
        }
        int i = h0pVar.f;
        uhl uhlVar = h0pVar.E;
        if (Math.abs(i) < 1.0E-6d) {
            return 0.0f;
        }
        huh huhVar2 = huh.Rtl;
        if (huhVar == huhVar2 && h0pVar.k().e == lbo.Horizontal) {
            iO = h0pVar.o() + (-h0pVar.f);
        } else {
            iO = h0pVar.f;
        }
        float f5 = iO * (-1.0f);
        if (huhVar == huhVar2 && h0pVar.k().e == lbo.Horizontal) {
            if (!((Boolean) ((nqw) uhlVar).getValue()).booleanValue()) {
                iO2 = h0pVar.o();
                f5 += iO2;
            }
        } else if (((Boolean) ((nqw) uhlVar).getValue()).booleanValue()) {
            iO2 = h0pVar.o();
            f5 += iO2;
        }
        return ixr.c(f5, -f3, f3);
    }
}
