package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w720 implements y3e {
    public final /* synthetic */ byte b;

    public /* synthetic */ w720(byte b) {
        this.b = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.b) {
            case 0:
                o7l o7lVar = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar.getClass();
                wce wceVar = (wce) ((rk5) obj2);
                wceVar.F0(111082398);
                o7l o7lVarJ0 = ut3.J0(o7lVar, 0.0f, 0.0f, 0.0f, 16.0f, 7);
                wceVar.w(false);
                return o7lVarJ0;
            default:
                ij6 ij6Var = (ij6) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((wce) rk5Var).h(ij6Var) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    rj3.a(yg8.n(phw.g(phw.e(ut3.H0(l7l.b, 0.0f, kj6.g, 1), 1.0f), kj6.f), ij6Var.c, bb20.k), wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }
}
