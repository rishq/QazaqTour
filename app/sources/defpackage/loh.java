package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class loh implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ooh c;
    public final /* synthetic */ aoh d;

    public /* synthetic */ loh(ooh oohVar, aoh aohVar, byte b) {
        this.b = b;
        this.c = oohVar;
        this.d = aohVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        final aoh aohVar = this.d;
        final ooh oohVar = this.c;
        final byte b2 = 1;
        switch (b) {
            case 0:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                tfg tfgVar = oohVar.a;
                m0iVar.f(tfgVar.b.size(), null, new sk(tfgVar, (byte) 17), new gh5(true, 802480018, new fe8(tfgVar, oohVar, aohVar, (byte) 4)));
                break;
            default:
                xr xrVar = (xr) obj;
                xrVar.getClass();
                final byte b3 = 0;
                xr.c(xrVar, new m9v(0.5f), new gh5(true, 767939427, new Function2() { // from class: qoh
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        byte b4 = b3;
                        aoh aohVar2 = aohVar;
                        ooh oohVar2 = oohVar;
                        rk5 rk5Var = (rk5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        switch (b4) {
                            case 0:
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    yqk.k(oohVar2, aohVar2, null, wceVar, 0);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            default:
                                wce wceVar2 = (wce) rk5Var;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    yqk.j(oohVar2, aohVar2, null, wceVar2, 0);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), 14);
                xr.b(xrVar, k9v.a, new gh5(true, -963440263, new Function2() { // from class: qoh
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        byte b4 = b2;
                        aoh aohVar2 = aohVar;
                        ooh oohVar2 = oohVar;
                        rk5 rk5Var = (rk5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        switch (b4) {
                            case 0:
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    yqk.k(oohVar2, aohVar2, null, wceVar, 0);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            default:
                                wce wceVar2 = (wce) rk5Var;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    yqk.j(oohVar2, aohVar2, null, wceVar2, 0);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), 2);
                break;
        }
        return Unit.a;
    }
}
