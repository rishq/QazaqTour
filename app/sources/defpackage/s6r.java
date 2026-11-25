package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s6r extends w6r {
    public static final s6r a = new s6r();

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        PrivacyPreferenceChooserBottomSheetFragment privacyPreferenceChooserBottomSheetFragment = (PrivacyPreferenceChooserBottomSheetFragment) fragment;
        privacyPreferenceChooserBottomSheetFragment.getClass();
        Bundle bundle = Bundle.EMPTY;
        bundle.getClass();
        j62.S(bundle, privacyPreferenceChooserBottomSheetFragment, "privacy_preference_request");
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof s6r);
    }

    public final int hashCode() {
        return 861198158;
    }

    public final String toString() {
        return "OnChooserCancelledEvent";
    }
}
