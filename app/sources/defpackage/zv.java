package defpackage;

import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.settings.advanced.AdvancedSettingsFragment;
import com.qazaqtour.qazaqtour.ui.settings.advanced.opensource.OpenSourceAttributionFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zv implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ AdvancedSettingsFragment c;

    public /* synthetic */ zv(AdvancedSettingsFragment advancedSettingsFragment, byte b) {
        this.b = b;
        this.c = advancedSettingsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Continuation continuation = null;
        byte b2 = 0;
        AdvancedSettingsFragment advancedSettingsFragment = this.c;
        switch (b) {
            case 0:
                advancedSettingsFragment.t.l(cw.NONE);
                return Unit.a;
            case 1:
                hz0 hz0Var = advancedSettingsFragment.r;
                if (hz0Var == null) {
                    Intrinsics.l("analyticsLogger");
                    throw null;
                }
                hz0Var.b(new vuv(qs0.OpenSourceAttribution));
                y parentFragmentManager = advancedSettingsFragment.getParentFragmentManager();
                parentFragmentManager.getClass();
                a aVar = new a(parentFragmentManager);
                aVar.n(R.id.full_screen_layout, new OpenSourceAttributionFragment(), null);
                aVar.d(null);
                aVar.g();
                return Unit.a;
            case 2:
                advancedSettingsFragment.f0().B6(jw.ResetTokenExchange);
                advancedSettingsFragment.g0("Successfully reset token exchange", false);
                return Unit.a;
            case 3:
                v92 v92Var = (v92) gn1.U(h.b, new ew(advancedSettingsFragment, continuation, b2));
                if (v92Var != null) {
                    if (v92Var instanceof u92) {
                        advancedSettingsFragment.g0("Successfully refreshed token", false);
                    } else if (v92Var instanceof t92) {
                        advancedSettingsFragment.g0("Failed to refresh token: " + ((t92) v92Var), true);
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 4:
                advancedSettingsFragment.f0().B6(jw.InvalidateLegacyToken);
                advancedSettingsFragment.g0("Triggered invalidation of legacy token", false);
                return Unit.a;
            case 5:
                advancedSettingsFragment.f0().B6(jw.ExchangeToken);
                advancedSettingsFragment.g0("Successfully exchanged token", false);
                return Unit.a;
            case 6:
                k930 k930Var = advancedSettingsFragment.l;
                if (k930Var == null) {
                    Intrinsics.l("authTokenHandler");
                    throw null;
                }
                m930 m930Var = (m930) k930Var.c;
                try {
                    ct10 ct10VarI = m930Var.i();
                    if (ct10VarI != null) {
                        bt10 bt10Var = (bt10) ct10VarI.u();
                        bt10Var.k();
                        ((ct10) bt10Var.c).O0(0L);
                        m930Var.n((ct10) bt10Var.i());
                    }
                    break;
                } catch (Exception e) {
                    y.b("UserDataManagerProto", "cannot performUpdateUserData", e);
                }
                advancedSettingsFragment.g0("Successfully expired token", false);
                return Unit.a;
            case 7:
                if (advancedSettingsFragment.getActivity() != null) {
                    advancedSettingsFragment.t.l(cw.IdentityService);
                }
                return Unit.a;
            case 8:
                advancedSettingsFragment.f0().B6(jw.InvalidateIdentityRefreshToken);
                advancedSettingsFragment.g0("Triggered invalidation of refresh token", false);
                return Unit.a;
            case 9:
                advancedSettingsFragment.f0().B6(jw.InvalidateIdentityToken);
                advancedSettingsFragment.g0("Triggered invalidation of identity token", false);
                return Unit.a;
            case 10:
                hz0 hz0Var2 = advancedSettingsFragment.r;
                if (hz0Var2 == null) {
                    Intrinsics.l("analyticsLogger");
                    throw null;
                }
                hz0Var2.b(new vuv(qs0.DeleteAccount));
                if (advancedSettingsFragment.getActivity() != null) {
                    advancedSettingsFragment.t.l(cw.DeleteAccount);
                }
                return Unit.a;
            case 11:
                advancedSettingsFragment.t.l(cw.NONE);
                return Unit.a;
            case 12:
                q activity = advancedSettingsFragment.getActivity();
                if (activity != null) {
                    vu8 vu8Var = advancedSettingsFragment.k;
                    if (vu8Var == null) {
                        Intrinsics.l("deleteAccountUseCase");
                        throw null;
                    }
                    ln1.f0(vu8Var.e, null, null, new tu8(vu8Var, activity, null), 3);
                } else {
                    y.c("AdvancedSettingsFragment", "Can't delete: Activity is null", true);
                }
                return Unit.a;
            default:
                advancedSettingsFragment.t.l(cw.NONE);
                return Unit.a;
        }
    }
}
