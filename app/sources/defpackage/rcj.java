package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@lmv
public final class rcj {
    public static final qcj Companion = new qcj();
    public static final xvh[] h = {null, null, null, null, myh.a(f2i.PUBLICATION, new v5j((byte) 6)), null, null};
    public final Long a;
    public final Integer b;
    public final String c;
    public final String d;
    public final List e;
    public final String f;
    public final String g;

    public /* synthetic */ rcj(int i, Long l, Integer num, String str, String str2, List list, String str3, String str4) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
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
            this.e = list;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rcj)) {
            return false;
        }
        rcj rcjVar = (rcj) obj;
        return Intrinsics.f(this.a, rcjVar.a) && Intrinsics.f(this.b, rcjVar.b) && Intrinsics.f(this.c, rcjVar.c) && Intrinsics.f(this.d, rcjVar.d) && Intrinsics.f(this.e, rcjVar.e) && Intrinsics.f(this.f, rcjVar.f) && Intrinsics.f(this.g, rcjVar.g);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.e;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Log(timeUnixNano=");
        sb.append(this.a);
        sb.append(", severityNumber=");
        sb.append(this.b);
        sb.append(", severityText=");
        rr4.B(sb, this.c, ", body=", this.d, ", attributes=");
        sb.append(this.e);
        sb.append(", traceId=");
        sb.append(this.f);
        sb.append(", spanId=");
        return u.p(sb, this.g, ")");
    }

    public rcj(Long l, Integer num, String str, String str2, ArrayList arrayList, String str3, String str4) {
        this.a = l;
        this.b = num;
        this.c = str;
        this.d = str2;
        this.e = arrayList;
        this.f = str3;
        this.g = str4;
    }
}
