package defpackage;

import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t300 extends p2e {
    public final long a;

    public t300(long j) {
        this.a = j;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) fragment;
        trailDetailsFragment.getClass();
        trailDetailsFragment.P0(new xoz(this.a));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t300) && v30.b(this.a, ((t300) obj).a);
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.B("ShowFilterReviewsScreen(trailRemoteId=", v30.d(this.a), ")");
    }
}
