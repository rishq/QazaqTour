package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dbw implements sy0, xa0 {
    public final String a;
    public final ee0 b;

    public dbw(String str, ee0 ee0Var) {
        this.a = str;
        this.b = ee0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "feature id", linkedHashMapW);
        }
        linkedHashMapW.put("trigger", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("sign up screen shown", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SignUpScreenShown : ", sjk.e(new Pair("feature_id", this.a), new Pair("trigger", this.b), new Pair("upsell_trigger", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dbw)) {
            return false;
        }
        dbw dbwVar = (dbw) obj;
        return Intrinsics.f(this.a, dbwVar.a) && this.b == dbwVar.b;
    }

    public final int hashCode() {
        String str = this.a;
        return (this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
    }

    public final String toString() {
        return "SignUpScreenShownEvent(feature_id=" + this.a + ", trigger=" + this.b + ", upsell_trigger=null)";
    }
}
