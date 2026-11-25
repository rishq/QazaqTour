package defpackage;

import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import com.qazaqtour.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u6r extends w6r {
    public static final u6r a = new u6r();

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        PrivacyPreferenceChooserBottomSheetFragment privacyPreferenceChooserBottomSheetFragment = (PrivacyPreferenceChooserBottomSheetFragment) fragment;
        privacyPreferenceChooserBottomSheetFragment.getClass();
        z6r z6rVarD0 = privacyPreferenceChooserBottomSheetFragment.d0();
        xvh xvhVar = privacyPreferenceChooserBottomSheetFragment.t;
        Long d = ((PrivacyPreferenceChooserConfiguration) xvhVar.getValue()).getD();
        t7r e = ((PrivacyPreferenceChooserConfiguration) xvhVar.getValue()).getE();
        e.getClass();
        ln1.f0(a930.G(z6rVarD0), null, null, new gmq((Object) z6rVarD0, (Object) e, (Object) d, (Continuation) null, (byte) 3), 3);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof u6r);
    }

    public final int hashCode() {
        return 1470037286;
    }

    public final String toString() {
        return "OnSaveClickedEvent";
    }
}
