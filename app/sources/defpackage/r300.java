package defpackage;

import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import com.qazaqtour.review.flow.ui.ReviewFlowConfig;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r300 extends p2e {
    public static final r300 a = new r300();

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        ComposeView composeView;
        TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) fragment;
        trailDetailsFragment.getClass();
        ReviewFlowConfig reviewFlowConfig = new ReviewFlowConfig(0L, trailDetailsFragment.v0(), true, false, qr0.TrailDetails, mr0.TrailDetailsPage, 0, false);
        q activity = trailDetailsFragment.getActivity();
        if (activity == null || (composeView = (ComposeView) activity.findViewById(R.id.bottomSheetContainer)) == null) {
            return;
        }
        ((p9b) trailDetailsFragment.s0()).w(true);
        composeView.setContent(new gh5(true, 147446304, new kjy(trailDetailsFragment, reviewFlowConfig, (byte) 8)));
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof r300);
    }

    public final int hashCode() {
        return -1175803708;
    }

    public final String toString() {
        return "ReviewTrailReviewFlow";
    }
}
