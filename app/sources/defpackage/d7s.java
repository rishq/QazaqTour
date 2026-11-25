package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d7s {
    public static final d7s h = new d7s(0, 0, false, sgm.CLEAR_ROUTE, null, SyslogConstants.LOG_ALERT);
    public final long a;
    public final long b;
    public final boolean c;
    public final sgm d;
    public final t60 e;
    public final bf20 f;
    public final boolean g;

    public /* synthetic */ d7s(long j, long j2, boolean z, sgm sgmVar, t60 t60Var, int i) {
        this(j, j2, z, sgmVar, (i & 16) != 0 ? null : t60Var, null, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d7s)) {
            return false;
        }
        d7s d7sVar = (d7s) obj;
        return this.a == d7sVar.a && this.b == d7sVar.b && this.c == d7sVar.c && this.d == d7sVar.d && Intrinsics.f(this.e, d7sVar.e) && Intrinsics.f(this.f, d7sVar.f) && this.g == d7sVar.g;
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + jg3.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31;
        t60 t60Var = this.e;
        int iHashCode2 = (iHashCode + (t60Var == null ? 0 : t60Var.hashCode())) * 31;
        bf20 bf20Var = this.f;
        return Boolean.hashCode(this.g) + ((iHashCode2 + (bf20Var != null ? bf20Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "RecorderContent(mapLocalId=", ", trailRemoteId=");
        sbP.append(this.b);
        sbP.append(", autoStartRecording=");
        sbP.append(this.c);
        sbP.append(", mapLoadSource=");
        sbP.append(this.d);
        sbP.append(", trail=");
        sbP.append(this.e);
        sbP.append(", verifiedMap=");
        sbP.append(this.f);
        sbP.append(", previouslyCleared=");
        sbP.append(this.g);
        sbP.append(")");
        return sbP.toString();
    }

    public d7s(long j, long j2, boolean z, sgm sgmVar, t60 t60Var, bf20 bf20Var, boolean z2) {
        sgmVar.getClass();
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = sgmVar;
        this.e = t60Var;
        this.f = bf20Var;
        this.g = z2;
    }
}
