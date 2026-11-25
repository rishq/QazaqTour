package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@lmv
public final class xtw {
    public static final stw Companion = new stw();
    public static final xvh[] k;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Long e;
    public final Long f;
    public final utw g;
    public final List h;
    public final List i;
    public final List j;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        k = new xvh[]{null, null, null, null, null, null, myh.a(f2iVar, new qtw((byte) 0)), myh.a(f2iVar, new qtw((byte) 1)), myh.a(f2iVar, new qtw((byte) 2)), myh.a(f2iVar, new qtw((byte) 3))};
    }

    public /* synthetic */ xtw(int i, String str, String str2, String str3, String str4, Long l, Long l2, utw utwVar, List list, List list2, List list3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = l;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = l2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = utwVar;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = list;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = list2;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = list3;
        }
    }

    public static xtw a(xtw xtwVar, String str, Long l, utw utwVar, ArrayList arrayList, int i) {
        String str2 = xtwVar.a;
        String str3 = xtwVar.b;
        if ((i & 4) != 0) {
            str = xtwVar.c;
        }
        String str4 = str;
        String str5 = xtwVar.d;
        Long l2 = xtwVar.e;
        if ((i & 32) != 0) {
            l = xtwVar.f;
        }
        Long l3 = l;
        if ((i & 64) != 0) {
            utwVar = xtwVar.g;
        }
        return new xtw(str2, str3, str4, str5, l2, l3, utwVar, xtwVar.h, arrayList, xtwVar.j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xtw)) {
            return false;
        }
        xtw xtwVar = (xtw) obj;
        return Intrinsics.f(this.a, xtwVar.a) && Intrinsics.f(this.b, xtwVar.b) && Intrinsics.f(this.c, xtwVar.c) && Intrinsics.f(this.d, xtwVar.d) && Intrinsics.f(this.e, xtwVar.e) && Intrinsics.f(this.f, xtwVar.f) && this.g == xtwVar.g && Intrinsics.f(this.h, xtwVar.h) && Intrinsics.f(this.i, xtwVar.i) && Intrinsics.f(this.j, xtwVar.j);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.e;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        utw utwVar = this.g;
        int iHashCode7 = (iHashCode6 + (utwVar == null ? 0 : utwVar.hashCode())) * 31;
        List list = this.h;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.i;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.j;
        return iHashCode9 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Span(traceId=", this.a, ", spanId=", this.b, ", parentSpanId=");
        rr4.B(sbW, this.c, ", name=", this.d, ", startTimeNanos=");
        coi.t(sbW, this.e, ", endTimeNanos=", this.f, ", status=");
        sbW.append(this.g);
        sbW.append(", events=");
        sbW.append(this.h);
        sbW.append(", attributes=");
        sbW.append(this.i);
        sbW.append(", links=");
        sbW.append(this.j);
        sbW.append(")");
        return sbW.toString();
    }

    public xtw(String str, String str2, String str3, String str4, Long l, Long l2, utw utwVar, List list, List list2, List list3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = l;
        this.f = l2;
        this.g = utwVar;
        this.h = list;
        this.i = list2;
        this.j = list3;
    }
}
