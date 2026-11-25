package defpackage;

import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kx10 {
    public final boolean A;
    public final Integer B;
    public final boolean C;
    public final mb20 D;
    public final long a;
    public final boolean b;
    public final boolean c;
    public final String d;
    public final String e;
    public final String f;
    public final onx g;
    public final k8j h;
    public final Integer i;
    public final Integer j;
    public final ut10 k;
    public final String l;
    public final List m;
    public final cu10 n;
    public final l3j o;
    public final boolean p;
    public final b6j q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final jpx u;
    public final ev10 v;
    public final qqy w;
    public final Boolean x;
    public final int y;
    public final int z;

    public kx10(long j, boolean z, boolean z2, String str, String str2, String str3, onx onxVar, k8j k8jVar, Integer num, Integer num2, ut10 ut10Var, String str4, List list, cu10 cu10Var, l3j l3jVar, boolean z3, b6j b6jVar, boolean z4, boolean z5, boolean z6, jpx jpxVar, ev10 ev10Var, qqy qqyVar, Boolean bool, int i, int i2, boolean z7, Integer num3, boolean z8, mb20 mb20Var) {
        onxVar.getClass();
        list.getClass();
        this.a = j;
        this.b = z;
        this.c = z2;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = onxVar;
        this.h = k8jVar;
        this.i = num;
        this.j = num2;
        this.k = ut10Var;
        this.l = str4;
        this.m = list;
        this.n = cu10Var;
        this.o = l3jVar;
        this.p = z3;
        this.q = b6jVar;
        this.r = z4;
        this.s = z5;
        this.t = z6;
        this.u = jpxVar;
        this.v = ev10Var;
        this.w = qqyVar;
        this.x = bool;
        this.y = i;
        this.z = i2;
        this.A = z7;
        this.B = num3;
        this.C = z8;
        this.D = mb20Var;
    }

    public static kx10 a(kx10 kx10Var, long j, boolean z, boolean z2, String str, String str2, String str3, onx onxVar, k8j k8jVar, Integer num, Integer num2, ut10 ut10Var, String str4, ArrayList arrayList, cu10 cu10Var, l3j l3jVar, boolean z3, b6j b6jVar, boolean z4, boolean z5, boolean z6, jpx jpxVar, ev10 ev10Var, qqy qqyVar, Boolean bool, int i, int i2, boolean z7, Integer num3, boolean z8, mb20 mb20Var, int i3) {
        long j2 = (i3 & 1) != 0 ? kx10Var.a : j;
        boolean z9 = (i3 & 2) != 0 ? kx10Var.b : z;
        boolean z10 = (i3 & 4) != 0 ? kx10Var.c : z2;
        String str5 = (i3 & 8) != 0 ? kx10Var.d : str;
        String str6 = (i3 & 16) != 0 ? kx10Var.e : str2;
        String str7 = (i3 & 32) != 0 ? kx10Var.f : str3;
        onx onxVar2 = (i3 & 64) != 0 ? kx10Var.g : onxVar;
        k8j k8jVar2 = (i3 & 128) != 0 ? kx10Var.h : k8jVar;
        Integer num4 = (i3 & 256) != 0 ? kx10Var.i : num;
        Integer num5 = (i3 & 512) != 0 ? kx10Var.j : num2;
        ut10 ut10Var2 = (i3 & 1024) != 0 ? kx10Var.k : ut10Var;
        String str8 = (i3 & 2048) != 0 ? kx10Var.l : str4;
        List list = (i3 & 4096) != 0 ? kx10Var.m : arrayList;
        long j3 = j2;
        cu10 cu10Var2 = (i3 & 8192) != 0 ? kx10Var.n : cu10Var;
        l3j l3jVar2 = (i3 & 16384) != 0 ? kx10Var.o : l3jVar;
        boolean z11 = (i3 & 32768) != 0 ? kx10Var.p : z3;
        b6j b6jVar2 = (i3 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? kx10Var.q : b6jVar;
        boolean z12 = (i3 & 131072) != 0 ? kx10Var.r : z4;
        boolean z13 = (i3 & 262144) != 0 ? kx10Var.s : z5;
        boolean z14 = (i3 & 524288) != 0 ? kx10Var.t : z6;
        jpx jpxVar2 = (i3 & ByteChannelKt.CHANNEL_MAX_SIZE) != 0 ? kx10Var.u : jpxVar;
        ev10 ev10Var2 = (i3 & 2097152) != 0 ? kx10Var.v : ev10Var;
        qqy qqyVar2 = (i3 & 4194304) != 0 ? kx10Var.w : qqyVar;
        Boolean bool2 = (i3 & 8388608) != 0 ? kx10Var.x : bool;
        int i4 = (i3 & 16777216) != 0 ? kx10Var.y : i;
        int i5 = (i3 & 33554432) != 0 ? kx10Var.z : i2;
        boolean z15 = (i3 & 67108864) != 0 ? kx10Var.A : z7;
        Integer num6 = (i3 & 134217728) != 0 ? kx10Var.B : num3;
        boolean z16 = (i3 & 268435456) != 0 ? kx10Var.C : z8;
        mb20 mb20Var2 = (i3 & 536870912) != 0 ? kx10Var.D : mb20Var;
        kx10Var.getClass();
        onxVar2.getClass();
        list.getClass();
        b6jVar2.getClass();
        return new kx10(j3, z9, z10, str5, str6, str7, onxVar2, k8jVar2, num4, num5, ut10Var2, str8, list, cu10Var2, l3jVar2, z11, b6jVar2, z12, z13, z14, jpxVar2, ev10Var2, qqyVar2, bool2, i4, i5, z15, num6, z16, mb20Var2);
    }

    /* JADX WARN: Code duplicated, block: B:99:0x0142  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof kx10) {
                kx10 kx10Var = (kx10) obj;
                if (this.a == kx10Var.a && this.b == kx10Var.b && this.c == kx10Var.c && this.d.equals(kx10Var.d) && this.e.equals(kx10Var.e) && this.f.equals(kx10Var.f) && Intrinsics.f(this.g, kx10Var.g) && Intrinsics.f(this.h, kx10Var.h) && Intrinsics.f(this.i, kx10Var.i) && Intrinsics.f(this.j, kx10Var.j) && this.k.equals(kx10Var.k) && this.l.equals(kx10Var.l) && Intrinsics.f(this.m, kx10Var.m) && Intrinsics.f(this.n, kx10Var.n) && this.o.equals(kx10Var.o) && this.p == kx10Var.p && this.q.equals(kx10Var.q) && this.r == kx10Var.r && this.s == kx10Var.s && this.t == kx10Var.t && Intrinsics.f(this.u, kx10Var.u) && Intrinsics.f(this.v, kx10Var.v) && Intrinsics.f(this.w, kx10Var.w) && Intrinsics.f(this.x, kx10Var.x) && this.y == kx10Var.y && this.z == kx10Var.z && this.A == kx10Var.A && Intrinsics.f(this.B, kx10Var.B) && this.C == kx10Var.C) {
                    mb20 mb20Var = kx10Var.D;
                    mb20 mb20Var2 = this.D;
                    if (mb20Var2 == null) {
                        if (mb20Var == null) {
                            zEquals = true;
                        } else {
                            zEquals = false;
                        }
                    } else if (mb20Var == null) {
                        zEquals = false;
                    } else {
                        zEquals = mb20Var2.equals(mb20Var);
                    }
                    if (!zEquals) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = (this.g.hashCode() + fbu.a(fbu.a(fbu.a(jg3.b(jg3.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f)) * 31;
        k8j k8jVar = this.h;
        int iHashCode2 = (iHashCode + (k8jVar == null ? 0 : k8jVar.hashCode())) * 31;
        Integer num = this.i;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.j;
        int iB = fbu.b(fbu.a((this.k.hashCode() + ((iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31)) * 31, 31, this.l), 31, this.m);
        cu10 cu10Var = this.n;
        int iB2 = jg3.b(jg3.b(jg3.b((this.q.hashCode() + jg3.b((this.o.hashCode() + ((iB + (cu10Var == null ? 0 : cu10Var.hashCode())) * 31)) * 31, 31, this.p)) * 31, 31, this.r), 31, this.s), 31, this.t);
        jpx jpxVar = this.u;
        int iHashCode4 = (iB2 + (jpxVar == null ? 0 : jpxVar.hashCode())) * 31;
        ev10 ev10Var = this.v;
        int iHashCode5 = (iHashCode4 + (ev10Var == null ? 0 : ev10Var.hashCode())) * 31;
        qqy qqyVar = this.w;
        int iHashCode6 = (iHashCode5 + (qqyVar == null ? 0 : qqyVar.hashCode())) * 31;
        Boolean bool = this.x;
        int iB3 = jg3.b(d6e.a(this.z, d6e.a(this.y, (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31, 31), 31), 31, this.A);
        Integer num3 = this.B;
        int iB4 = jg3.b((iB3 + (num3 == null ? 0 : num3.hashCode())) * 31, 31, this.C);
        mb20 mb20Var = this.D;
        return iB4 + (mb20Var != null ? mb20Var.hashCode() : 0);
    }

    public final String toString() {
        mb20 mb20Var = this.D;
        String strA = mb20Var == null ? "null" : z30.a(mb20Var);
        StringBuilder sbV = rr4.v("UserDetailsViewState(userRemoteId=", this.a, ", isCurrentUser=", this.b);
        sbV.append(", currentUserIsLoggedIn=");
        sbV.append(this.c);
        sbV.append(", firstName=");
        sbV.append(this.d);
        rr4.B(sbV, ", lastName=", this.e, ", displayName=", this.f);
        sbV.append(", subscriptionTier=");
        sbV.append(this.g);
        sbV.append(", location=");
        sbV.append(this.h);
        sbV.append(", followersCount=");
        sbV.append(this.i);
        sbV.append(", followingCount=");
        sbV.append(this.j);
        sbV.append(", navOptionViewState=");
        sbV.append(this.k);
        sbV.append(", userSlug=");
        sbV.append(this.l);
        sbV.append(", activityTags=");
        sbV.append(this.m);
        sbV.append(", userFollowState=");
        sbV.append(this.n);
        sbV.append(", errorState=");
        sbV.append(this.o);
        sbV.append(", isLoadingUser=");
        sbV.append(this.p);
        sbV.append(", localOrRemoteProfileSource=");
        sbV.append(this.q);
        sbV.append(", isBlocked=");
        sbV.append(this.r);
        hza.k(", hasBlockedYou=", ", canRemoveFollower=", sbV, this.s, this.t);
        sbV.append(", suggestionContext=");
        sbV.append(this.u);
        sbV.append(", mutualConnectionsModel=");
        sbV.append(this.v);
        sbV.append(", thirdPartyStatsViewState=");
        sbV.append(this.w);
        sbV.append(", hasContent=");
        sbV.append(this.x);
        fbu.r(this.y, this.z, ", completedCount=", ", activityCount=", sbV);
        sbV.append(", userInteractedWithAnyTab=");
        sbV.append(this.A);
        sbV.append(", activeTabIndex=");
        sbV.append(this.B);
        sbV.append(", isOffline=");
        sbV.append(this.C);
        sbV.append(", userUuid=");
        sbV.append(strA);
        sbV.append(")");
        return sbV.toString();
    }
}
