package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ya00 {
    public static final xa00 Companion = new xa00();
    public final Long a;
    public final Long b;
    public final String c;
    public final String d;
    public final Double e;
    public final String f;
    public final Integer g;
    public final Double h;
    public final Integer i;
    public final uua j;
    public final String k;
    public final udr l;
    public final ake m;
    public final ake n;
    public final q3h o;

    public /* synthetic */ ya00(int i, Long l, Long l2, String str, String str2, Double d, String str3, Integer num, Double d2, Integer num2, uua uuaVar, String str4, udr udrVar, ake akeVar, ake akeVar2, q3h q3hVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = d;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = d2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = num2;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = uuaVar;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str4;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = udrVar;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = akeVar;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = akeVar2;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = q3hVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ya00)) {
            return false;
        }
        ya00 ya00Var = (ya00) obj;
        return Intrinsics.f(this.a, ya00Var.a) && Intrinsics.f(this.b, ya00Var.b) && Intrinsics.f(this.c, ya00Var.c) && Intrinsics.f(this.d, ya00Var.d) && Intrinsics.f(this.e, ya00Var.e) && Intrinsics.f(this.f, ya00Var.f) && Intrinsics.f(this.g, ya00Var.g) && Intrinsics.f(this.h, ya00Var.h) && Intrinsics.f(this.i, ya00Var.i) && Intrinsics.f(this.j, ya00Var.j) && Intrinsics.f(this.k, ya00Var.k) && Intrinsics.f(this.l, ya00Var.l) && Intrinsics.f(this.m, ya00Var.m) && Intrinsics.f(this.n, ya00Var.n) && Intrinsics.f(this.o, ya00Var.o);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.e;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.g;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Double d2 = this.h;
        int iHashCode8 = (iHashCode7 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Integer num2 = this.i;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        uua uuaVar = this.j;
        int iHashCode10 = (iHashCode9 + (uuaVar == null ? 0 : uuaVar.hashCode())) * 31;
        String str4 = this.k;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        udr udrVar = this.l;
        int iHashCode12 = (iHashCode11 + (udrVar == null ? 0 : udrVar.hashCode())) * 31;
        ake akeVar = this.m;
        int iHashCode13 = (iHashCode12 + (akeVar == null ? 0 : akeVar.hashCode())) * 31;
        ake akeVar2 = this.n;
        int iHashCode14 = (iHashCode13 + (akeVar2 == null ? 0 : akeVar2.hashCode())) * 31;
        q3h q3hVar = this.o;
        return iHashCode14 + (q3hVar != null ? q3hVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbD = phd.d("TrailListItemDto(trailId=", this.a, ", verifiedMapId=", this.b, ", name=");
        rr4.B(sbD, this.c, ", locationLabel=", this.d, ", avgRating=");
        sbD.append(this.e);
        sbD.append(", difficulty=");
        sbD.append(this.f);
        sbD.append(", difficultyRating=");
        sbD.append(this.g);
        sbD.append(", length=");
        sbD.append(this.h);
        sbD.append(", durationMinutes=");
        sbD.append(this.i);
        sbD.append(", estimatedTimeToComplete=");
        sbD.append(this.j);
        sbD.append(", slug=");
        sbD.append(this.k);
        sbD.append(", profilePhoto=");
        sbD.append(this.l);
        sbD.append(", geoloc=");
        sbD.append(this.m);
        sbD.append(", clusterGeoloc=");
        sbD.append(this.n);
        sbD.append(", eventProperties=");
        sbD.append(this.o);
        sbD.append(")");
        return sbD.toString();
    }
}
