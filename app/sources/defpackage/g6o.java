package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import com.qazaqtour.qazaqtour.ui.list.createactivity.CreateListFragment;
import com.qazaqtour.qazaqtour.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import com.qazaqtour.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g6o implements d610 {
    public final PrivacyPreferenceType a;
    public final Long b;
    public final a c;
    public final boolean d;

    public g6o(PrivacyPreferenceType privacyPreferenceType, Long l, a aVar, boolean z) {
        this.a = privacyPreferenceType;
        this.b = l;
        this.c = aVar;
        this.d = z;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        CreateListFragment createListFragment = (CreateListFragment) fragment;
        createListFragment.getClass();
        PrivacyPreferenceType privacyPreferenceType = this.a;
        if (privacyPreferenceType instanceof PrivacyPreferenceType.List) {
            ((PrivacyPreferenceType.List) privacyPreferenceType).getLocalId();
        }
        q qVarRequireActivity = createListFragment.requireActivity();
        qVarRequireActivity.getClass();
        y childFragmentManager = createListFragment.getChildFragmentManager();
        childFragmentManager.getClass();
        if (qVarRequireActivity.isFinishing() || qVarRequireActivity.isDestroyed() || childFragmentManager.F("PrivacyPreferenceChooserBottomSheetFragment") != null) {
            return;
        }
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
        us5 us5Var = PrivacyPreferenceChooserBottomSheetFragment.w;
        PrivacyPreferenceChooserConfiguration.List list = new PrivacyPreferenceChooserConfiguration.List(privacyPreferenceType, this.c, this.b, t7r.Apply, this.d);
        us5Var.getClass();
        aVar.j(0, us5.i(list), "PrivacyPreferenceChooserBottomSheetFragment", 1);
        aVar.h(true, true);
    }
}
