package defpackage;

import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.settings.AllTrailsSettingsFragment;
import com.alltrails.alltrails.ui.settings.advanced.AdvancedSettingsFragment;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeActivity;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j00 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ AllTrailsSettingsFragment c;

    public /* synthetic */ j00(AllTrailsSettingsFragment allTrailsSettingsFragment, byte b) {
        this.b = b;
        this.c = allTrailsSettingsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Continuation continuation = null;
        AllTrailsSettingsFragment allTrailsSettingsFragment = this.c;
        switch (b) {
            case 0:
                ss4 ss4Var = AllTrailsSettingsFragment.J1;
                q activity = allTrailsSettingsFragment.getActivity();
                if (activity != null) {
                    int i = PlusWelcomeActivity.c;
                    activity.startActivity(nv5.t(activity, null));
                }
                return Unit.a;
            case 1:
                ss4 ss4Var2 = AllTrailsSettingsFragment.J1;
                gow.n(allTrailsSettingsFragment.requireView(), R.string.cannot_send_email_no_application, -1).k();
                return Unit.a;
            case 2:
                ss4 ss4Var3 = AllTrailsSettingsFragment.J1;
                allTrailsSettingsFragment.b0().b(new vuv(qs0.Logout));
                j10 j10VarI0 = allTrailsSettingsFragment.i0();
                pcz pczVar = j10VarI0.e;
                pdz pdzVar = qdz.a;
                b9m b9mVar = b9m.NavigatorScreen;
                pczVar.getClass();
                b9mVar.getClass();
                ln1.f0(pczVar.k, null, null, new ybz(pczVar, b9mVar, continuation, (byte) 1), 3);
                j10VarI0.f.c().i();
                ln1.f0(a930.G(j10VarI0), j10VarI0.h, null, new e0(j10VarI0, continuation, (byte) 19), 2);
                return Unit.a;
            case 3:
                ss4 ss4Var4 = AllTrailsSettingsFragment.J1;
                allTrailsSettingsFragment.b0().b(new vuv(qs0.Advanced));
                allTrailsSettingsFragment.g0().d(new AdvancedSettingsFragment(), "AdvancedSettingsFragment");
                return Unit.a;
            case 4:
                el20 el20Var = allTrailsSettingsFragment.Q;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 5:
                ss4 ss4Var5 = AllTrailsSettingsFragment.J1;
                pyx pyxVar = allTrailsSettingsFragment.i0().q.b;
                p2y p2yVar = p2y.DebugDrawerSyncToolbox;
                i1y i1yVar = i1y.LIST;
                List listC = a.c(i1yVar);
                i1y.Companion.getClass();
                pyxVar.b(p2yVar, CollectionsKt.s0(listC, nuv.e(i1yVar, i1y.d)));
                return Unit.a;
            default:
                ss4 ss4Var6 = AllTrailsSettingsFragment.J1;
                allTrailsSettingsFragment.a0();
                return Unit.a;
        }
    }
}
