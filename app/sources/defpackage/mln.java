package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class mln {
    public static final lkn Companion = new lkn();
    public static final xvh[] e = {null, myh.a(f2i.PUBLICATION, new c3n(2)), null, null};
    public final Long a;
    public final List b;
    public final rkn c;
    public final xkn d;

    public /* synthetic */ mln(int i, Long l, List list, rkn rknVar, xkn xknVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = rknVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = xknVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mln)) {
            return false;
        }
        mln mlnVar = (mln) obj;
        return Intrinsics.f(this.a, mlnVar.a) && Intrinsics.f(this.b, mlnVar.b) && Intrinsics.f(this.c, mlnVar.c) && Intrinsics.f(this.d, mlnVar.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        rkn rknVar = this.c;
        int iHashCode3 = (iHashCode2 + (rknVar == null ? 0 : rknVar.hashCode())) * 31;
        xkn xknVar = this.d;
        return iHashCode3 + (xknVar != null ? xknVar.hashCode() : 0);
    }

    public final String toString() {
        return "ObservationApiResponse(id=" + this.a + ", suggestions=" + this.b + ", details=" + this.c + ", metadata=" + this.d + ")";
    }
}
