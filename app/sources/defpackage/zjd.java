package defpackage;

import com.qazaqtour.qazaqtour.ui.trail.flyovers.ui.FlyoverFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zjd implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ FlyoverFragment c;

    public /* synthetic */ zjd(FlyoverFragment flyoverFragment, byte b) {
        this.b = b;
        this.c = flyoverFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        FlyoverFragment flyoverFragment = this.c;
        switch (b) {
            case 0:
                qn10 qn10Var = (qn10) obj;
                qn10Var.getClass();
                if (qn10Var instanceof ln10) {
                    flyoverFragment.a0();
                }
                break;
            default:
                ((c4o) obj).getClass();
                flyoverFragment.e0(ulz.OnBackPressed);
                break;
        }
        return Unit.a;
    }
}
