package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e95 implements sy0, xa0 {
    public final long a;
    public final String b;
    public final mf0 c;
    public final long d;
    public final Double e;
    public final String f;
    public final String g;
    public final String h;
    public final long i;

    public e95(long j, String str, mf0 mf0Var, long j2, Double d, String str2, String str3, String str4, long j3) {
        str.getClass();
        mf0Var.getClass();
        str4.getClass();
        this.a = j;
        this.b = str;
        this.c = mf0Var;
        this.d = j2;
        this.e = d;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = j3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("num photos", new jz0(this.a));
        linkedHashMapW.put("photo id", new sz0(this.b));
        linkedHashMapW.put("photo module content type", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("photo position", new jz0(this.d));
        linkedHashMapW.put("photo score", new wc0(this.e.doubleValue()));
        String str = this.f;
        if (str != null) {
            u.C(str, "photo upload date", linkedHashMapW);
        }
        String str2 = this.g;
        if (str2 != null) {
            u.C(str2, "photo uploader id", linkedHashMapW);
        }
        linkedHashMapW.put("trail id", new sz0(this.h));
        linkedHashMapW.put("trail position", new jz0(this.i));
        gb0Var.b("community photo module photo viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityPhotoModulePhotoViewed : ", sjk.e(new Pair("num_photos", Long.valueOf(this.a)), new Pair("photo_id", this.b), new Pair("photo_module_content_type", this.c), new Pair("photo_position", Long.valueOf(this.d)), new Pair("photo_score", this.e), new Pair("photo_upload_date", this.f), new Pair("photo_uploader_id", this.g), new Pair("trail_id", this.h), new Pair("trail_position", Long.valueOf(this.i))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e95)) {
            return false;
        }
        e95 e95Var = (e95) obj;
        return this.a == e95Var.a && Intrinsics.f(this.b, e95Var.b) && this.c == e95Var.c && this.d == e95Var.d && this.e.equals(e95Var.e) && Intrinsics.f(this.f, e95Var.f) && Intrinsics.f(this.g, e95Var.g) && Intrinsics.f(this.h, e95Var.h) && this.i == e95Var.i;
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + u.b((this.c.hashCode() + fbu.a(Long.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d)) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        return Long.hashCode(this.i) + fbu.a((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.h);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "CommunityPhotoModulePhotoViewedEvent(num_photos=", ", photo_id=", this.b);
        sbS.append(", photo_module_content_type=");
        sbS.append(this.c);
        sbS.append(", photo_position=");
        sbS.append(this.d);
        sbS.append(", photo_score=");
        sbS.append(this.e);
        rr4.B(sbS, ", photo_upload_date=", this.f, ", photo_uploader_id=", this.g);
        cy3.s(sbS, ", trail_id=", this.h, ", trail_position=");
        return d6e.r(sbS, ")", this.i);
    }
}
