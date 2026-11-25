package defpackage;

import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v6o implements hd6 {
    public final baw a;
    public final UpsellTrigger.Feature.Paywall b;

    public v6o(baw bawVar, UpsellTrigger.Feature.Paywall paywall) {
        bawVar.getClass();
        this.a = bawVar;
        this.b = paywall;
    }

    @Override // defpackage.hd6
    public final void a(ContentListFragment contentListFragment) {
        q activity = contentListFragment.getActivity();
        if (activity != null) {
            ((car) this.a).c(activity, this.b, contentListFragment.I);
        }
    }
}
