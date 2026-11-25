package defpackage;

import androidx.compose.runtime.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fly {
    public static final fzq g = uq50.Q(new etu(25), new ftu(22));
    public final fqw a;
    public final fqw b = b.a(0.0f);
    public final hqw c = b.b(0);
    public zis d = zis.e;
    public long e = tny.b;
    public final uhl f;

    public fly(lbo lboVar, float f) {
        this.a = b.a(f);
        this.f = b.d(lboVar, vlf.t);
    }

    public final float a() {
        return this.a.g();
    }

    public final void b(lbo lboVar, zis zisVar, int i, int i2) {
        float f;
        float f2 = i2 - i;
        this.b.h(f2);
        float f3 = zisVar.a;
        float f4 = zisVar.b;
        zis zisVar2 = this.d;
        float f5 = zisVar2.a;
        fqw fqwVar = this.a;
        if (f3 != f5 || f4 != zisVar2.b) {
            boolean z = lboVar == lbo.Vertical;
            if (z) {
                f3 = f4;
            }
            float f6 = z ? zisVar.d : zisVar.c;
            float fA = a();
            float f7 = i;
            float f8 = fA + f7;
            if (f6 <= f8 && (f3 >= fA || f6 - f3 <= f7)) {
                f = (f3 >= fA || f6 - f3 > f7) ? 0.0f : f3 - fA;
            } else {
                f = f6 - f8;
            }
            fqwVar.h(a() + f);
            this.d = zisVar;
        }
        fqwVar.h(ixr.c(a(), 0.0f, f2));
        this.c.h(i);
    }
}
