package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class qzp {
    public static final pzp Companion = new pzp();
    public final Long a;
    public final String b;
    public final String c;

    public /* synthetic */ qzp(int i, Long l, String str, String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qzp)) {
            return false;
        }
        qzp qzpVar = (qzp) obj;
        return Intrinsics.f(this.a, qzpVar.a) && Intrinsics.f(this.b, qzpVar.b) && Intrinsics.f(this.c, qzpVar.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return u.p(hza.g("PermitNotificationApiModel(id=", this.a, ", tripDate=", this.b, ", sendAt="), this.c, ")");
    }

    public qzp(Long l, String str, String str2) {
        this.a = l;
        this.b = str;
        this.c = str2;
    }
}
