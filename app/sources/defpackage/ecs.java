package defpackage;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ecs {
    public final List A;
    public final boolean B;
    public final boolean C;
    public final String D;
    public final sh E;
    public final String F;
    public final Long G;
    public final boolean a;
    public final boolean b;
    public final b40 c;
    public final Long d;
    public final long e;
    public final String f;
    public final Long g;
    public final t60 h;
    public final boolean i;
    public final String j;
    public final int k;
    public final eei l;
    public final String m;
    public final boolean n;
    public final String o;
    public final String p;
    public final int q;
    public final String r;
    public final String s;
    public final List t;
    public final float u;
    public final String v;
    public final boolean w;
    public final igt x;
    public final boolean y;
    public final List z;

    public ecs(boolean z, boolean z2, b40 b40Var, Long l, long j, String str, Long l2, t60 t60Var, boolean z3, String str2, int i, eei eeiVar, String str3, boolean z4, String str4, String str5, int i2, String str6, String str7, List list, float f, String str8, boolean z5, igt igtVar, boolean z6, List list2, List list3, boolean z7, boolean z8, String str9, sh shVar) {
        List<a8k> mapPhotos;
        a8k a8kVar;
        pd00 trailPhoto;
        List<a8k> mapPhotos2;
        a8k a8kVar2;
        pd00 trailPhoto2;
        list.getClass();
        igtVar.getClass();
        list2.getClass();
        list3.getClass();
        shVar.getClass();
        this.a = z;
        this.b = z2;
        this.c = b40Var;
        this.d = l;
        this.e = j;
        this.f = str;
        this.g = l2;
        this.h = t60Var;
        this.i = z3;
        this.j = str2;
        this.k = i;
        this.l = eeiVar;
        this.m = str3;
        this.n = z4;
        this.o = str4;
        this.p = str5;
        this.q = i2;
        this.r = str6;
        this.s = str7;
        this.t = list;
        this.u = f;
        this.v = str8;
        this.w = z5;
        this.x = igtVar;
        this.y = z6;
        this.z = list2;
        this.A = list3;
        this.B = z7;
        this.C = z8;
        this.D = str9;
        this.E = shVar;
        Long lL0 = null;
        this.F = (b40Var == null || (mapPhotos2 = b40Var.getMapPhotos()) == null || (a8kVar2 = (a8k) CollectionsKt.firstOrNull(mapPhotos2)) == null || (trailPhoto2 = a8kVar2.getTrailPhoto()) == null) ? null : trailPhoto2.getLocalPath();
        if (b40Var != null && (mapPhotos = b40Var.getMapPhotos()) != null && (a8kVar = (a8k) CollectionsKt.firstOrNull(mapPhotos)) != null && (trailPhoto = a8kVar.getTrailPhoto()) != null) {
            lL0 = x2j.l0(trailPhoto.getRemoteId());
        }
        this.G = lL0;
    }

    public static ecs a(ecs ecsVar, boolean z, boolean z2, b40 b40Var, Long l, long j, String str, Long l2, t60 t60Var, boolean z3, String str2, int i, eei eeiVar, String str3, boolean z4, String str4, int i2, String str5, String str6, List list, float f, String str7, boolean z5, igt igtVar, boolean z6, List list2, List list3, boolean z7, boolean z8, String str8, int i3) {
        boolean z9 = (i3 & 1) != 0 ? ecsVar.a : z;
        boolean z10 = (i3 & 2) != 0 ? ecsVar.b : z2;
        b40 b40Var2 = (i3 & 4) != 0 ? ecsVar.c : b40Var;
        Long l3 = (i3 & 8) != 0 ? ecsVar.d : l;
        long j2 = (i3 & 16) != 0 ? ecsVar.e : j;
        String str9 = (i3 & 32) != 0 ? ecsVar.f : str;
        Long l4 = (i3 & 64) != 0 ? ecsVar.g : l2;
        t60 t60Var2 = (i3 & 128) != 0 ? ecsVar.h : t60Var;
        boolean z11 = (i3 & 256) != 0 ? ecsVar.i : z3;
        String str10 = (i3 & 512) != 0 ? ecsVar.j : str2;
        int i4 = (i3 & 1024) != 0 ? ecsVar.k : i;
        eei eeiVar2 = (i3 & 2048) != 0 ? ecsVar.l : eeiVar;
        String str11 = (i3 & 4096) != 0 ? ecsVar.m : str3;
        boolean z12 = (i3 & 8192) != 0 ? ecsVar.n : z4;
        String str12 = (i3 & 16384) != 0 ? ecsVar.o : str4;
        String str13 = ecsVar.p;
        int i5 = (65536 & i3) != 0 ? ecsVar.q : i2;
        String str14 = (131072 & i3) != 0 ? ecsVar.r : str5;
        String str15 = (262144 & i3) != 0 ? ecsVar.s : str6;
        List list4 = (524288 & i3) != 0 ? ecsVar.t : list;
        float f2 = (1048576 & i3) != 0 ? ecsVar.u : f;
        String str16 = (2097152 & i3) != 0 ? ecsVar.v : str7;
        boolean z13 = (4194304 & i3) != 0 ? ecsVar.w : z5;
        igt igtVar2 = (8388608 & i3) != 0 ? ecsVar.x : igtVar;
        boolean z14 = (16777216 & i3) != 0 ? ecsVar.y : z6;
        List list5 = (33554432 & i3) != 0 ? ecsVar.z : list2;
        List list6 = (67108864 & i3) != 0 ? ecsVar.A : list3;
        boolean z15 = (134217728 & i3) != 0 ? ecsVar.B : z7;
        boolean z16 = (268435456 & i3) != 0 ? ecsVar.C : z8;
        ecsVar.getClass();
        String str17 = (i3 & Pow2.MAX_POW2) != 0 ? ecsVar.D : str8;
        sh shVar = ecsVar.E;
        ecsVar.getClass();
        str10.getClass();
        eeiVar2.getClass();
        str11.getClass();
        str12.getClass();
        list4.getClass();
        igtVar2.getClass();
        list5.getClass();
        list6.getClass();
        shVar.getClass();
        return new ecs(z9, z10, b40Var2, l3, j2, str9, l4, t60Var2, z11, str10, i4, eeiVar2, str11, z12, str12, str13, i5, str14, str15, list4, f2, str16, z13, igtVar2, z14, list5, list6, z15, z16, str17, shVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ecs)) {
            return false;
        }
        ecs ecsVar = (ecs) obj;
        return this.a == ecsVar.a && this.b == ecsVar.b && Intrinsics.f(this.c, ecsVar.c) && Intrinsics.f(this.d, ecsVar.d) && this.e == ecsVar.e && Intrinsics.f(this.f, ecsVar.f) && Intrinsics.f(this.g, ecsVar.g) && Intrinsics.f(this.h, ecsVar.h) && this.i == ecsVar.i && this.j.equals(ecsVar.j) && this.k == ecsVar.k && this.l.equals(ecsVar.l) && this.m.equals(ecsVar.m) && this.n == ecsVar.n && this.o.equals(ecsVar.o) && this.p.equals(ecsVar.p) && this.q == ecsVar.q && this.r.equals(ecsVar.r) && this.s.equals(ecsVar.s) && Intrinsics.f(this.t, ecsVar.t) && Float.compare(this.u, ecsVar.u) == 0 && this.v.equals(ecsVar.v) && this.w == ecsVar.w && this.x == ecsVar.x && this.y == ecsVar.y && Intrinsics.f(this.z, ecsVar.z) && Intrinsics.f(this.A, ecsVar.A) && this.B == ecsVar.B && this.C == ecsVar.C && Intrinsics.f(this.D, ecsVar.D) && Intrinsics.f(this.E, ecsVar.E);
    }

    public final int hashCode() {
        int iB = jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b);
        b40 b40Var = this.c;
        int iHashCode = (iB + (b40Var == null ? 0 : b40Var.hashCode())) * 31;
        Long l = this.d;
        int iB2 = u.b((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.e);
        String str = this.f;
        int iHashCode2 = (iB2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.g;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        t60 t60Var = this.h;
        int iB3 = jg3.b(jg3.b(jg3.b(fbu.b(fbu.b(jg3.b((this.x.hashCode() + jg3.b(fbu.a(h18.b(fbu.b(fbu.a(fbu.a(d6e.a(this.q, fbu.a(fbu.a(jg3.b(fbu.a((this.l.hashCode() + d6e.a(this.k, fbu.a(jg3.b((iHashCode3 + (t60Var == null ? 0 : t60Var.hashCode())) * 31, 31, this.i), 31, this.j), 31)) * 31, 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31), 31, this.r), 31, this.s), 31, this.t), this.u, 31), 31, this.v), 31, this.w)) * 31, 31, this.y), 31, this.z), 31, this.A), 31, this.B), 31, this.C), 31, false);
        String str2 = this.D;
        return this.E.hashCode() + ((iB3 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("RecordingDetailFragmentViewState(displaySpeed=", this.a, ", isMetric=", this.b, ", map=");
        sbE.append(this.c);
        sbE.append(", mapRemoteId=");
        sbE.append(this.d);
        sbE.append(", mapLocalId=");
        jg3.j(this.e, ", mapUpdatedAt=", this.f, sbE);
        sbE.append(", mapOwnerUserRemoteId=");
        sbE.append(this.g);
        sbE.append(", trail=");
        sbE.append(this.h);
        sbE.append(", isOwnedByCurrentUser=");
        sbE.append(this.i);
        sbE.append(", title=");
        sbE.append(this.j);
        sbE.append(", routeTitleResId=");
        sbE.append(this.k);
        sbE.append(", linkedTrail=");
        sbE.append(this.l);
        sbE.append(", notes=");
        sbE.append(this.m);
        sbE.append(", isPhotosSectionVisible=");
        sbE.append(this.n);
        rr4.B(sbE, ", loadedTitle=", this.o, ", editingTemporaryTitle=", this.p);
        sbE.append(", waypointCount=");
        sbE.append(this.q);
        sbE.append(", dateText=");
        sbE.append(this.r);
        sbE.append(", activityText=");
        sbE.append(this.s);
        sbE.append(", mapPhotos=");
        sbE.append(this.t);
        sbE.append(", rating=");
        sbE.append(this.u);
        sbE.append(", reviewText=");
        sbE.append(this.v);
        sbE.append(", reviewTextVisibility=");
        sbE.append(this.w);
        sbE.append(", reviewButtonState=");
        sbE.append(this.x);
        sbE.append(", isPlusUser=");
        sbE.append(this.y);
        sbE.append(", ratingReasons=");
        sbE.append(this.z);
        sbE.append(", additionalQuestions=");
        sbE.append(this.A);
        sbE.append(", showRecapButton=");
        sbE.append(this.B);
        sbE.append(", showShareButton=");
        sbE.append(this.C);
        sbE.append(", showCropRecordingButton=false, mapAttribution=");
        sbE.append(this.D);
        sbE.append(", challengeProgressViewState=");
        sbE.append(this.E);
        sbE.append(")");
        return sbE.toString();
    }
}
