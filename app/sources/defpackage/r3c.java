package defpackage;

import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class r3c implements p73, svb {
    public final List b;
    public final List c;
    public final List d;
    public final nsb e;
    public final boolean f;
    public final msw g;
    public final s0d h;
    public final boolean i;
    public final boolean j;
    public final List k;
    public final Map l;
    public final iap m;
    public final svb n;
    public final boolean o;
    public final boolean p;
    public final lxm q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public final h230 v;
    public final q4s w;
    public final ft00 x;
    public final v6d y;

    public r3c(List list, List list2, List list3, nsb nsbVar, boolean z, msw mswVar, s0d s0dVar, boolean z2, boolean z3, List list4, Map map, iap iapVar, svb svbVar, boolean z4, boolean z5, lxm lxmVar, boolean z6, boolean z7, boolean z8, boolean z9, h230 h230Var, q4s q4sVar, ft00 ft00Var, v6d v6dVar) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        map.getClass();
        iapVar.getClass();
        lxmVar.getClass();
        h230Var.getClass();
        v6dVar.getClass();
        this.b = list;
        this.c = list2;
        this.d = list3;
        this.e = nsbVar;
        this.f = z;
        this.g = mswVar;
        this.h = s0dVar;
        this.i = z2;
        this.j = z3;
        this.k = list4;
        this.l = map;
        this.m = iapVar;
        this.n = svbVar;
        this.o = z4;
        this.p = z5;
        this.q = lxmVar;
        this.r = z6;
        this.s = z7;
        this.t = z8;
        this.u = z9;
        this.v = h230Var;
        this.w = q4sVar;
        this.x = ft00Var;
        this.y = v6dVar;
    }

    public static r3c m(r3c r3cVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, nsb nsbVar, boolean z, msw mswVar, s0d s0dVar, boolean z2, boolean z3, List list, Map map, iap iapVar, svb svbVar, boolean z4, boolean z5, lxm lxmVar, boolean z6, boolean z7, boolean z8, h230 h230Var, q4s q4sVar, ft00 ft00Var, v6d v6dVar, int i) {
        List list2 = (i & 1) != 0 ? r3cVar.b : arrayList;
        List list3 = (i & 2) != 0 ? r3cVar.c : arrayList2;
        List list4 = (i & 4) != 0 ? r3cVar.d : arrayList3;
        nsb nsbVar2 = (i & 8) != 0 ? r3cVar.e : nsbVar;
        boolean z9 = (i & 16) != 0 ? r3cVar.f : z;
        msw mswVar2 = (i & 32) != 0 ? r3cVar.g : mswVar;
        s0d s0dVar2 = (i & 64) != 0 ? r3cVar.h : s0dVar;
        boolean z10 = (i & 128) != 0 ? r3cVar.i : z2;
        boolean z11 = (i & 256) != 0 ? r3cVar.j : z3;
        List list5 = (i & 512) != 0 ? r3cVar.k : list;
        Map map2 = (i & 1024) != 0 ? r3cVar.l : map;
        iap iapVar2 = (i & 2048) != 0 ? r3cVar.m : iapVar;
        r3cVar.getClass();
        svb svbVar2 = (i & 8192) != 0 ? r3cVar.n : svbVar;
        boolean z12 = (i & 16384) != 0 ? r3cVar.o : z4;
        boolean z13 = (i & 32768) != 0 ? r3cVar.p : z5;
        lxm lxmVar2 = (i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? r3cVar.q : lxmVar;
        boolean z14 = (i & 131072) != 0 ? r3cVar.r : z6;
        boolean z15 = (i & 262144) != 0 ? r3cVar.s : z7;
        boolean z16 = (i & 524288) != 0 ? r3cVar.t : true;
        boolean z17 = (i & ByteChannelKt.CHANNEL_MAX_SIZE) != 0 ? r3cVar.u : z8;
        h230 h230Var2 = (i & 2097152) != 0 ? r3cVar.v : h230Var;
        q4s q4sVar2 = (i & 4194304) != 0 ? r3cVar.w : q4sVar;
        ft00 ft00Var2 = (i & 8388608) != 0 ? r3cVar.x : ft00Var;
        v6d v6dVar2 = (i & 16777216) != 0 ? r3cVar.y : v6dVar;
        r3cVar.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        nsbVar2.getClass();
        list5.getClass();
        map2.getClass();
        iapVar2.getClass();
        svbVar2.getClass();
        lxmVar2.getClass();
        h230Var2.getClass();
        v6dVar2.getClass();
        return new r3c(list2, list3, list4, nsbVar2, z9, mswVar2, s0dVar2, z10, z11, list5, map2, iapVar2, svbVar2, z12, z13, lxmVar2, z14, z15, z16, z17, h230Var2, q4sVar2, ft00Var2, v6dVar2);
    }

    @Override // defpackage.svb
    public final boolean c() {
        return this.n.c();
    }

    @Override // defpackage.svb
    public final boolean d() {
        return this.n.d();
    }

    @Override // defpackage.svb
    public final svb e(Function1 function1) {
        return this.n.e(function1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r3c)) {
            return false;
        }
        r3c r3cVar = (r3c) obj;
        return Intrinsics.f(this.b, r3cVar.b) && Intrinsics.f(this.c, r3cVar.c) && Intrinsics.f(this.d, r3cVar.d) && this.e.equals(r3cVar.e) && this.f == r3cVar.f && this.g.equals(r3cVar.g) && this.h.equals(r3cVar.h) && this.i == r3cVar.i && this.j == r3cVar.j && Intrinsics.f(this.k, r3cVar.k) && Intrinsics.f(this.l, r3cVar.l) && Intrinsics.f(this.m, r3cVar.m) && this.n.equals(r3cVar.n) && this.o == r3cVar.o && this.p == r3cVar.p && Intrinsics.f(this.q, r3cVar.q) && this.r == r3cVar.r && this.s == r3cVar.s && this.t == r3cVar.t && this.u == r3cVar.u && Intrinsics.f(this.v, r3cVar.v) && Intrinsics.f(this.w, r3cVar.w) && Intrinsics.f(this.x, r3cVar.x) && Intrinsics.f(this.y, r3cVar.y);
    }

    @Override // defpackage.svb
    public final boolean f() {
        return this.n.f();
    }

    public final int hashCode() {
        int iHashCode = (this.v.hashCode() + jg3.b(jg3.b(jg3.b(jg3.b((this.q.hashCode() + jg3.b(jg3.b((this.n.hashCode() + jg3.b((this.m.hashCode() + yjx.a(fbu.b(jg3.b(jg3.b((this.h.hashCode() + ((this.g.hashCode() + jg3.b((this.e.hashCode() + fbu.b(fbu.b(this.b.hashCode() * 31, 31, this.c), 31, this.d)) * 31, 31, this.f)) * 31)) * 31, 31, this.i), 31, this.j), 31, this.k), 31, this.l)) * 31, 31, true)) * 31, 31, this.o), 31, this.p)) * 31, 31, this.r), 31, this.s), 31, this.t), 31, this.u)) * 31;
        q4s q4sVar = this.w;
        int iHashCode2 = (iHashCode + (q4sVar == null ? 0 : q4sVar.hashCode())) * 31;
        ft00 ft00Var = this.x;
        return this.y.hashCode() + ((iHashCode2 + (ft00Var != null ? ft00Var.hashCode() : 0)) * 31);
    }

    @Override // defpackage.svb
    public final boolean j() {
        return this.n.j();
    }

    @Override // defpackage.svb
    public final boolean k() {
        return this.n.k();
    }

    public final r3c n(Function1 function1) {
        return m(this, null, null, null, null, false, null, null, false, false, null, null, null, this.n.e(function1), false, false, null, false, false, false, null, null, null, null, 33546239);
    }

    public final String toString() {
        StringBuilder sbX = rr4.x("ExploreViewState(unifiedListResults=", ", currentTrailResults=", ", currentParkResults=", this.b, this.c);
        sbX.append(this.d);
        sbX.append(", searchResultSummary=");
        sbX.append(this.e);
        sbX.append(", shouldResetScrollPosition=");
        sbX.append(this.f);
        sbX.append(", sortState=");
        sbX.append(this.g);
        sbX.append(", filterSheetState=");
        sbX.append(this.h);
        sbX.append(", isSearchExpandable=");
        sbX.append(this.i);
        sbX.append(", isPlaceInBounds=");
        sbX.append(this.j);
        sbX.append(", overFilteredFieldUidsInLoadingState=");
        sbX.append(this.k);
        sbX.append(", parkDownloads=");
        sbX.append(this.l);
        sbX.append(", parkDownloadDialog=");
        sbX.append(this.m);
        sbX.append(", enableClearParkButtonAnimation=true, stateArea=");
        sbX.append(this.n);
        sbX.append(", isFSAMVisibleEnabled=");
        sbX.append(this.o);
        sbX.append(", isOfflineModeVisible=");
        sbX.append(this.p);
        sbX.append(", networkConstraintTier=");
        sbX.append(this.q);
        sbX.append(", isSatelliteIamVisible=");
        cy3.r(", isConnectedtoTmobileSatellite=", ", isLiveshareTooltipVisible=", sbX, this.r, this.s);
        cy3.r(", isNlsDisclaimerSheetOpen=", ", welcomeToParkSheetState=", sbX, this.t, this.u);
        sbX.append(this.v);
        sbX.append(", recentTrailsViewState=");
        sbX.append(this.w);
        sbX.append(", tripAssistantBannerContext=");
        sbX.append(this.x);
        sbX.append(", flexMapDebugState=");
        sbX.append(this.y);
        sbX.append(")");
        return sbX.toString();
    }
}
