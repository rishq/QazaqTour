package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bsv {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final g78 e;
    public final String f;
    public final String g;

    public bsv(String str, String str2, int i, long j, g78 g78Var, String str3, String str4) {
        d6e.z(str, str2, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = g78Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bsv)) {
            return false;
        }
        bsv bsvVar = (bsv) obj;
        return Intrinsics.f(this.a, bsvVar.a) && Intrinsics.f(this.b, bsvVar.b) && this.c == bsvVar.c && this.d == bsvVar.d && this.e.equals(bsvVar.e) && Intrinsics.f(this.f, bsvVar.f) && Intrinsics.f(this.g, bsvVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + fbu.a((this.e.hashCode() + u.b(d6e.a(this.c, fbu.a(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionInfo(sessionId=");
        sb.append(this.a);
        sb.append(", firstSessionId=");
        sb.append(this.b);
        sb.append(", sessionIndex=");
        sb.append(this.c);
        sb.append(", eventTimestampUs=");
        sb.append(this.d);
        sb.append(", dataCollectionStatus=");
        sb.append(this.e);
        sb.append(", firebaseInstallationId=");
        sb.append(this.f);
        sb.append(", firebaseAuthenticationToken=");
        return u.o(sb, this.g, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
