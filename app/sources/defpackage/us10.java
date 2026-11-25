package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class us10 {
    public final String a;
    public final boolean b;
    public final List c;
    public final String d;

    public us10(String str, boolean z, List list, String str2) {
        str.getClass();
        list.getClass();
        this.a = str;
        this.b = z;
        this.c = list;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof us10)) {
            return false;
        }
        us10 us10Var = (us10) obj;
        return Intrinsics.f(this.a, us10Var.a) && this.b == us10Var.b && Intrinsics.f(this.c, us10Var.c) && Intrinsics.f(this.d, us10Var.d);
    }

    public final int hashCode() {
        int iB = fbu.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "DeviceIntegration(name=", this.a, ", isConnected=", ", permissions=");
        sbR.append(this.c);
        sbR.append(", activityPrivacyDefault=");
        sbR.append(this.d);
        sbR.append(")");
        return sbR.toString();
    }
}
