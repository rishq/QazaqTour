package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e4b implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;

    public /* synthetic */ e4b(String str, byte b) {
        this.b = b;
        this.c = str;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        String str = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    vlf vlfVar = vlf.u;
                    apy apyVar = new apy(str);
                    mx8 mx8Var = zfx.a;
                    vlfVar.I(apyVar, null, null, d29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    o7l o7lVarJ0 = ut3.J0(ut3.H0(phw.e(l7lVar, 1.0f), 16.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 16.0f, 7);
                    boolean zH = wceVar2.h(str);
                    Object objO0 = wceVar2.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new nln(str, (byte) 6);
                        wceVar2.R0(objO0);
                    }
                    p45.d(o7lVarJ0, null, null, null, null, null, false, null, (Function1) objO0, wceVar2, 6, 510);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    long jG = roy.g(12);
                    mx8 mx8Var2 = zfx.a;
                    wmy.b(this.c, szr.Q(phw.e(l7lVar, 1.0f), szr.L(wceVar3), true, false), l29.d.d(wceVar3), jG, null, gqd.c, 0L, 0L, 0, false, 0, 0, null, null, wceVar3, 3072, 384, 126896);
                } else {
                    wceVar3.w0();
                }
                break;
            case 3:
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    wmy.b(this.c, null, 0L, 0L, null, null, 0L, 0L, 0, false, 0, 0, null, null, wceVar4, 0, 0, 131070);
                } else {
                    wceVar4.w0();
                }
                break;
            default:
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    vlf.u.I(new apy(d6e.B("No DenaliComponentDemo registered for id \"", str, "\".")), null, null, null, null, 0, 0, null, null, null, wceVar5, 0, 0, 1022);
                } else {
                    wceVar5.w0();
                }
                break;
        }
        return Unit.a;
    }
}
