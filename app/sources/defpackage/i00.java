package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.component.ConfirmationDialogFragment;
import com.alltrails.alltrails.component.ProgressDialogFragment;
import com.alltrails.alltrails.ui.settings.AllTrailsSettingsFragment;
import com.alltrails.feature.subscription.mgmt.ui.SubscriptionManagementResult;
import com.alltrails.growth.plus.upsell.ui.dialog.PurchaseErrorDialogFragment;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i00 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ AllTrailsSettingsFragment c;

    public /* synthetic */ i00(AllTrailsSettingsFragment allTrailsSettingsFragment, byte b) {
        this.b = b;
        this.c = allTrailsSettingsFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strF;
        String string;
        String string2;
        ComposeView composeView;
        byte b = this.b;
        byte b2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        AllTrailsSettingsFragment allTrailsSettingsFragment = this.c;
        switch (b) {
            case 0:
                ws10 ws10Var = (ws10) obj;
                ss4 ss4Var = AllTrailsSettingsFragment.J1;
                ws10Var.getClass();
                Iterator it = allTrailsSettingsFragment.F.iterator();
                while (it.hasNext()) {
                    ((vzq) it.next()).c(ws10Var.t());
                }
                boolean zT = ws10Var.t();
                rt60 rt60Var = allTrailsSettingsFragment.n;
                byte b3 = 17;
                if (zT) {
                    Preference preference = (Preference) rt60Var.getValue(allTrailsSettingsFragment, AllTrailsSettingsFragment.K1[4]);
                    if (preference != null) {
                        preference.w(ws10Var.s());
                    }
                    j10 j10VarI0 = allTrailsSettingsFragment.i0();
                    e6x e6xVar = j10VarI0.v;
                    ws10 ws10Var2 = j10VarI0.l.a.k;
                    ws10Var2.getClass();
                    if (ws10Var2.t()) {
                        strF = ws10Var2.f();
                        if (strF == null) {
                            strF = "";
                        }
                    } else {
                        strF = null;
                    }
                    e6xVar.l(strF);
                    return ln1.f0(vbh.B(allTrailsSettingsFragment.getLifecycle()), null, null, new e0(allTrailsSettingsFragment, objArr == true ? 1 : 0, b3), 3);
                }
                dgh[] dghVarArr = AllTrailsSettingsFragment.K1;
                Preference preference2 = (Preference) rt60Var.getValue(allTrailsSettingsFragment, dghVarArr[4]);
                if (preference2 != null) {
                    preference2.w(false);
                }
                Preference preference3 = (Preference) allTrailsSettingsFragment.o.getValue(allTrailsSettingsFragment, dghVarArr[5]);
                if (preference3 != null) {
                    preference3.w(false);
                }
                Preference preference4 = (Preference) allTrailsSettingsFragment.z.getValue(allTrailsSettingsFragment, dghVarArr[16]);
                if (preference4 != null) {
                    preference4.w(false);
                }
                Preference preference5 = (Preference) allTrailsSettingsFragment.A.getValue(allTrailsSettingsFragment, dghVarArr[17]);
                if (preference5 != null) {
                    preference5.w(false);
                }
                ListPreference listPreference = (ListPreference) allTrailsSettingsFragment.w.getValue(allTrailsSettingsFragment, dghVarArr[13]);
                if (listPreference != null) {
                    listPreference.w(false);
                }
                Preference preference6 = (Preference) allTrailsSettingsFragment.E.getValue(allTrailsSettingsFragment, dghVarArr[21]);
                if (preference6 != null) {
                    preference6.w(false);
                }
                Preference preferenceE0 = allTrailsSettingsFragment.e0();
                if (preferenceE0 != null) {
                    preferenceE0.w(false);
                }
                return Unit.a;
            case 1:
                sqr sqrVar = (sqr) obj;
                ss4 ss4Var2 = AllTrailsSettingsFragment.J1;
                sqrVar.getClass();
                xpu xpuVar = allTrailsSettingsFragment.D1;
                if (xpuVar == null) {
                    Intrinsics.l("showPurchaseErrorDialog");
                    throw null;
                }
                Context contextRequireContext = allTrailsSettingsFragment.requireContext();
                contextRequireContext.getClass();
                y childFragmentManager = allTrailsSettingsFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                if (!childFragmentManager.T()) {
                    ui10 ui10VarF = xpuVar.f(sqrVar, contextRequireContext);
                    PurchaseErrorDialogFragment purchaseErrorDialogFragment = new PurchaseErrorDialogFragment();
                    Bundle bundle = new Bundle();
                    t8h t8hVar = u8h.d;
                    try {
                        t8hVar.getClass();
                        bundle.putString("purchase_error_dialog_state_key", t8hVar.c(yi10.Companion.serializer(), ui10VarF));
                        break;
                    } catch (Exception unused) {
                    }
                    purchaseErrorDialogFragment.setArguments(bundle);
                    purchaseErrorDialogFragment.b0(childFragmentManager, "PurchaseErrorDialogFragment");
                }
                return Unit.a;
            case 2:
                Long l = (Long) obj;
                ss4 ss4Var3 = AllTrailsSettingsFragment.J1;
                y.e("AllTrailsSettingsFragment", "Total map download size: " + l);
                y childFragmentManager2 = allTrailsSettingsFragment.getChildFragmentManager();
                childFragmentManager2.getClass();
                Fragment fragmentF = childFragmentManager2.F("ProgressDialogFragment");
                ProgressDialogFragment progressDialogFragment = fragmentF instanceof ProgressDialogFragment ? (ProgressDialogFragment) fragmentF : null;
                if (progressDialogFragment != null) {
                    progressDialogFragment.U();
                }
                if (l != null) {
                    double d = new es3(l.longValue()).c().a;
                    double d2 = new es3(l.longValue()).b().a;
                    if (d > 1000.0d) {
                        Resources resources = allTrailsSettingsFragment.getResources();
                        Locale locale = Locale.getDefault();
                        locale.getClass();
                        string2 = resources.getString(R.string.size_in_gb, String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1)));
                    } else {
                        Resources resources2 = allTrailsSettingsFragment.getResources();
                        Locale locale2 = Locale.getDefault();
                        locale2.getClass();
                        string2 = resources2.getString(R.string.size_in_mb, String.format(locale2, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)));
                    }
                    string2.getClass();
                    string = allTrailsSettingsFragment.getString(R.string.delete_map_download_message_all_type_experiment, string2);
                    string.getClass();
                } else {
                    string = allTrailsSettingsFragment.getString(R.string.delete_map_download_message_all_indeterimnate_type_experiment);
                    string.getClass();
                }
                ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
                sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", 6, confirmationDialogFragment);
                confirmationDialogFragment.g0(allTrailsSettingsFragment.getString(R.string.delete_map_download_message_all_title_type_experiment));
                confirmationDialogFragment.c0(string);
                confirmationDialogFragment.f0(allTrailsSettingsFragment.getString(R.string.delete_map_download_message_all_positive));
                String string3 = allTrailsSettingsFragment.getString(R.string.delete_map_download_message_all_negative);
                string3.getClass();
                confirmationDialogFragment.d0(string3);
                confirmationDialogFragment.u = new xp30(allTrailsSettingsFragment);
                confirmationDialogFragment.b0(allTrailsSettingsFragment.getChildFragmentManager(), "ConfirmationDialogFragment");
                return Unit.a;
            case 3:
                ss4 ss4Var4 = AllTrailsSettingsFragment.J1;
                ((qn10) obj).getClass();
                allTrailsSettingsFragment.p0();
                return Unit.a;
            case 4:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                aa9 aa9Var = allTrailsSettingsFragment.Y;
                if (aa9Var != null) {
                    aa9.a(aa9Var, zBooleanValue);
                    return Unit.a;
                }
                Intrinsics.l("logOfflineNotificationShownUseCase");
                throw null;
            case 5:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                ss4 ss4Var5 = AllTrailsSettingsFragment.J1;
                czj czjVar = (czj) allTrailsSettingsFragment.i0().c.d;
                czjVar.b.setValue(czjVar, czj.c[0], zBooleanValue2 ? "wifi" : "all");
                return Unit.a;
            case 6:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                ss4 ss4Var6 = AllTrailsSettingsFragment.J1;
                allTrailsSettingsFragment.i0().i.b(gsv.B(new elw(zBooleanValue3)));
                ln1.f0(a930.G(allTrailsSettingsFragment.i0()), null, null, new a10((Object) allTrailsSettingsFragment, zBooleanValue3, (Continuation) (objArr2 == true ? 1 : 0), b2), 3);
                return Unit.a;
            default:
                SubscriptionManagementResult subscriptionManagementResult = (SubscriptionManagementResult) obj;
                ss4 ss4Var7 = AllTrailsSettingsFragment.J1;
                subscriptionManagementResult.getClass();
                if (!subscriptionManagementResult.equals(SubscriptionManagementResult.None.b)) {
                    if (!subscriptionManagementResult.equals(SubscriptionManagementResult.DismissedOnLoadFailure.b)) {
                        k530.a();
                        return null;
                    }
                    nvd nvdVarC0 = allTrailsSettingsFragment.c0();
                    if (nvdVarC0 != null && (composeView = nvdVarC0.s) != null) {
                        composeView.setVisibility(0);
                        composeView.setContent(new gh5(true, -827014966, new g00(allTrailsSettingsFragment, (byte) 2)));
                    }
                }
                allTrailsSettingsFragment.p0();
                return Unit.a;
        }
    }
}
