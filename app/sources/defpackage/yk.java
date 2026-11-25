package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yk implements sy0, xa0 {
    public final ys0 a;
    public final boolean b;
    public final long c;
    public final Boolean d;
    public final qq0 e;
    public final Long f;
    public final String g;
    public final String h;

    public yk(ys0 ys0Var, boolean z, long j, Boolean bool, qq0 qq0Var, Long l, String str, String str2) {
        ys0Var.getClass();
        str.getClass();
        this.a = ys0Var;
        this.b = z;
        this.c = j;
        this.d = bool;
        this.e = qq0Var;
        this.f = l;
        this.g = str;
        this.h = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("entry point", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("has photos", new gc0(this.b));
        linkedHashMapW.put("num pages available", new jz0(this.c));
        linkedHashMapW.put("pet asset available", new gc0(this.d.booleanValue()));
        qq0 qq0Var = this.e;
        if (qq0Var != null) {
            linkedHashMapW.put("recap frame", new sz0(qq0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("recap run time seconds", new jz0(this.f.longValue()));
        linkedHashMapW.put("recording id", new sz0(this.g));
        String str = this.h;
        if (str != null) {
            u.C(str, "trail id", linkedHashMapW);
        }
        gb0Var.b("activity share module viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ActivityShareModuleViewed : ", sjk.e(new Pair("entry_point", this.a), new Pair("has_photos", Boolean.valueOf(this.b)), new Pair("num_pages_available", Long.valueOf(this.c)), new Pair("pet_asset_available", this.d), new Pair("recap_frame", this.e), new Pair("recap_run_time_seconds", this.f), new Pair("recording_id", this.g), new Pair("trail_id", this.h)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yk)) {
            return false;
        }
        yk ykVar = (yk) obj;
        return this.a == ykVar.a && this.b == ykVar.b && this.c == ykVar.c && this.d.equals(ykVar.d) && this.e == ykVar.e && this.f.equals(ykVar.f) && Intrinsics.f(this.g, ykVar.g) && Intrinsics.f(this.h, ykVar.h);
    }

    public final int hashCode() {
        int iC = cy3.c(this.d, u.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31);
        qq0 qq0Var = this.e;
        int iA = fbu.a(coi.e(this.f, (iC + (qq0Var == null ? 0 : qq0Var.hashCode())) * 31, 31), 31, this.g);
        String str = this.h;
        return iA + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityShareModuleViewedEvent(entry_point=");
        sb.append(this.a);
        sb.append(", has_photos=");
        sb.append(this.b);
        sb.append(", num_pages_available=");
        sb.append(this.c);
        sb.append(", pet_asset_available=");
        sb.append(this.d);
        sb.append(", recap_frame=");
        sb.append(this.e);
        sb.append(", recap_run_time_seconds=");
        sb.append(this.f);
        rr4.B(sb, ", recording_id=", this.g, ", trail_id=", this.h);
        sb.append(")");
        return sb.toString();
    }
}
