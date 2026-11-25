package defpackage;

import com.alltrails.alltrails.ui.navigator.NavigatorActivity;
import com.alltrails.alltrails.ui.navigator.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v1m implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ NavigatorActivity c;

    public /* synthetic */ v1m(NavigatorActivity navigatorActivity, byte b) {
        this.b = b;
        this.c = navigatorActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        NavigatorActivity navigatorActivity = this.c;
        switch (b) {
            case 0:
                qn10 qn10Var = (qn10) obj;
                int i = NavigatorActivity.K;
                qn10Var.getClass();
                Continuation continuation = null;
                tfj.i((tfj) navigatorActivity.w.getValue(), "NavigatorActivity", "Upsell result " + qn10Var, null, 12);
                a aVarH = navigatorActivity.H();
                aVarH.getClass();
                if (qn10Var instanceof pn10) {
                    ln1.f0(a930.G(aVarH), null, null, new ddm(aVarH, continuation, (byte) 3), 3);
                }
                break;
            case 1:
                qn10 qn10Var2 = (qn10) obj;
                int i2 = NavigatorActivity.K;
                qn10Var2.getClass();
                if (qn10Var2 instanceof ln10) {
                    navigatorActivity.H().B6(tyl.b);
                }
                break;
            default:
                g7 g7Var = navigatorActivity.G;
                int i3 = NavigatorActivity.K;
                ((c4o) obj).getClass();
                if (navigatorActivity.getSupportFragmentManager().K() > 1) {
                    navigatorActivity.getSupportFragmentManager().X();
                } else if (((bum) ((aum) g7Var.getValue()).M.b.getValue()).c instanceof fom) {
                    ((aum) g7Var.getValue()).R(hnm.b);
                } else {
                    navigatorActivity.H().B6(xyl.b);
                }
                break;
        }
        return Unit.a;
    }
}
