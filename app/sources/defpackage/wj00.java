package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wj00 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ yj00 c;

    public /* synthetic */ wj00(yj00 yj00Var, byte b) {
        this.b = b;
        this.c = yj00Var;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        yj00 yj00Var = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((u3w) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    isi.j(yj00Var, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    d8j.w(yj00Var.a, phw.e(l7l.b, 1.0f), szr.K(1788678031, wceVar2, new wj00(yj00Var, (byte) 2)), wceVar2, 432);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((u3w) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    isi.j(yj00Var, wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }
}
