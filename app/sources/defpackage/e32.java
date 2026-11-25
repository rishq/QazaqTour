package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e32 implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ b42 c;
    public final /* synthetic */ ahz d;

    public /* synthetic */ e32(b42 b42Var, ahz ahzVar, byte b) {
        this.b = b;
        this.c = b42Var;
        this.d = ahzVar;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        byte b = this.b;
        b42 b42Var = this.c;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((exh) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    yiz yizVar = (yiz) b42Var.f.b.get(iIntValue);
                    boolean z = ((yiz) b42Var.f.b.get(iIntValue)).o;
                    zfx.b.getClass();
                    float f = y29.G;
                    shz.e(yizVar, z, this.d, ut3.J0(l7l.b, f, 0.0f, f, y29.H, 2), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                exh exhVar = (exh) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                exhVar.getClass();
                if ((iIntValue4 & 6) == 0) {
                    i = (((wce) rk5Var2).h(exhVar) ? 4 : 2) | iIntValue4;
                } else {
                    i = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i |= ((wce) rk5Var2).f(iIntValue3) ? 32 : 16;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(i & 1, (i & 147) != 146)) {
                    zfx.b.getClass();
                    float f2 = y29.G;
                    shz.e((yiz) b42Var.f.b.get(iIntValue3), ((yiz) b42Var.f.b.get(iIntValue3)).o, this.d, exh.a(exhVar, ut3.J0(l7l.b, f2, 0.0f, f2, y29.H, 2), null, 7), wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
