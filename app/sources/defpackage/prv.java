package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class prv {
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public prv(long j, String str, String str2, int i) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof prv)) {
            return false;
        }
        prv prvVar = (prv) obj;
        return Intrinsics.f(this.a, prvVar.a) && Intrinsics.f(this.b, prvVar.b) && this.c == prvVar.c && this.d == prvVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + d6e.a(this.c, fbu.a(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionDetails(sessionId=");
        sb.append(this.a);
        sb.append(", firstSessionId=");
        sb.append(this.b);
        sb.append(", sessionIndex=");
        sb.append(this.c);
        sb.append(", sessionStartTimestampUs=");
        return u.n(sb, this.d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
