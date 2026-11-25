package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q500 implements sy0, xa0, w2d, bzw {
    public final boolean a;
    public final String b;

    public q500(String str, boolean z) {
        str.getClass();
        this.a = z;
        this.b = str;
    }

    @Override // defpackage.w2d
    public final void a(un8 un8Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_surface_type_shown", new gc0(true));
        linkedHashMap.put("low_cell_service", new gc0(this.a));
        linkedHashMap.put("trail_id", new sz0(this.b));
        linkedHashMap.put("amplitude_event", new gc0(true));
        un8Var.B("Trail_Details_View", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is surface type shown", new gc0(true));
        linkedHashMapW.put("low cell service", new gc0(this.a));
        linkedHashMapW.put("trail id", new sz0(this.b));
        gb0Var.b("trail details viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsViewed : ", sjk.e(new Pair("is_surface_type_shown", Boolean.TRUE), new Pair("low_cell_service", Boolean.valueOf(this.a)), new Pair("trail_id", this.b)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_surface_type_shown", new gc0(true));
        linkedHashMap.put("low_cell_service", new gc0(this.a));
        linkedHashMap.put("trail_id", new sz0(this.b));
        c6jVar.x("Trail_Details_View", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q500)) {
            return false;
        }
        q500 q500Var = (q500) obj;
        Object obj2 = Boolean.TRUE;
        return obj2.equals(obj2) && this.a == q500Var.a && Intrinsics.f(this.b, q500Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + jg3.b(Boolean.TRUE.hashCode() * 31, 31, this.a);
    }

    public final String toString() {
        Boolean bool = Boolean.TRUE;
        StringBuilder sb = new StringBuilder("TrailDetailsViewedEvent(is_surface_type_shown=");
        sb.append(bool);
        sb.append(", low_cell_service=");
        sb.append(this.a);
        sb.append(", trail_id=");
        return u.p(sb, this.b, ")");
    }
}
