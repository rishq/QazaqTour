package defpackage;

import androidx.fragment.app.q;
import com.qazaqtour.navigator.ui.changeroute.ChangeRouteFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fg4 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ChangeRouteFragment c;

    public /* synthetic */ fg4(ChangeRouteFragment changeRouteFragment, byte b) {
        this.b = b;
        this.c = changeRouteFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        h4o onBackPressedDispatcher;
        byte b = this.b;
        ChangeRouteFragment changeRouteFragment = this.c;
        switch (b) {
            case 0:
                el20 el20Var = changeRouteFragment.b;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 1:
                el20 el20Var2 = changeRouteFragment.b;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 2:
                q activity = changeRouteFragment.getActivity();
                if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                    onBackPressedDispatcher.c();
                }
                return Unit.a;
            default:
                ((zum) changeRouteFragment.e.getValue()).D6(null);
                lg4 lg4VarT = changeRouteFragment.T();
                ((pcz) lg4VarT.e).b();
                ln1.f0(a930.G(lg4VarT), null, null, new gw(lg4VarT, null, (byte) 14), 3);
                return Unit.a;
        }
    }
}
