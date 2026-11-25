package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zxs implements sy0, xa0 {
    public final ko0 a;

    public zxs(ko0 ko0Var) {
        this.a = ko0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ko0 ko0Var = this.a;
        if (ko0Var != null) {
            linkedHashMapW.put("screen", new sz0(ko0Var.getAnalyticsValue()));
        }
        gb0Var.b("remind me dialog shown", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("RemindMeDialogShown : ", rjk.b(new Pair("screen", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zxs) && this.a == ((zxs) obj).a;
    }

    public final int hashCode() {
        ko0 ko0Var = this.a;
        if (ko0Var == null) {
            return 0;
        }
        return ko0Var.hashCode();
    }

    public final String toString() {
        return "RemindMeDialogShownEvent(screen=" + this.a + ")";
    }
}
