package defpackage;

import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v6r extends w6r {
    public static final v6r a = new v6r();

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        PrivacyPreferenceChooserBottomSheetFragment privacyPreferenceChooserBottomSheetFragment = (PrivacyPreferenceChooserBottomSheetFragment) fragment;
        privacyPreferenceChooserBottomSheetFragment.getClass();
        ln1.f0(nn1.H(privacyPreferenceChooserBottomSheetFragment), null, null, new bio((Object) privacyPreferenceChooserBottomSheetFragment, (Continuation) null, (byte) 12), 3);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof v6r);
    }

    public final int hashCode() {
        return 456660867;
    }

    public final String toString() {
        return "ShowSaveErrorEvent";
    }
}
