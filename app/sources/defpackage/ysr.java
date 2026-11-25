package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ysr implements sy0, xa0 {
    public final gq0 a;

    public ysr(gq0 gq0Var) {
        gq0Var.getClass();
        this.a = gq0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("prompt location", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("push notification prompt", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("PushNotificationPrompt : ", rjk.b(new Pair("prompt_location", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ysr) && this.a == ((ysr) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PushNotificationPromptEvent(prompt_location=" + this.a + ")";
    }
}
