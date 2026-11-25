package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class fuo {
    public static final cuo Companion = new cuo();
    public final Integer a;
    public final Integer b;
    public final Boolean c;
    public final String d;
    public final String e;

    public /* synthetic */ fuo(int i, Integer num, Integer num2, Boolean bool, String str, String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = bool;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fuo)) {
            return false;
        }
        fuo fuoVar = (fuo) obj;
        return Intrinsics.f(this.a, fuoVar.a) && Intrinsics.f(this.b, fuoVar.b) && Intrinsics.f(this.c, fuoVar.c) && Intrinsics.f(this.d, fuoVar.d) && Intrinsics.f(this.e, fuoVar.e);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PageInfo(itemCount=");
        sb.append(this.a);
        sb.append(", totalItemCount=");
        sb.append(this.b);
        sb.append(", hasNextPage=");
        phd.m(sb, this.c, ", prevCursor=", this.d, ", nextCursor=");
        return u.p(sb, this.e, ")");
    }
}
