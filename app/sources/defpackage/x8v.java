package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class x8v {
    public static final w8v Companion = new w8v();
    public static final xvh[] g = {null, null, null, myh.a(f2i.PUBLICATION, new mcu(15)), null, null};
    public final String a;
    public final Long b;
    public final String c;
    public final List d;
    public final Long e;
    public final String f;

    public /* synthetic */ x8v(int i, String str, Long l, String str2, List list, Long l2, String str3) {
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
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = list;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = l2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x8v)) {
            return false;
        }
        x8v x8vVar = (x8v) obj;
        return Intrinsics.f(this.a, x8vVar.a) && Intrinsics.f(this.b, x8vVar.b) && Intrinsics.f(this.c, x8vVar.c) && Intrinsics.f(this.d, x8vVar.d) && Intrinsics.f(this.e, x8vVar.e) && Intrinsics.f(this.f, x8vVar.f);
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
        Long l2 = this.e;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.f;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("SectionEventPropertiesDto(sectionType=", this.a, ", sectionIndex=", this.b, ", detailedSectionType=");
        yjx.w(sbH, this.c, ", itemTypes=", this.d, ", itemCount=");
        sbH.append(this.e);
        sbH.append(", itemSlug=");
        sbH.append(this.f);
        sbH.append(")");
        return sbH.toString();
    }
}
