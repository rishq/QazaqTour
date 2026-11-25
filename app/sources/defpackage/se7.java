package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class se7 {
    public final String a;
    public final String b;
    public final m57 c;

    public se7(String str, String str2, m57 m57Var) {
        m57Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = m57Var;
    }

    public static se7 a(se7 se7Var, String str, String str2, m57 m57Var, int i) {
        if ((i & 1) != 0) {
            str = se7Var.a;
        }
        if ((i & 2) != 0) {
            str2 = se7Var.b;
        }
        if ((i & 4) != 0) {
            m57Var = se7Var.c;
        }
        m57Var.getClass();
        return new se7(str, str2, m57Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof se7)) {
            return false;
        }
        se7 se7Var = (se7) obj;
        return this.a.equals(se7Var.a) && Intrinsics.f(this.b, se7Var.b) && Intrinsics.f(this.c, se7Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("HeaderData(routeName=", this.a, ", routeDescription=", this.b, ", activityTypeViewState=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
