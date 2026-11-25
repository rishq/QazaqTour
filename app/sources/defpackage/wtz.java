package defpackage;

import android.os.Bundle;
import com.qazaqtour.qazaqtour.ui.explore.b;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wtz {
    public static Bundle a(long j, plz plzVar, boolean z, String str) {
        Bundle bundle = new Bundle();
        bundle.putLong("KEY_TRAIL_REMOTE_ID", j);
        bundle.putParcelable("TRAIL_ACTION", plzVar != null ? b.b(plzVar) : null);
        bundle.putBoolean("SHOW_CLOSE_NAV_ICON", z);
        bundle.putString("TOOLTIP_ID", str);
        return bundle;
    }

    public static TrailDetailsFragment b(long j, plz plzVar, boolean z, String str) {
        TrailDetailsFragment trailDetailsFragment = new TrailDetailsFragment();
        TrailDetailsFragment.A2.getClass();
        trailDetailsFragment.setArguments(a(j, plzVar, z, str));
        return trailDetailsFragment;
    }
}
