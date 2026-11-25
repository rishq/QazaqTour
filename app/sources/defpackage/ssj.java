package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ssj implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ y3e c;

    public /* synthetic */ ssj(y3e y3eVar, byte b) {
        this.b = b;
        this.c = y3eVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        y3e y3eVar = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                l5k l5kVar = (l5k) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                l5kVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((wce) rk5Var).h(l5kVar) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    y3eVar.invoke(l5kVar, wceVar, Integer.valueOf(iIntValue & 14));
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                npj npjVar = (npj) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                npjVar.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).h(npjVar) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    y3eVar.invoke(npjVar, wceVar2, Integer.valueOf(iIntValue2 & 14));
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                tfg tfgVar = (tfg) obj;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                tfgVar.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((wce) rk5Var3).h(tfgVar) ? 4 : 2;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    a3j.p(szr.K(-941346149, wceVar3, new zai(y3eVar, tfgVar, b2)), wceVar3, 6);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }
}
