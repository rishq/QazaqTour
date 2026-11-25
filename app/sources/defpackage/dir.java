package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class dir implements rxo {
    public static final cir Companion = new cir();
    public static final xvh[] i = {myh.a(f2i.PUBLICATION, new ryp(23)), null, null, null, null, null, null, null};
    public final gir a;
    public final Integer b;
    public final Integer c;
    public final String d;
    public final String e;
    public final Float f;
    public final String g;
    public final x8v h;

    public /* synthetic */ dir(int i2, gir girVar, Integer num, Integer num2, String str, String str2, Float f, String str3, x8v x8vVar) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = girVar;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = num2;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = f;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = str3;
        }
        if ((i2 & 128) == 0) {
            this.h = null;
        } else {
            this.h = x8vVar;
        }
    }

    @Override // defpackage.rxo
    public final String a() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dir)) {
            return false;
        }
        dir dirVar = (dir) obj;
        return this.a == dirVar.a && Intrinsics.f(this.b, dirVar.b) && Intrinsics.f(this.c, dirVar.c) && Intrinsics.f(this.d, dirVar.d) && Intrinsics.f(this.e, dirVar.e) && Intrinsics.f(this.f, dirVar.f) && Intrinsics.f(this.g, dirVar.g) && Intrinsics.f(this.h, dirVar.h);
    }

    public final int hashCode() {
        gir girVar = this.a;
        int iHashCode = (girVar == null ? 0 : girVar.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.f;
        int iHashCode6 = (iHashCode5 + (f == null ? 0 : f.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        x8v x8vVar = this.h;
        return iHashCode7 + (x8vVar != null ? x8vVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressTrackerSectionDto(state=");
        sb.append(this.a);
        sb.append(", current=");
        sb.append(this.b);
        sb.append(", target=");
        h18.r(sb, this.c, ", label=", this.d, ", trailingLabel=");
        sb.append(this.e);
        sb.append(", progressFraction=");
        sb.append(this.f);
        sb.append(", sectionId=");
        sb.append(this.g);
        sb.append(", eventProperties=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
