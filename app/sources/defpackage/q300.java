package defpackage;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q300 extends p2e {
    public final boolean a;

    public q300(boolean z) {
        this.a = z;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) fragment;
        trailDetailsFragment.getClass();
        if (this.a) {
            trailDetailsFragment.T0(UpsellTrigger.Behavioral.DrivingDirectionsTapped);
            return;
        }
        Context context = trailDetailsFragment.getContext();
        if (context == null) {
            return;
        }
        trailDetailsFragment.k0(new mdw(trailDetailsFragment, (uj20) context, (byte) 26));
    }
}
