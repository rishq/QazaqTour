package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xcm {
    public final Long a;
    public final wu9 b;
    public final wu9 c;
    public final wu9 d;
    public final wu9 e;
    public final n3l f;
    public final n3l g;
    public final n3l h;
    public final Long i;
    public final String j;
    public final onw k;
    public final ed0 l;
    public final b9m m;
    public final v6u n;
    public final boolean o;

    public xcm(Long l, wu9 wu9Var, wu9 wu9Var2, wu9 wu9Var3, wu9 wu9Var4, n3l n3lVar, n3l n3lVar2, n3l n3lVar3, Long l2, String str, onw onwVar, ed0 ed0Var, b9m b9mVar, v6u v6uVar, boolean z) {
        ed0Var.getClass();
        b9mVar.getClass();
        this.a = l;
        this.b = wu9Var;
        this.c = wu9Var2;
        this.d = wu9Var3;
        this.e = wu9Var4;
        this.f = n3lVar;
        this.g = n3lVar2;
        this.h = n3lVar3;
        this.i = l2;
        this.j = str;
        this.k = onwVar;
        this.l = ed0Var;
        this.m = b9mVar;
        this.n = v6uVar;
        this.o = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xcm)) {
            return false;
        }
        xcm xcmVar = (xcm) obj;
        return Intrinsics.f(this.a, xcmVar.a) && this.b.equals(xcmVar.b) && this.c.equals(xcmVar.c) && Intrinsics.f(this.d, xcmVar.d) && Intrinsics.f(this.e, xcmVar.e) && this.f.equals(xcmVar.f) && Intrinsics.f(this.g, xcmVar.g) && this.h.equals(xcmVar.h) && Intrinsics.f(this.i, xcmVar.i) && Intrinsics.f(this.j, xcmVar.j) && this.k.equals(xcmVar.k) && this.l == xcmVar.l && this.m == xcmVar.m && Intrinsics.f(this.n, xcmVar.n) && this.o == xcmVar.o;
    }

    public final int hashCode() {
        Long l = this.a;
        int iB = u.b(u.b((l == null ? 0 : l.hashCode()) * 31, 31, this.b.b), 31, this.c.b);
        wu9 wu9Var = this.d;
        int iHashCode = (iB + (wu9Var == null ? 0 : Long.hashCode(wu9Var.b))) * 31;
        wu9 wu9Var2 = this.e;
        int iA = jg3.a(this.f.a, (iHashCode + (wu9Var2 == null ? 0 : Long.hashCode(wu9Var2.b))) * 31, 31);
        n3l n3lVar = this.g;
        int iA2 = jg3.a(this.h.a, (iA + (n3lVar == null ? 0 : Double.hashCode(n3lVar.a))) * 31, 31);
        Long l2 = this.i;
        int iHashCode2 = (iA2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.j;
        int iHashCode3 = (this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31;
        v6u v6uVar = this.n;
        return Boolean.hashCode(this.o) + ((iHashCode3 + (v6uVar != null ? v6uVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigatorFinishedAnalyticData(trailId=");
        sb.append(this.a);
        sb.append(", initialEstimateSeconds=");
        sb.append(this.b);
        sb.append(", finalEstimateSeconds=");
        sb.append(this.c);
        sb.append(", movingTimeSeconds=");
        sb.append(this.d);
        sb.append(", totalDurationSeconds=");
        sb.append(this.e);
        sb.append(", distanceTraveled=");
        sb.append(this.f);
        sb.append(", trailSessionRouteDistance=");
        sb.append(this.g);
        sb.append(", elevationGain=");
        sb.append(this.h);
        sb.append(", mapUserRemoteId=");
        h18.s(sb, this.i, ", dataUid=", this.j, ", smootherAnalyticData=");
        sb.append(this.k);
        sb.append(", activityType=");
        sb.append(this.l);
        sb.append(", controlsLocation=");
        sb.append(this.m);
        sb.append(", routeToFollowAnalyticData=");
        sb.append(this.n);
        sb.append(", isRecordingVerifiedComplete=");
        return u.m(")", sb, this.o);
    }
}
