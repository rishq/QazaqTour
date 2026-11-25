package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u0i implements xyu {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xyu b;
    public final /* synthetic */ ozu c;

    public /* synthetic */ u0i(xyu xyuVar, ozu ozuVar, byte b) {
        this.a = b;
        this.c = ozuVar;
        this.b = xyuVar;
    }

    @Override // defpackage.xyu
    public final float a(float f) {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.a(f);
    }

    public final int b(int i) {
        Object obj;
        byte b = this.a;
        ozu ozuVar = this.c;
        switch (b) {
            case 0:
                s0i s0iVarH = ((e1i) ozuVar).h();
                if (s0iVarH.k.isEmpty()) {
                    return 0;
                }
                int iC = c();
                if (i > e() || iC > i) {
                    return ((i - c()) * nn1.I(s0iVarH)) - d();
                }
                List list = s0iVarH.k;
                int size = list.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        obj = list.get(i2);
                        if (((t0i) obj).a != i) {
                            i2++;
                        }
                    } else {
                        obj = null;
                    }
                }
                t0i t0iVar = (t0i) obj;
                if (t0iVar != null) {
                    return t0iVar.o;
                }
                return 0;
            default:
                h0p h0pVar = (h0p) ozuVar;
                return (int) (ixr.f(mri.C(h0pVar) + ((long) gmk.b(((h0pVar.o() * (i - h0pVar.d.c())) - (h0pVar.d.d() * h0pVar.o())) + 0.0f)), h0pVar.h, h0pVar.g) - mri.C(h0pVar));
        }
    }

    public final int c() {
        byte b = this.a;
        ozu ozuVar = this.c;
        switch (b) {
            case 0:
                return ((e1i) ozuVar).e.d();
            default:
                return ((h0p) ozuVar).e;
        }
    }

    public final int d() {
        byte b = this.a;
        ozu ozuVar = this.c;
        switch (b) {
            case 0:
                return ((e1i) ozuVar).e.e();
            default:
                return ((h0p) ozuVar).f;
        }
    }

    public final int e() {
        byte b = this.a;
        ozu ozuVar = this.c;
        switch (b) {
            case 0:
                t0i t0iVar = (t0i) CollectionsKt.f0(((e1i) ozuVar).h().k);
                if (t0iVar != null) {
                    return t0iVar.a;
                }
                return 0;
            default:
                return ((qok) CollectionsKt.d0(((h0p) ozuVar).k().a)).a;
        }
    }

    public final void f(int i, int i2) {
        byte b = this.a;
        ozu ozuVar = this.c;
        switch (b) {
            case 0:
                ((e1i) ozuVar).j(i, i2);
                break;
            default:
                h0p h0pVar = (h0p) ozuVar;
                float fO = h0pVar.o();
                h0pVar.u(fO != 0.0f ? i2 / fO : 0.0f, i, true);
                break;
        }
    }
}
