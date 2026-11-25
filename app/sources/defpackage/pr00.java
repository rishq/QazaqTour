package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class pr00 {
    public static final or00 Companion = new or00();
    public final String a;
    public final Long b;
    public final Long c;

    public /* synthetic */ pr00(int i, Long l, Long l2, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = l2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pr00)) {
            return false;
        }
        pr00 pr00Var = (pr00) obj;
        return Intrinsics.f(this.a, pr00Var.a) && Intrinsics.f(this.b, pr00Var.b) && Intrinsics.f(this.c, pr00Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.c;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return h18.m(hza.h("TrendingTopSightPhotosEventPropertiesDto(pageSlug=", this.a, ", photoCount=", this.b, ", trailCount="), this.c, ")");
    }
}
