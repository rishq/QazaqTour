package defpackage;

import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p300 extends p2e {
    public final Uri a;

    public p300(Uri uri) {
        this.a = uri;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) fragment;
        trailDetailsFragment.getClass();
        trailDetailsFragment.startActivity(new Intent("android.intent.action.VIEW", this.a));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p300) && this.a.equals(((p300) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NavigateToUri(uri=" + this.a + ")";
    }
}
