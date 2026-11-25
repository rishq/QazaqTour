package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class gkn {
    public static final fkn Companion = new fkn();
    public final boolean a;
    public final String b;
    public final String c;

    public /* synthetic */ gkn(int i, boolean z, String str, String str2) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, ekn.a.getDescriptor());
            throw null;
        }
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gkn)) {
            return false;
        }
        gkn gknVar = (gkn) obj;
        return this.a == gknVar.a && Intrinsics.f(this.b, gknVar.b) && Intrinsics.f(this.c, gknVar.c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ObservationApiReportRequest(isCorrect=");
        sb.append(this.a);
        sb.append(", reasonSelected=");
        sb.append(this.b);
        sb.append(", comment=");
        return u.p(sb, this.c, ")");
    }

    public gkn(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }
}
