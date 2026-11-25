package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b99 implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;

    public /* synthetic */ b99(float f, byte b) {
        this.b = b;
        this.c = f;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.b;
        float f = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj3;
                int iA = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iA & 1, (iA & 129) != 128)) {
                    hvo.f(f, 0, wceVar, null);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((exh) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 129) != 128)) {
                    u2j.d(phw.g(phw.e(l7l.b, 1.0f), f), wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
