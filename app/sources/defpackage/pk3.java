package defpackage;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pk3 implements sy0, xa0 {
    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        gb0Var.b("braze in app message button clicked", u.w(gb0Var));
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("BrazeInAppMessageButtonClicked : ", sjk.e(new Pair("campaign_or_canvas_id", null), new Pair("canvas_or_campaign_name", null)));
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof pk3);
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        return "BrazeInAppMessageButtonClickedEvent(campaign_or_canvas_id=null, canvas_or_campaign_name=null)";
    }
}
