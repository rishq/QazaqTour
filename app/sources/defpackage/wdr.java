package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wdr implements sy0, xa0 {
    public final Boolean a;
    public final Boolean b;

    public wdr(Boolean bool, Boolean bool2) {
        this.a = bool;
        this.b = bool2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is cropped", new gc0(this.a.booleanValue()));
        linkedHashMapW.put("is replaced", new gc0(this.b.booleanValue()));
        gb0Var.b("profile photo updated", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ProfilePhotoUpdated : ", sjk.e(new Pair("is_cropped", this.a), new Pair("is_replaced", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wdr)) {
            return false;
        }
        wdr wdrVar = (wdr) obj;
        return this.a.equals(wdrVar.a) && this.b.equals(wdrVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ProfilePhotoUpdatedEvent(is_cropped=" + this.a + ", is_replaced=" + this.b + ")";
    }
}
