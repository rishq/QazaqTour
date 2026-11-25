package defpackage;

import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class crm {
    public static final crm h = new crm(mp2.a, AbstractTrafficShapingHandler.DEFAULT_MAX_TIME, null, new zyr((yyr) null, 3), true, false, 60);
    public final pp2 a;
    public final long b;
    public final ym c;
    public final zyr d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public crm(pp2 pp2Var, long j, ym ymVar, zyr zyrVar, boolean z, boolean z2, int i) {
        pp2Var.getClass();
        this.a = pp2Var;
        this.b = j;
        this.c = ymVar;
        this.d = zyrVar;
        this.e = z;
        this.f = z2;
        this.g = i;
    }

    public static crm a(crm crmVar, pp2 pp2Var, long j, ym ymVar, zyr zyrVar, boolean z, boolean z2, int i, int i2) {
        if ((i2 & 1) != 0) {
            pp2Var = crmVar.a;
        }
        pp2 pp2Var2 = pp2Var;
        if ((i2 & 2) != 0) {
            j = crmVar.b;
        }
        long j2 = j;
        if ((i2 & 4) != 0) {
            ymVar = crmVar.c;
        }
        ym ymVar2 = ymVar;
        if ((i2 & 8) != 0) {
            zyrVar = crmVar.d;
        }
        zyr zyrVar2 = zyrVar;
        if ((i2 & 16) != 0) {
            z = crmVar.e;
        }
        boolean z3 = z;
        boolean z4 = (i2 & 32) != 0 ? crmVar.f : z2;
        int i3 = (i2 & 64) != 0 ? crmVar.g : i;
        crmVar.getClass();
        pp2Var2.getClass();
        zyrVar2.getClass();
        return new crm(pp2Var2, j2, ymVar2, zyrVar2, z3, z4, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof crm)) {
            return false;
        }
        crm crmVar = (crm) obj;
        return Intrinsics.f(this.a, crmVar.a) && this.b == crmVar.b && Intrinsics.f(this.c, crmVar.c) && this.d.equals(crmVar.d) && this.e == crmVar.e && this.f == crmVar.f && this.g == crmVar.g;
    }

    public final int hashCode() {
        int iB = u.b(this.a.hashCode() * 31, 31, this.b);
        ym ymVar = this.c;
        return Integer.hashCode(this.g) + jg3.b(jg3.b((this.d.hashCode() + ((iB + (ymVar == null ? 0 : ymVar.hashCode())) * 31)) * 31, 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigatorToolboxViewState(autoPauseState=");
        sb.append(this.a);
        sb.append(", autoPausePollingInterval=");
        sb.append(this.b);
        sb.append(", mostRecentActivityTransitionEvent=");
        sb.append(this.c);
        sb.append(", rawGpsFileRecorderState=");
        sb.append(this.d);
        hza.k(", locationBatchingEnabled=", ", batchingWindowOverrideEnabled=", sb, this.e, this.f);
        sb.append(", batchingWindowOverrideSeconds=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
