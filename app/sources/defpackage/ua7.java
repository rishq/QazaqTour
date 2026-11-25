package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class ua7 {
    public static final ta7 Companion = new ta7();
    public static final xvh[] j;
    public final String a;
    public final Long b;
    public final String c;
    public final String d;
    public final String e;
    public final List f;
    public final List g;
    public final List h;
    public final int i;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        j = new xvh[]{null, null, null, null, null, myh.a(f2iVar, new b97((byte) 1)), myh.a(f2iVar, new b97((byte) 2)), myh.a(f2iVar, new b97((byte) 3)), null};
    }

    public /* synthetic */ ua7(int i, String str, Long l, String str2, String str3, String str4, List list, List list2, List list3, int i2) {
        if (511 != (i & 511)) {
            waj.j0(i, 511, sa7.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = l;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = list;
        this.g = list2;
        this.h = list3;
        this.i = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ua7)) {
            return false;
        }
        ua7 ua7Var = (ua7) obj;
        return Intrinsics.f(this.a, ua7Var.a) && Intrinsics.f(this.b, ua7Var.b) && Intrinsics.f(this.c, ua7Var.c) && Intrinsics.f(this.d, ua7Var.d) && Intrinsics.f(this.e, ua7Var.e) && Intrinsics.f(this.f, ua7Var.f) && Intrinsics.f(this.g, ua7Var.g) && Intrinsics.f(this.h, ua7Var.h) && this.i == ua7Var.i;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iA = fbu.a((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.c);
        String str = this.d;
        return Integer.hashCode(this.i) + fbu.b(fbu.b(fbu.b(fbu.a((iA + (str != null ? str.hashCode() : 0)) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("CustomRouteDraft(sessionId=", this.a, ", editingMapLocalId=", this.b, ", title=");
        rr4.B(sbH, this.c, ", description=", this.d, ", activityTypeUid=");
        yjx.w(sbH, this.e, ", segments=", this.f, ", waypoints=");
        rr4.C(sbH, this.g, ", handles=", this.h, ", ringAnimationAtHandleIndex=");
        return d6e.q(sbH, ")", this.i);
    }

    public ua7(String str, Long l, String str2, String str3, String str4, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i) {
        str.getClass();
        str4.getClass();
        this.a = str;
        this.b = l;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = arrayList;
        this.g = arrayList2;
        this.h = arrayList3;
        this.i = i;
    }
}
