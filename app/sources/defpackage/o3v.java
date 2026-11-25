package defpackage;

import com.qazaqtour.model.filter.Filter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o3v implements y3v {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Filter f;

    public o3v(String str, String str2, String str3, String str4, String str5, Filter filter) {
        d6e.y(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = filter;
    }

    @Override // defpackage.y3v
    public final String a() {
        return this.c;
    }

    @Override // defpackage.y3v
    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3v)) {
            return false;
        }
        o3v o3vVar = (o3v) obj;
        return Intrinsics.f(this.a, o3vVar.a) && Intrinsics.f(this.b, o3vVar.b) && Intrinsics.f(this.c, o3vVar.c) && Intrinsics.f(this.d, o3vVar.d) && Intrinsics.f(this.e, o3vVar.e) && Intrinsics.f(this.f, o3vVar.f);
    }

    @Override // defpackage.y3v
    public final String getName() {
        return this.a;
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Filter filter = this.f;
        return iHashCode2 + (filter != null ? filter.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Filter(name=", this.a, ", highlightedName=", this.b, ", objectId=");
        rr4.B(sbW, this.c, ", queryId=", this.d, ", filterAttribute=");
        sbW.append(this.e);
        sbW.append(", filter=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ o3v(String str, String str2, String str3, String str4) {
        this(str, str2, str3, null, str4, null);
    }
}
