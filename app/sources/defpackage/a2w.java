package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a2w implements sy0, xa0 {
    public final long a;
    public final ys0 b;

    public a2w(long j, ys0 ys0Var) {
        this.a = j;
        this.b = ys0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("photo id", new jz0(this.a));
        ys0 ys0Var = this.b;
        if (ys0Var != null) {
            linkedHashMapW.put("source", new sz0(ys0Var.getAnalyticsValue()));
        }
        gb0Var.b("share photo selected", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SharePhotoSelected : ", sjk.e(new Pair("photo_id", Long.valueOf(this.a)), new Pair("source", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a2w)) {
            return false;
        }
        a2w a2wVar = (a2w) obj;
        return this.a == a2wVar.a && this.b == a2wVar.b;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        ys0 ys0Var = this.b;
        return iHashCode + (ys0Var == null ? 0 : ys0Var.hashCode());
    }

    public final String toString() {
        return "SharePhotoSelectedEvent(photo_id=" + this.a + ", source=" + this.b + ")";
    }
}
