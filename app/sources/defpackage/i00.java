package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localponent.ConfirmationDialogFragment;
import com.qazaqtour.invalid.localponent.ProgressDialogFragment;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsFragment;
import com.qazaqtour.feature.subscription.mgmt.ui.SubscriptionManagementResult;
import com.qazaqtour.growth.plus.upsell.ui.dialog.PurchaseErrorDialogFragment;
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
    public final /* synthetic */ QazaqTourSettingsFragment c;

    public /* synthetic */ i00(QazaqTourSettingsFragment qazaqtourSettingsFragment, byte b) {
        this.b = b;
        this.c = qazaqtourSettingsFragment;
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
        QazaqTourSettingsFragment qazaqtourSettingsFragment = this.c;
        switch (b) {
            case 0:
                ws10 ws10Var = (ws10) obj;
                ss4 ss4Var = QazaqTourSettingsFragment.J1;
                ws10Var.getClass();
                Iterator it = qazaqtourSettingsFragment.F.iterator();
                while (it.hasNext()) {
                    ((vzq) it.next()).c(ws10Var.t());
                }
                boolean zT = ws10Var.t();
                rt60 rt60Var = qazaqtourSettingsFragment.n;
                byte b3 = 17;
                if (zT) {
                    Preference preference = (Preference) rt60Var.getValue(qazaqtourSettingsFragment, QazaqTourSettingsFragment.K1[4]);
                    if (preference != null) {
                        preference.w(ws10Var.s());
                    }
                    j10 j10VarI0 = qazaqtourSettingsFragment.i0();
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
                    return ln1.f0(vbh.B(qazaqtourSettingsFragment.getLifecycle()), null, null, new e0(qazaqtourSettingsFragment, objArr == true ? 1 : 0, b3), 3);
                }
                dgh[] dghVarArr = QazaqTourSettingsFragment.K1;
                Preference preference2 = (Preference) rt60Var.getValue(qazaqtourSettingsFragment, dghVarArr[4]);
                if (preference2 != null) {
                    preference2.w(false);
                }
                Preference preference3 = (Preference) qazaqtourSettingsFragment.o.getValue(qazaqtourSettingsFragment, dghVarArr[5]);
                if (preference3 != null) {
                    preference3.w(false);
                }
                Preference preference4 = (Preference) qazaqtourSettingsFragment.z.getValue(qazaqtourSettingsFragment, dghVarArr[16]);
                if (preference4 != null) {
                    preference4.w(false);
                }
                Preference preference5 = (Preference) qazaqtourSettingsFragment.A.getValue(qazaqtourSettingsFragment, dghVarArr[17]);
                if (preference5 != null) {
                    preference5.w(false);
                }
                ListPreference listPreference = (ListPreference) qazaqtourSettingsFragment.w.getValue(qazaqtourSettingsFragment, dghVarArr[13]);
                if (listPreference != null) {
                    listPreference.w(false);
                }
                Preference preference6 = (Preference) qazaqtourSettingsFragment.E.getValue(qazaqtourSettingsFragment, dghVarArr[21]);
                if (preference6 != null) {
                    preference6.w(false);
                }
                Preference preferenceE0 = qazaqtourSettingsFragment.e0();
                if (preferenceE0 != null) {
                    preferenceE0.w(false);
                }
                return Unit.a;
            case 1:
                sqr sqrVar = (sqr) obj;
                ss4 ss4Var2 = QazaqTourSettingsFragment.J1;
                sqrVar.getClass();
                xpu xpuVar = qazaqtourSettingsFragment.D1;
                if (xpuVar == null) {
                    Intrinsics.l("showPurchaseErrorDialog");
                    throw null;
                }
                Context contextRequireContext = qazaqtourSettingsFragment.requireContext();
                contextRequireContext.getClass();
                y childFragmentManager = qazaqtourSettingsFragment.getChildFragmentManager();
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
                ss4 ss4Var3 = QazaqTourSettingsFragment.J1;
                y.e("QazaqTourSettingsFragment", "Total map download size: " + l);
                y childFragmentManager2 = qazaqtourSettingsFragment.getChildFragmentManager();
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
                        Resources resources = qazaqtourSettingsFragment.getResources();
                        Locale locale = Locale.getDefault();
                        locale.getClass();
                        string2 = resources.getString(R.string.size_in_gb, String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1)));
                    } else {
                        Resources resources2 = qazaqtourSettingsFragment.getResources();
                        Locale locale2 = Locale.getDefault();
                        locale2.getClass();
                        string2 = resources2.getString(R.string.size_in_mb, String.format(locale2, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)));
                    }
                    string2.getClass();
                    string = qazaqtourSettingsFragment.getString(R.string.delete_map_download_message_all_type_experiment, string2);
                    string.getClass();
                } else {
                    string = qazaqtourSettingsFragment.getString(R.string.delete_map_download_message_all_indeterimnate_type_experiment);
                    string.getClass();
                }
                ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
                sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", 6, confirmationDialogFragment);
                confirmationDialogFragment.g0(qazaqtourSettingsFragment.getString(R.string.delete_map_download_message_all_title_type_experiment));
                confirmationDialogFragment.c0(string);
                confirmationDialogFragment.f0(qazaqtourSettingsFragment.getString(R.string.delete_map_download_message_all_positive));
                String string3 = qazaqtourSettingsFragment.getString(R.string.delete_map_download_message_all_negative);
                string3.getClass();
                confirmationDialogFragment.d0(string3);
                confirmationDialogFragment.u = new xp30(qazaqtourSettingsFragment);
                confirmationDialogFragment.b0(qazaqtourSettingsFragment.getChildFragmentManager(), "ConfirmationDialogFragment");
                return Unit.a;
            case 3:
                ss4 ss4Var4 = QazaqTourSettingsFragment.J1;
                ((qn10) obj).getClass();
                qazaqtourSettingsFragment.p0();
                return Unit.a;
            case 4:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                aa9 aa9Var = qazaqtourSettingsFragment.Y;
                if (aa9Var != null) {
                    aa9.a(aa9Var, zBooleanValue);
                    return Unit.a;
                }
                Intrinsics.l("logOfflineNotificationShownUseCase");
                throw null;
            case 5:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                ss4 ss4Var5 = QazaqTourSettingsFragment.J1;
                czj czjVar = (czj) qazaqtourSettingsFragment.i0().c.d;
                czjVar.b.setValue(czjVar, czj.c[0], zBooleanValue2 ? "wifi" : "all");
                return Unit.a;
            case 6:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                ss4 ss4Var6 = QazaqTourSettingsFragment.J1;
                qazaqtourSettingsFragment.i0().i.b(gsv.B(new elw(zBooleanValue3)));
                ln1.f0(a930.G(qazaqtourSettingsFragment.i0()), null, null, new a10((Object) qazaqtourSettingsFragment, zBooleanValue3, (Continuation) (objArr2 == true ? 1 : 0), b2), 3);
                return Unit.a;
            default:
                SubscriptionManagementResult subscriptionManagementResult = (SubscriptionManagementResult) obj;
                ss4 ss4Var7 = QazaqTourSettingsFragment.J1;
                subscriptionManagementResult.getClass();
                if (!subscriptionManagementResult.equals(SubscriptionManagementResult.None.b)) {
                    if (!subscriptionManagementResult.equals(SubscriptionManagementResult.DismissedOnLoadFailure.b)) {
                        k530.a();
                        return null;
                    }
                    nvd nvdVarC0 = qazaqtourSettingsFragment.c0();
                    if (nvdVarC0 != null && (composeView = nvdVarC0.s) != null) {
                        composeView.setVisibility(0);
                        composeView.setContent(new gh5(true, -827014966, new g00(qazaqtourSettingsFragment, (byte) 2)));
                    }
                }
                qazaqtourSettingsFragment.p0();
                return Unit.a;
        }
    }
}
