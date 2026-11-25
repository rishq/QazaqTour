package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gum implements sy0, xa0 {
    public final on0 a;

    public gum(on0 on0Var) {
        on0Var.getClass();
        this.a = on0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("destination view", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("navigator watch cue sheet button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorWatchCueSheetButtonTapped : ", rjk.b(new Pair("destination_view", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gum) && this.a == ((gum) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NavigatorWatchCueSheetButtonTappedEvent(destination_view=" + this.a + ")";
    }
}
