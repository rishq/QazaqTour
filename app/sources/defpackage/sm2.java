package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sm2 {
    public final long a;
    public final String b;
    public final boolean c;
    public final onx d;
    public final List e;
    public final String f;

    public sm2(long j, String str, boolean z, onx onxVar, List list, String str2) {
        str.getClass();
        onxVar.getClass();
        this.a = j;
        this.b = str;
        this.c = z;
        this.d = onxVar;
        this.e = list;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sm2)) {
            return false;
        }
        sm2 sm2Var = (sm2) obj;
        return this.a == sm2Var.a && Intrinsics.f(this.b, sm2Var.b) && this.c == sm2Var.c && Intrinsics.f(this.d, sm2Var.d) && Intrinsics.f(this.e, sm2Var.e) && Intrinsics.f(this.f, sm2Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + jg3.b(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31;
        List list = this.e;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.f;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "AuthenticationUpdate(userRemoteId=", ", userEmail=", this.b);
        sbS.append(", isAuthenticated=");
        sbS.append(this.c);
        sbS.append(", subscriptionTier=");
        sbS.append(this.d);
        sbS.append(", featureAudiences=");
        sbS.append(this.e);
        sbS.append(", referralCode=");
        sbS.append(this.f);
        sbS.append(")");
        return sbS.toString();
    }
}
