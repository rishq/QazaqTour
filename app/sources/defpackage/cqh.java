package defpackage;

import com.qazaqtour.qazaqtour.ui.sharing.ShareActivity;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cqh implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ w5x c;

    public /* synthetic */ cqh(w5x w5xVar, byte b) {
        this.b = b;
        this.c = w5xVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        w5x w5xVar = this.c;
        switch (b) {
            case 0:
                y05 y05Var = (y05) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                y05Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((wce) rk5Var).h(y05Var) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    z0v.r(((fqh) w5xVar.getValue()).b, y05Var.b(1.0f, l7l.b, true), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                int iIntValue2 = ((Integer) obj).intValue();
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                int i = ShareActivity.I;
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((wce) rk5Var2).f(iIntValue2) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    ta20.c((jf4) ((nf4) w5xVar.getValue()).a.b.get(iIntValue2), null, wceVar2, 8);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                int iIntValue4 = ((Integer) obj).intValue();
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                int i2 = ShareActivity.I;
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ((wce) rk5Var3).f(iIntValue4) ? 4 : 2;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    shj.z((e1x) ((u1x) w5xVar.getValue()).a.b.get(iIntValue4), null, wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }
}
