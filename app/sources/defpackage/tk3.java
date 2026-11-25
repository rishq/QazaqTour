package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tk3 implements sy0, xa0 {
    public final String a;

    public tk3(String str) {
        this.a = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "canvas or campaign name", linkedHashMapW);
        }
        gb0Var.b("braze in app message shown", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("BrazeInAppMessageShown : ", sjk.e(new Pair("campaign_or_canvas_id", null), new Pair("canvas_or_campaign_name", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tk3) && Intrinsics.f(this.a, ((tk3) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return d6e.B("BrazeInAppMessageShownEvent(campaign_or_canvas_id=null, canvas_or_campaign_name=", this.a, ")");
    }
}
