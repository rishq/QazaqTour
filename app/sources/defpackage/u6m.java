package defpackage;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u6m implements sy0, xa0 {
    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        gb0Var.b("navigator bottom sheet finish tapped", u.w(gb0Var));
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorBottomSheetFinishTapped : ", sjk.e(new Pair("navigator_controls_location", null), new Pair("trail_id", null)));
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof u6m);
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        return "NavigatorBottomSheetFinishTappedEvent(navigator_controls_location=null, trail_id=null)";
    }
}
