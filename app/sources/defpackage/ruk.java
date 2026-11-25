package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ruk implements suk {
    public final String a;
    public final long b;
    public final jdr c;
    public final boolean d;
    public final quk e;

    public ruk(String str, long j, jdr jdrVar, boolean z, quk qukVar) {
        this.a = str;
        this.b = j;
        this.c = jdrVar;
        this.d = z;
        this.e = qukVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ruk)) {
            return false;
        }
        ruk rukVar = (ruk) obj;
        return this.a.equals(rukVar.a) && this.b == rukVar.b && this.c.equals(rukVar.c) && this.d == rukVar.d && Intrinsics.f(this.e, rukVar.e);
    }

    public final int hashCode() {
        int iB = jg3.b((this.c.hashCode() + u.b(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d);
        quk qukVar = this.e;
        return iB + (qukVar == null ? 0 : qukVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "User(displayName=", this.a, ", userRemoteId=");
        sbT.append(", profileLocationDescription=");
        sbT.append(this.c);
        sbT.append(", isPro=");
        sbT.append(this.d);
        sbT.append(", primaryJustification=");
        sbT.append(this.e);
        sbT.append(")");
        return sbT.toString();
    }
}
