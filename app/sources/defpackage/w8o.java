package defpackage;

import com.qazaqtour.qazaqtour.ui.settings.advanced.opensource.OpenSourceAttributionFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w8o implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ OpenSourceAttributionFragment c;

    public /* synthetic */ w8o(OpenSourceAttributionFragment openSourceAttributionFragment) {
        this.c = openSourceAttributionFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        OpenSourceAttributionFragment openSourceAttributionFragment = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    dol dolVarP = ghj.P(new vwl[0], wceVar);
                    boolean zJ = wceVar.j(openSourceAttributionFragment) | wceVar.j(dolVarP);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new c64(openSourceAttributionFragment, dolVarP, b2);
                        wceVar.R0(objO0);
                    }
                    p45.i(dolVarP, "Disambiguation", null, null, null, null, null, null, (Function1) objO0, wceVar, 0, 1020);
                    boolean zJ2 = wceVar.j(openSourceAttributionFragment) | wceVar.j(dolVarP);
                    Object objO1 = wceVar.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new rhm(openSourceAttributionFragment, dolVarP, null, (byte) 17);
                        wceVar.R0(objO1);
                    }
                    isg.k(wceVar, dolVarP, (Function2) objO1);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                openSourceAttributionFragment.Content((rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ w8o(OpenSourceAttributionFragment openSourceAttributionFragment, int i) {
        this.c = openSourceAttributionFragment;
    }
}
