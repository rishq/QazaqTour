package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x7y implements sy0, xa0 {
    public final String a;
    public final ep0 b;

    public x7y(String str, ep0 ep0Var) {
        this.a = str;
        this.b = ep0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("activity id", new sz0(this.a));
        linkedHashMapW.put("pet photo context", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("tagalong pet photo added", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TagalongPetPhotoAdded : ", sjk.e(new Pair("activity_id", this.a), new Pair("pet_photo_context", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x7y)) {
            return false;
        }
        x7y x7yVar = (x7y) obj;
        return this.a.equals(x7yVar.a) && this.b == x7yVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TagalongPetPhotoAddedEvent(activity_id=" + this.a + ", pet_photo_context=" + this.b + ")";
    }
}
