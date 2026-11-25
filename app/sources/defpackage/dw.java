package defpackage;

import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dw implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ List c;
    public final /* synthetic */ List d;

    public /* synthetic */ dw(List list, List list2, byte b) {
        this.b = b;
        this.c = list;
        this.d = list2;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        byte b = this.b;
        List list = this.d;
        List list2 = this.c;
        switch (b) {
            case 0:
                exh exhVar = (exh) obj;
                int iIntValue = ((Number) obj2).intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i = iIntValue2 | (((wce) rk5Var).h(exhVar) ? 4 : 2);
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(i & 1, (i & 147) != 146)) {
                    apy apyVar = (apy) list2.get(iIntValue);
                    wceVar.F0(-1142491643);
                    vlf.u.I(apyVar, null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
                    if (iIntValue != list.size() - 1) {
                        wceVar.F0(-1142402271);
                        jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-1142325391);
                        wceVar.w(false);
                    }
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                exh exhVar2 = (exh) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | (((wce) rk5Var2).h(exhVar2) ? 4 : 2);
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= ((wce) rk5Var2).f(iIntValue3) ? 32 : 16;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
                    f07 f07Var = (f07) list2.get(iIntValue3);
                    wceVar2.F0(-1482521919);
                    iym.g(f07Var, wceVar2, 0);
                    if (iIntValue3 < iz4.i(list)) {
                        wceVar2.F0(-1482453689);
                        doj.e(6, 0, wceVar2, phw.e(l7l.b, 1.0f));
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(-1482373926);
                        wceVar2.w(false);
                    }
                    wceVar2.w(false);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
