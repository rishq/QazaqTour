package defpackage;

import android.content.Context;
import android.widget.ProgressBar;
import androidx.compose.ui.platform.ComposeView;
import androidx.preference.Preference;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.settings.AllTrailsSettingsFragment;
import com.alltrails.feature.subscription.mgmt.ui.SubscriptionManagementActivity;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u00 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ AllTrailsSettingsFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u00(byte b, AllTrailsSettingsFragment allTrailsSettingsFragment, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = allTrailsSettingsFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        AllTrailsSettingsFragment allTrailsSettingsFragment = this.j;
        switch (b) {
            case 0:
                u00 u00Var = new u00((byte) 0, allTrailsSettingsFragment, continuation);
                u00Var.i = obj;
                return u00Var;
            case 1:
                u00 u00Var2 = new u00((byte) 1, allTrailsSettingsFragment, continuation);
                u00Var2.i = obj;
                return u00Var2;
            case 2:
                u00 u00Var3 = new u00((byte) 2, allTrailsSettingsFragment, continuation);
                u00Var3.i = obj;
                return u00Var3;
            case 3:
                u00 u00Var4 = new u00((byte) 3, allTrailsSettingsFragment, continuation);
                u00Var4.i = obj;
                return u00Var4;
            case 4:
                u00 u00Var5 = new u00((byte) 4, allTrailsSettingsFragment, continuation);
                u00Var5.i = obj;
                return u00Var5;
            default:
                u00 u00Var6 = new u00((byte) 5, allTrailsSettingsFragment, continuation);
                u00Var6.i = obj;
                return u00Var6;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((u00) create(obj, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        String string;
        ComposeView composeView;
        ProgressBar progressBar;
        ProgressBar progressBar2;
        byte b = this.h;
        String str = null;
        boolean z = false;
        byte b2 = 1;
        AllTrailsSettingsFragment allTrailsSettingsFragment = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Boolean bool = ((zm9) obj2).a;
                if (Intrinsics.f(bool, Boolean.TRUE)) {
                    string = allTrailsSettingsFragment.getString(R.string.preference_network_wifi_only_label);
                } else if (Intrinsics.f(bool, Boolean.FALSE)) {
                    string = allTrailsSettingsFragment.getString(R.string.preference_network_wifi_and_mobile_label);
                } else {
                    if (bool != null) {
                        k530.a();
                        return null;
                    }
                    string = "";
                }
                string.getClass();
                ss4 ss4Var = AllTrailsSettingsFragment.J1;
                Preference preference = (Preference) allTrailsSettingsFragment.y.getValue(allTrailsSettingsFragment, AllTrailsSettingsFragment.K1[15]);
                if (preference != null) {
                    preference.v(string);
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                String string2 = (String) obj2;
                ss4 ss4Var2 = AllTrailsSettingsFragment.J1;
                Preference preferenceE0 = allTrailsSettingsFragment.e0();
                if (preferenceE0 != null) {
                    if (string2 != null) {
                        s9 s9Var = allTrailsSettingsFragment.T;
                        if (s9Var == null) {
                            Intrinsics.l("withCurrentUser");
                            throw null;
                        }
                        ws10 ws10Var = s9Var.a.k;
                        ws10Var.getClass();
                        if (ws10Var.t()) {
                            z = true;
                        }
                    }
                    preferenceE0.w(z);
                }
                Preference preferenceE1 = allTrailsSettingsFragment.e0();
                if (preferenceE1 != null) {
                    if (string2 != null) {
                        if (string2.length() == 0) {
                            string2 = allTrailsSettingsFragment.getString(R.string.settings_phone_number_not_set);
                            string2.getClass();
                        }
                        str = string2;
                    }
                    preferenceE1.v(str);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Pair pair = (Pair) obj2;
                boolean zBooleanValue = ((Boolean) pair.b).booleanValue();
                boolean zBooleanValue2 = ((Boolean) pair.c).booleanValue();
                ss4 ss4Var3 = AllTrailsSettingsFragment.J1;
                allTrailsSettingsFragment.W(zBooleanValue, zBooleanValue2);
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                h10 h10Var = (h10) obj2;
                if (h10Var != null) {
                    if (h10Var instanceof d10) {
                        ss4 ss4Var4 = AllTrailsSettingsFragment.J1;
                        nvd nvdVarC0 = allTrailsSettingsFragment.c0();
                        if (nvdVarC0 != null && (progressBar2 = nvdVarC0.u) != null) {
                            progressBar2.setVisibility(0);
                        }
                    } else if (h10Var instanceof c10) {
                        ss4 ss4Var5 = AllTrailsSettingsFragment.J1;
                        nvd nvdVarC1 = allTrailsSettingsFragment.c0();
                        if (nvdVarC1 != null && (progressBar = nvdVarC1.u) != null) {
                            progressBar.setVisibility(8);
                        }
                    } else if (h10Var instanceof f10) {
                        boolean z2 = ((f10) h10Var).a;
                        ss4 ss4Var6 = AllTrailsSettingsFragment.J1;
                        allTrailsSettingsFragment.b0().b(new vuv(qs0.ManageSubscription));
                        if (z2) {
                            yj yjVar = allTrailsSettingsFragment.H1;
                            jlx jlxVar = SubscriptionManagementActivity.d;
                            Context contextRequireContext = allTrailsSettingsFragment.requireContext();
                            contextRequireContext.getClass();
                            yjVar.a(jlx.a(contextRequireContext, new igx(null)), null);
                        } else {
                            rx rxVar = new rx(allTrailsSettingsFragment.requireContext());
                            rxVar.i(R.string.settings_dialog_subscription_title);
                            rxVar.d(R.string.settings_dialog_subscription_message);
                            rxVar.setPositiveButton(R.string.got_it, new n00((byte) 0)).j();
                        }
                    } else if (h10Var instanceof g10) {
                        allTrailsSettingsFragment.b0().b(new vuv(qs0.PaymentMethod));
                        jlx jlxVar2 = SubscriptionManagementActivity.d;
                        Context contextRequireContext2 = allTrailsSettingsFragment.requireContext();
                        contextRequireContext2.getClass();
                        allTrailsSettingsFragment.startActivity(jlx.a(contextRequireContext2, qgx.INSTANCE));
                    } else if (h10Var instanceof e10) {
                        ss4 ss4Var7 = AllTrailsSettingsFragment.J1;
                        nvd nvdVarC2 = allTrailsSettingsFragment.c0();
                        if (nvdVarC2 != null && (composeView = nvdVarC2.s) != null) {
                            composeView.setVisibility(0);
                            composeView.setContent(new gh5(true, -1134627471, new g00(allTrailsSettingsFragment, b2)));
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                rt60 rt60Var = allTrailsSettingsFragment.D;
                if (zBooleanValue3) {
                    ss4 ss4Var8 = AllTrailsSettingsFragment.J1;
                    dgh[] dghVarArr = AllTrailsSettingsFragment.K1;
                    Preference preference2 = (Preference) rt60Var.getValue(allTrailsSettingsFragment, dghVarArr[20]);
                    if (preference2 != null) {
                        preference2.w(true);
                    }
                    Preference preference3 = (Preference) rt60Var.getValue(allTrailsSettingsFragment, dghVarArr[20]);
                    if (preference3 != null) {
                        preference3.g = new z340(allTrailsSettingsFragment, (byte) 4);
                    }
                } else {
                    ss4 ss4Var9 = AllTrailsSettingsFragment.J1;
                    Preference preference4 = (Preference) rt60Var.getValue(allTrailsSettingsFragment, AllTrailsSettingsFragment.K1[20]);
                    if (preference4 != null) {
                        preference4.w(false);
                    }
                }
                return Unit.a;
            default:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                ss4 ss4Var10 = AllTrailsSettingsFragment.J1;
                Preference preference5 = (Preference) allTrailsSettingsFragment.r.getValue(allTrailsSettingsFragment, AllTrailsSettingsFragment.K1[8]);
                if (preference5 != null) {
                    preference5.w(zBooleanValue4);
                }
                return Unit.a;
        }
    }
}
