package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import com.qazaqtour.qazaqtour.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import com.qazaqtour.qazaqtour.ui.settings.privacy.settings.PrivacySettingsFragment;
import com.qazaqtour.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i9r extends k9r {
    public final PrivacyPreferenceType a;
    public final a b;

    public i9r(PrivacyPreferenceType privacyPreferenceType, a aVar) {
        this.a = privacyPreferenceType;
        this.b = aVar;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        PrivacySettingsFragment privacySettingsFragment = (PrivacySettingsFragment) fragment;
        privacySettingsFragment.getClass();
        q qVarRequireActivity = privacySettingsFragment.requireActivity();
        qVarRequireActivity.getClass();
        y childFragmentManager = privacySettingsFragment.getChildFragmentManager();
        childFragmentManager.getClass();
        if (qVarRequireActivity.isFinishing() || qVarRequireActivity.isDestroyed() || childFragmentManager.F("PrivacyPreferenceChooserBottomSheetFragment") != null) {
            return;
        }
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
        us5 us5Var = PrivacyPreferenceChooserBottomSheetFragment.w;
        PrivacyPreferenceChooserConfiguration.Default r2 = new PrivacyPreferenceChooserConfiguration.Default(this.a, this.b, null);
        us5Var.getClass();
        aVar.j(0, us5.i(r2), "PrivacyPreferenceChooserBottomSheetFragment", 1);
        aVar.h(true, true);
    }
}
