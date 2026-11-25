package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e8q implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ l61 c;

    public /* synthetic */ e8q(l61 l61Var, byte b) {
        this.b = b;
        this.c = l61Var;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.b;
        l61 l61Var = this.c;
        l7l l7lVar = l7l.b;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj3;
                int iA = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar = (wce) rk5Var;
                if (!wceVar.t0(iA & 1, (iA & 129) != 128)) {
                    wceVar.w0();
                } else if (l61Var == null) {
                    wceVar.F0(692514857);
                    bx9 bx9Var = biw.a;
                    jy9.G.w(6, wceVar, phw.d(l7lVar, 1.0f), false);
                    wceVar.w(false);
                } else {
                    wceVar.F0(692626643);
                    iyi.e(l61Var, wceVar, 0);
                    wceVar.w(false);
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj3;
                int iD = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iD & 1, (iD & 129) != 128)) {
                    if (l61Var == null) {
                        wceVar2.F0(2119546273);
                    } else {
                        wceVar2.F0(2119546274);
                        iyi.e(l61Var, wceVar2, 0);
                    }
                    wceVar2.w(false);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                rk5 rk5Var3 = (rk5) obj3;
                int iA2 = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iA2 & 1, (iA2 & 129) != 128)) {
                    l61 l61Var2 = this.c;
                    if (l61Var2 == null) {
                        wceVar3.F0(1753033973);
                        wceVar3.w(false);
                    } else {
                        wceVar3.F0(1753033974);
                        oo3.i(l61Var2, null, phw.d(l7lVar, 1.0f), ofj.g, wceVar3, 25008);
                        wceVar3.w(false);
                    }
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }
}
