package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class imw implements sy0, xa0 {
    public final boolean a;

    public imw(boolean z) {
        this.a = z;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is enabled", new gc0(this.a));
        gb0Var.b("smart download settings toggled", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SmartDownloadSettingsToggled : ", rjk.b(new Pair("is_enabled", Boolean.valueOf(this.a))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof imw) && this.a == ((imw) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return rr4.n("SmartDownloadSettingsToggledEvent(is_enabled=", ")", this.a);
    }
}
