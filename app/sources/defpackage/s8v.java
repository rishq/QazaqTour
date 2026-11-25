package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s8v implements u8v {
    public final String a;
    public final Long b;
    public final String c;
    public final List d;
    public final String e;

    public s8v(String str, Long l, String str2, List list, String str3) {
        this.a = str;
        this.b = l;
        this.c = str2;
        this.d = list;
        this.e = str3;
    }

    @Override // defpackage.u8v
    public final String a() {
        return this.a;
    }

    @Override // defpackage.u8v
    public final List b() {
        return this.d;
    }

    @Override // defpackage.u8v
    public final Long c() {
        return this.b;
    }

    @Override // defpackage.u8v
    public final String d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s8v)) {
            return false;
        }
        s8v s8vVar = (s8v) obj;
        return Intrinsics.f(this.a, s8vVar.a) && Intrinsics.f(this.b, s8vVar.b) && Intrinsics.f(this.c, s8vVar.c) && Intrinsics.f(this.d, s8vVar.d) && Intrinsics.f(this.e, s8vVar.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.d;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.e;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("Item(sectionType=", this.a, ", sectionIndex=", this.b, ", detailedSectionType=");
        yjx.w(sbH, this.c, ", itemTypes=", this.d, ", itemSlug=");
        return u.p(sbH, this.e, ")");
    }
}
