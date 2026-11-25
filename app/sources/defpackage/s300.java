package defpackage;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import com.alltrails.alltrails.ui.trail.recordings.RecordingExtendedListActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s300 extends p2e {
    public static final s300 a = new s300();

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) fragment;
        trailDetailsFragment.getClass();
        int i = RecordingExtendedListActivity.q;
        Context contextRequireContext = trailDetailsFragment.requireContext();
        contextRequireContext.getClass();
        long jV0 = trailDetailsFragment.v0();
        ezz ezzVar = ezz.TrailDetailsSeeAllActivities;
        ezzVar.getClass();
        Intent intent = new Intent(contextRequireContext, (Class<?>) RecordingExtendedListActivity.class);
        intent.putExtra("trail_remote_id_key", jV0);
        intent.putExtra("NAVIGATION_SOURCE_KEY", ezzVar);
        trailDetailsFragment.startActivity(intent);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof s300);
    }

    public final int hashCode() {
        return 1311220954;
    }

    public final String toString() {
        return "ShowActivities";
    }
}
