package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h4c {
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public h4c(long j, String str, String str2, String str3) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h4c)) {
            return false;
        }
        h4c h4cVar = (h4c) obj;
        return Intrinsics.f(this.a, h4cVar.a) && Intrinsics.f(this.b, h4cVar.b) && Intrinsics.f(this.c, h4cVar.c) && this.d == h4cVar.d;
    }

    public final int hashCode() {
        String str = this.a;
        int iA = fbu.a((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        String str2 = this.c;
        return Long.hashCode(this.d) + ((iA + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ExportProperty(processId=", this.a, ", key=", this.b, ", value=");
        sh5.t(this.d, this.c, ", timestamp=", sbW);
        sbW.append(")");
        return sbW.toString();
    }
}
