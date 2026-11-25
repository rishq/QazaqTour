package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class oit {
    public final Long a;
    public final boolean b;
    public final Integer c;
    public final Set d;
    public final String e;
    public final Set f;
    public final qt g;
    public final Set h;
    public final String i;
    public final String j;
    public final Set k;
    public final boolean l;
    public final Set m;
    public final Set n;
    public final qnp o;
    public final xe9 p;
    public final Set q;
    public final v2y r;

    public oit(Long l, Integer num, Set set, String str, Set set2, jaa jaaVar, String str2, String str3, Set set3, boolean z, Set set4, Set set5, qnp qnpVar, xe9 xe9Var, Set set6, int i) {
        this((i & 1) != 0 ? null : l, (i & 2) == 0, (i & 8) != 0 ? null : num, (i & 16) != 0 ? jaa.b : set, (i & 32) != 0 ? null : str, (i & 64) != 0 ? jaa.b : set2, null, (i & 256) != 0 ? jaa.b : jaaVar, (i & 512) != 0 ? null : str2, (i & 1024) != 0 ? null : str3, (i & 2048) != 0 ? jaa.b : set3, (i & 4096) != 0 ? false : z, (i & 8192) != 0 ? jaa.b : set4, (i & 16384) != 0 ? jaa.b : set5, (32768 & i) != 0 ? null : qnpVar, (65536 & i) != 0 ? null : xe9Var, (i & 131072) != 0 ? jaa.b : set6);
    }

    public static oit a(oit oitVar, Integer num, Set set, String str, Set set2, qt qtVar, Set set3, Set set4, Set set5, Set set6, qnp qnpVar, xe9 xe9Var, Set set7, int i) {
        Long l = oitVar.a;
        boolean z = oitVar.b;
        oitVar.getClass();
        Integer num2 = (i & 8) != 0 ? oitVar.c : num;
        Set set8 = (i & 16) != 0 ? oitVar.d : set;
        String str2 = (i & 32) != 0 ? oitVar.e : str;
        Set set9 = (i & 64) != 0 ? oitVar.f : set2;
        qt qtVar2 = (i & 128) != 0 ? oitVar.g : qtVar;
        Set set10 = (i & 256) != 0 ? oitVar.h : set3;
        String str3 = oitVar.i;
        Integer num3 = num2;
        Set set11 = set8;
        String str4 = str2;
        Set set12 = set9;
        qt qtVar3 = qtVar2;
        Set set13 = set10;
        String str5 = oitVar.j;
        Set set14 = (i & 2048) != 0 ? oitVar.k : set4;
        boolean z2 = oitVar.l;
        Set set15 = (i & 8192) != 0 ? oitVar.m : set5;
        Set set16 = (i & 16384) != 0 ? oitVar.n : set6;
        qnp qnpVar2 = (i & 32768) != 0 ? oitVar.o : qnpVar;
        xe9 xe9Var2 = (i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? oitVar.p : xe9Var;
        Set set17 = (i & 131072) != 0 ? oitVar.q : set7;
        oitVar.getClass();
        set11.getClass();
        set12.getClass();
        set13.getClass();
        set14.getClass();
        set15.getClass();
        set16.getClass();
        set17.getClass();
        return new oit(l, z, num3, set11, str4, set12, qtVar3, set13, str3, str5, set14, z2, set15, set16, qnpVar2, xe9Var2, set17);
    }

    public final List b() {
        return (List) this.r.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oit)) {
            return false;
        }
        oit oitVar = (oit) obj;
        return Intrinsics.f(this.a, oitVar.a) && this.b == oitVar.b && Intrinsics.f(this.c, oitVar.c) && Intrinsics.f(this.d, oitVar.d) && Intrinsics.f(this.e, oitVar.e) && Intrinsics.f(this.f, oitVar.f) && Intrinsics.f(this.g, oitVar.g) && Intrinsics.f(this.h, oitVar.h) && Intrinsics.f(this.i, oitVar.i) && Intrinsics.f(this.j, oitVar.j) && Intrinsics.f(this.k, oitVar.k) && this.l == oitVar.l && Intrinsics.f(this.m, oitVar.m) && Intrinsics.f(this.n, oitVar.n) && Intrinsics.f(this.o, oitVar.o) && this.p == oitVar.p && Intrinsics.f(this.q, oitVar.q);
    }

    public final int hashCode() {
        Long l = this.a;
        int iB = jg3.b((l == null ? 0 : l.hashCode()) * 31, 961, this.b);
        Integer num = this.c;
        int iC = fbu.c(this.d, (iB + (num == null ? 0 : num.hashCode())) * 31, 31);
        String str = this.e;
        int iC2 = fbu.c(this.f, (iC + (str == null ? 0 : str.hashCode())) * 31, 31);
        qt qtVar = this.g;
        int iC3 = fbu.c(this.h, (iC2 + (qtVar == null ? 0 : qtVar.hashCode())) * 31, 31);
        String str2 = this.i;
        int iHashCode = (iC3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        int iC4 = fbu.c(this.n, fbu.c(this.m, jg3.b(fbu.c(this.k, (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31, this.l), 31), 31);
        qnp qnpVar = this.o;
        int iHashCode2 = (iC4 + (qnpVar == null ? 0 : qnpVar.hashCode())) * 31;
        xe9 xe9Var = this.p;
        return this.q.hashCode() + ((iHashCode2 + (xe9Var != null ? xe9Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewFlowData(reviewRemoteId=");
        sb.append(this.a);
        sb.append(", isEdit=");
        sb.append(this.b);
        sb.append(", mapName=null, rating=");
        sb.append(this.c);
        sb.append(", ratingReasonUids=");
        sb.append(this.d);
        sb.append(", writtenReview=");
        sb.append(this.e);
        sb.append(", photoItems=");
        sb.append(this.f);
        sb.append(", coverPhotoItem=");
        sb.append(this.g);
        sb.append(", photosToRemove=");
        sb.append(this.h);
        sb.append(", activityUid=");
        rr4.B(sb, this.i, ", mapDataUid=", this.j, ", trailConditions=");
        sb.append(this.k);
        sb.append(", hasConditionsReported=");
        sb.append(this.l);
        sb.append(", parkingAccessConditions=");
        sb.append(this.m);
        sb.append(", parkingCostConditions=");
        sb.append(this.n);
        sb.append(", parkingLotSizeCondition=");
        sb.append(this.o);
        sb.append(", difficulty=");
        sb.append(this.p);
        sb.append(", difficultyReasonUids=");
        sb.append(this.q);
        sb.append(")");
        return sb.toString();
    }

    public oit(Long l, boolean z, Integer num, Set set, String str, Set set2, qt qtVar, Set set3, String str2, String str3, Set set4, boolean z2, Set set5, Set set6, qnp qnpVar, xe9 xe9Var, Set set7) {
        set.getClass();
        set2.getClass();
        set3.getClass();
        set4.getClass();
        set5.getClass();
        set6.getClass();
        set7.getClass();
        this.a = l;
        this.b = z;
        this.c = num;
        this.d = set;
        this.e = str;
        this.f = set2;
        this.g = qtVar;
        this.h = set3;
        this.i = str2;
        this.j = str3;
        this.k = set4;
        this.l = z2;
        this.m = set5;
        this.n = set6;
        this.o = qnpVar;
        this.p = xe9Var;
        this.q = set7;
        this.r = myh.b(new w8r(this, (byte) 20));
    }
}
