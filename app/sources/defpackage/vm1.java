package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vm1 implements sy0, xa0 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final wd0 d;

    public vm1(boolean z, boolean z2, boolean z3, wd0 wd0Var) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = wd0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is open", new gc0(this.a));
        linkedHashMapW.put("os location permissions enabled", new gc0(this.b));
        linkedHashMapW.put("os notification permissions enabled", new gc0(this.c));
        wd0 wd0Var = this.d;
        if (wd0Var != null) {
            linkedHashMapW.put("tab name", new sz0(wd0Var.getAnalyticsValue()));
        }
        gb0Var.b("app entered", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("AppEntered : ", sjk.e(new Pair("is_open", Boolean.valueOf(this.a)), new Pair("locale_changed", null), new Pair("os_locale_from", null), new Pair("os_locale_to", null), new Pair("os_location_permissions_enabled", Boolean.valueOf(this.b)), new Pair("os_notification_permissions_enabled", Boolean.valueOf(this.c)), new Pair("tab_name", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vm1)) {
            return false;
        }
        vm1 vm1Var = (vm1) obj;
        return this.a == vm1Var.a && this.b == vm1Var.b && this.c == vm1Var.c && this.d == vm1Var.d;
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b(Boolean.hashCode(this.a) * 923521, 31, this.b), 31, this.c);
        wd0 wd0Var = this.d;
        return iB + (wd0Var == null ? 0 : wd0Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbE = phd.e("AppEnteredEvent(is_open=", this.a, ", locale_changed=null, os_locale_from=null, os_locale_to=null, os_location_permissions_enabled=", this.b, ", os_notification_permissions_enabled=");
        sbE.append(this.c);
        sbE.append(", tab_name=");
        sbE.append(this.d);
        sbE.append(")");
        return sbE.toString();
    }
}
