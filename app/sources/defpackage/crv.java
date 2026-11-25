package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class crv {
    public static final brv Companion = new brv();
    public static final xvh[] n;
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final Map f;
    public final int g;
    public final String h;
    public final String i;
    public final grv j;
    public final grv k;
    public final boolean l;
    public final List m;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        n = new xvh[]{null, null, null, null, null, myh.a(f2iVar, new kqv((byte) 10)), null, null, null, null, null, null, myh.a(f2iVar, new kqv((byte) 11))};
    }

    public /* synthetic */ crv(int i, String str, String str2, String str3, long j, long j2, Map map, int i2, String str4, String str5, grv grvVar, grv grvVar2, boolean z, List list) {
        if (3035 != (i & 3035)) {
            waj.j0(i, 3035, arv.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        this.d = j;
        this.e = j2;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = map;
        }
        this.g = i2;
        this.h = str4;
        this.i = str5;
        this.j = grvVar;
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = grvVar2;
        }
        this.l = z;
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof crv)) {
            return false;
        }
        crv crvVar = (crv) obj;
        return Intrinsics.f(this.a, crvVar.a) && Intrinsics.f(this.b, crvVar.b) && Intrinsics.f(this.c, crvVar.c) && this.d == crvVar.d && this.e == crvVar.e && Intrinsics.f(this.f, crvVar.f) && this.g == crvVar.g && Intrinsics.f(this.h, crvVar.h) && Intrinsics.f(this.i, crvVar.i) && Intrinsics.f(this.j, crvVar.j) && Intrinsics.f(this.k, crvVar.k) && this.l == crvVar.l && Intrinsics.f(this.m, crvVar.m);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iB = u.b(u.b((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31, this.e);
        Map map = this.f;
        int iHashCode = (this.j.hashCode() + fbu.a(fbu.a(d6e.a(this.g, (iB + (map == null ? 0 : map.hashCode())) * 31, 31), 31, this.h), 31, this.i)) * 31;
        grv grvVar = this.k;
        int iB2 = jg3.b((iHashCode + (grvVar == null ? 0 : grvVar.hashCode())) * 31, 31, this.l);
        List list = this.m;
        return iB2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("SessionDataSpan(id=", this.a, ", spanName=", this.b, ", parentId=");
        sh5.t(this.d, this.c, ", startTime=", sbW);
        u.B(this.e, ", endTime=", ", metadata=", sbW);
        sbW.append(this.f);
        sbW.append(", logLevel=");
        sbW.append(this.g);
        sbW.append(", subsystem=");
        rr4.B(sbW, this.h, ", category=", this.i, ", startSource=");
        sbW.append(this.j);
        sbW.append(", endSource=");
        sbW.append(this.k);
        sbW.append(", cancelled=");
        sbW.append(this.l);
        sbW.append(", events=");
        sbW.append(this.m);
        sbW.append(")");
        return sbW.toString();
    }

    public crv(String str, String str2, String str3, long j, long j2, Map map, int i, String str4, String str5, grv grvVar, grv grvVar2, boolean z, ArrayList arrayList) {
        d6e.z(str, str2, str4, str5);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = j2;
        this.f = map;
        this.g = i;
        this.h = str4;
        this.i = str5;
        this.j = grvVar;
        this.k = grvVar2;
        this.l = z;
        this.m = arrayList;
    }
}
