package defpackage;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@lmv
public final class mys {
    public static final xvh[] C;
    public static final lys Companion = new lys();
    public final Float A;
    public final wp20 B;
    public final Integer a;
    public final Set b;
    public final Set c;
    public final Set d;
    public final i910 e;
    public final cym f;
    public final dtv g;
    public final dfj h;
    public final vqy i;
    public final v88 j;
    public final tih k;
    public final Boolean l;
    public final ho1 m;
    public final jy2 n;
    public final Integer o;
    public final tym p;
    public final Float q;
    public final Float r;
    public final Boolean s;
    public final dco t;
    public final Float u;
    public final Float v;
    public final Float w;
    public final Float x;
    public final k620 y;
    public final Float z;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        C = new xvh[]{null, myh.a(f2iVar, new lws((byte) 3)), myh.a(f2iVar, new lws((byte) 4)), myh.a(f2iVar, new lws((byte) 5)), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    }

    public /* synthetic */ mys(int i, Integer num, Set set, Set set2, Set set3, i910 i910Var, cym cymVar, dtv dtvVar, dfj dfjVar, vqy vqyVar, v88 v88Var, tih tihVar, Boolean bool, ho1 ho1Var, jy2 jy2Var, Integer num2, tym tymVar, Float f, Float f2, Boolean bool2, dco dcoVar, Float f3, Float f4, Float f5, Float f6, k620 k620Var, Float f7, Float f8, wp20 wp20Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = set;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = set2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = set3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = i910Var;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = cymVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = dtvVar;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = dfjVar;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = vqyVar;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = v88Var;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = tihVar;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = bool;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = ho1Var;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = jy2Var;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = num2;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = tymVar;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = f;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = f2;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = bool2;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = dcoVar;
        }
        if ((1048576 & i) == 0) {
            this.u = null;
        } else {
            this.u = f3;
        }
        if ((2097152 & i) == 0) {
            this.v = null;
        } else {
            this.v = f4;
        }
        if ((4194304 & i) == 0) {
            this.w = null;
        } else {
            this.w = f5;
        }
        if ((8388608 & i) == 0) {
            this.x = null;
        } else {
            this.x = f6;
        }
        if ((16777216 & i) == 0) {
            this.y = null;
        } else {
            this.y = k620Var;
        }
        if ((33554432 & i) == 0) {
            this.z = null;
        } else {
            this.z = f7;
        }
        if ((67108864 & i) == 0) {
            this.A = null;
        } else {
            this.A = f8;
        }
        if ((i & 134217728) == 0) {
            this.B = null;
        } else {
            this.B = wp20Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mys)) {
            return false;
        }
        mys mysVar = (mys) obj;
        return Intrinsics.f(this.a, mysVar.a) && Intrinsics.f(this.b, mysVar.b) && Intrinsics.f(this.c, mysVar.c) && Intrinsics.f(this.d, mysVar.d) && Intrinsics.f(this.e, mysVar.e) && Intrinsics.f(this.f, mysVar.f) && Intrinsics.f(this.g, mysVar.g) && Intrinsics.f(this.h, mysVar.h) && Intrinsics.f(this.i, mysVar.i) && Intrinsics.f(this.j, mysVar.j) && Intrinsics.f(this.k, mysVar.k) && Intrinsics.f(this.l, mysVar.l) && Intrinsics.f(this.m, mysVar.m) && Intrinsics.f(this.n, mysVar.n) && Intrinsics.f(this.o, mysVar.o) && Intrinsics.f(this.p, mysVar.p) && Intrinsics.f(this.q, mysVar.q) && Intrinsics.f(this.r, mysVar.r) && Intrinsics.f(this.s, mysVar.s) && Intrinsics.f(this.t, mysVar.t) && Intrinsics.f(this.u, mysVar.u) && Intrinsics.f(this.v, mysVar.v) && Intrinsics.f(this.w, mysVar.w) && Intrinsics.f(this.x, mysVar.x) && Intrinsics.f(this.y, mysVar.y) && Intrinsics.f(this.z, mysVar.z) && Intrinsics.f(this.A, mysVar.A) && Intrinsics.f(this.B, mysVar.B);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Set set = this.b;
        int iHashCode2 = (iHashCode + (set == null ? 0 : set.hashCode())) * 31;
        Set set2 = this.c;
        int iHashCode3 = (iHashCode2 + (set2 == null ? 0 : set2.hashCode())) * 31;
        Set set3 = this.d;
        int iHashCode4 = (iHashCode3 + (set3 == null ? 0 : set3.hashCode())) * 31;
        i910 i910Var = this.e;
        int iHashCode5 = (iHashCode4 + (i910Var == null ? 0 : i910Var.hashCode())) * 31;
        cym cymVar = this.f;
        int iHashCode6 = (iHashCode5 + (cymVar == null ? 0 : cymVar.hashCode())) * 31;
        dtv dtvVar = this.g;
        int iHashCode7 = (iHashCode6 + (dtvVar == null ? 0 : dtvVar.hashCode())) * 31;
        dfj dfjVar = this.h;
        int iHashCode8 = (iHashCode7 + (dfjVar == null ? 0 : dfjVar.hashCode())) * 31;
        vqy vqyVar = this.i;
        int iHashCode9 = (iHashCode8 + (vqyVar == null ? 0 : vqyVar.hashCode())) * 31;
        v88 v88Var = this.j;
        int iHashCode10 = (iHashCode9 + (v88Var == null ? 0 : v88Var.hashCode())) * 31;
        tih tihVar = this.k;
        int iHashCode11 = (iHashCode10 + (tihVar == null ? 0 : tihVar.hashCode())) * 31;
        Boolean bool = this.l;
        int iHashCode12 = (iHashCode11 + (bool == null ? 0 : bool.hashCode())) * 31;
        ho1 ho1Var = this.m;
        int iHashCode13 = (iHashCode12 + (ho1Var == null ? 0 : ho1Var.hashCode())) * 31;
        jy2 jy2Var = this.n;
        int iHashCode14 = (iHashCode13 + (jy2Var == null ? 0 : jy2Var.hashCode())) * 31;
        Integer num2 = this.o;
        int iHashCode15 = (iHashCode14 + (num2 == null ? 0 : num2.hashCode())) * 31;
        tym tymVar = this.p;
        int iHashCode16 = (iHashCode15 + (tymVar == null ? 0 : tymVar.hashCode())) * 31;
        Float f = this.q;
        int iHashCode17 = (iHashCode16 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.r;
        int iHashCode18 = (iHashCode17 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Boolean bool2 = this.s;
        int iHashCode19 = (iHashCode18 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        dco dcoVar = this.t;
        int iHashCode20 = (iHashCode19 + (dcoVar == null ? 0 : dcoVar.hashCode())) * 31;
        Float f3 = this.u;
        int iHashCode21 = (iHashCode20 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.v;
        int iHashCode22 = (iHashCode21 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.w;
        int iHashCode23 = (iHashCode22 + (f5 == null ? 0 : f5.hashCode())) * 31;
        Float f6 = this.x;
        int iHashCode24 = (iHashCode23 + (f6 == null ? 0 : f6.hashCode())) * 31;
        k620 k620Var = this.y;
        int iHashCode25 = (iHashCode24 + (k620Var == null ? 0 : k620Var.hashCode())) * 31;
        Float f7 = this.z;
        int iHashCode26 = (iHashCode25 + (f7 == null ? 0 : f7.hashCode())) * 31;
        Float f8 = this.A;
        int iHashCode27 = (iHashCode26 + (f8 == null ? 0 : f8.hashCode())) * 31;
        wp20 wp20Var = this.B;
        return iHashCode27 + (wp20Var != null ? wp20Var.hashCode() : 0);
    }

    public final String toString() {
        return "RemoteConfig(threshold=" + this.a + ", disabledEventAndLogPatterns=" + this.b + ", disabledUrlPatterns=" + this.c + ", networkCaptureRules=" + this.d + ", uiConfig=" + this.e + ", networkConfig=" + this.f + ", sessionConfig=" + this.g + ", logConfig=" + this.h + ", threadBlockageRemoteConfig=" + this.i + ", dataConfig=" + this.j + ", killSwitchConfig=" + this.k + ", internalExceptionCaptureEnabled=" + this.l + ", appExitInfoConfig=" + this.m + ", backgroundActivityConfig=" + this.n + ", maxUserSessionProperties=" + this.o + ", networkSpanForwardingRemoteConfig=" + this.p + ", nsfPctEnabled=" + this.q + ", traceparentInjectionPctEnabled=" + this.r + ", uiLoadInstrumentationEnabled=" + this.s + ", otelKotlinSdkConfig=" + this.t + ", pctStateCaptureEnabledV2=" + this.u + ", pctNetworkCallbackConnectivityServiceEnabled=" + this.v + ", pctNavigationStateCaptureEnabled=" + this.w + ", pctActivityProcessLifecycleTrackerEnabled=" + this.x + ", userSession=" + this.y + ", pctSmoothnessEnabled=" + this.z + ", pctScreenLoadEnabled=" + this.A + ", vitalsRemoteConfig=" + this.B + ")";
    }
}
