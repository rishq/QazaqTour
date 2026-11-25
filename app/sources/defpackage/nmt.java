package defpackage;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nmt implements sy0, xa0, kk3 {
    public final String a;

    public nmt(String str) {
        this.a = str;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.a;
        if (str != null) {
            u.C(str, "activity_client_id", linkedHashMap);
        }
        ((xk3) ((wk3) s0fVar.c)).a("Review_Later_Cta_Tapped", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "activity client id", linkedHashMapW);
        }
        gb0Var.b("review later cta tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReviewLaterCTATapped : ", d6e.w("activity_client_id", this.a));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nmt) && Intrinsics.f(this.a, ((nmt) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return d6e.B("ReviewLaterCTATappedEvent(activity_client_id=", this.a, ")");
    }
}
