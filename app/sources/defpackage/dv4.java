package defpackage;

import com.alltrails.invalid.localmunity.service.privacy.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dv4 implements lv4 {
    public final long a;
    public final long b;
    public final a c;
    public final boolean d;

    public dv4(long j, long j2, a aVar, boolean z) {
        aVar.getClass();
        this.a = j;
        this.b = j2;
        this.c = aVar;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dv4)) {
            return false;
        }
        dv4 dv4Var = (dv4) obj;
        return l220.b(this.a, dv4Var.a) && j220.b(this.b, dv4Var.b) && Intrinsics.f(this.c, dv4Var.c) && this.d == dv4Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + u.b(Long.hashCode(this.a) * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("UpdateListPrivacy(listRemoteId=", l220.d(this.a), ", listLocalId=", j220.c(this.b), ", listCurrentPrivacyLevel=");
        sbW.append(this.c);
        sbW.append(", showPrivacyOptionsForCollabList=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
