package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ebw implements sy0, xa0, w2d, bzw {
    public final od0 a;

    public ebw(od0 od0Var) {
        od0Var.getClass();
        this.a = od0Var;
    }

    @Override // defpackage.w2d
    public final void a(un8 un8Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("signup_type", new sz0(this.a.getAnalyticsValue()));
        linkedHashMap.put("amplitude_event", new gc0(true));
        un8Var.B("Sign_Up_Success", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("signup type", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("sign up succeeded", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SignUpSuccess : ", sjk.e(new Pair("authentication_type", this.a), new Pair("deferred_deep_link_type", null)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("authentication_type", new sz0(this.a.getAnalyticsValue()));
        c6jVar.x("Sign_Up_Success", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ebw) && this.a == ((ebw) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    public final String toString() {
        return "SignUpSuccessEvent(authentication_type=" + this.a + ", deferred_deep_link_type=null)";
    }
}
