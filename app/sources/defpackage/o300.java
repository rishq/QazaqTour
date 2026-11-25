package defpackage;

import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o300 extends p2e {
    public static final o300 a = new o300();

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) fragment;
        trailDetailsFragment.getClass();
        nst nstVar = (nst) trailDetailsFragment.K1.getValue();
        Continuation continuation = null;
        ln1.f0(a930.G(nstVar), null, null, new uds(nstVar, trailDetailsFragment.v0(), continuation, (byte) 3), 3);
        w200 w200VarX0 = trailDetailsFragment.x0();
        ln1.f0(a930.G(w200VarX0), null, null, new ea(w200VarX0, continuation, (byte) 26), 3);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof o300);
    }

    public final int hashCode() {
        return -976802287;
    }

    public final String toString() {
        return "FetchReviews";
    }
}
