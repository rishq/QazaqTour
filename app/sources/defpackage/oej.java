package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oej {
    public final String a;
    public final String b;
    public final Throwable c;

    public oej(String str, String str2, Throwable th) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oej)) {
            return false;
        }
        oej oejVar = (oej) obj;
        return Intrinsics.f(this.a, oejVar.a) && Intrinsics.f(this.b, oejVar.b) && Intrinsics.f(this.c, oejVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Throwable th = this.c;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("LogMessage(tag=", this.a, ", message=", this.b, ", throwable=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
