package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t8v implements u8v {
    public final String a;
    public final Long b;
    public final String c;
    public final List d;

    public t8v(String str, Long l, String str2, List list) {
        this.a = str;
        this.b = l;
        this.c = str2;
        this.d = list;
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
        if (!(obj instanceof t8v)) {
            return false;
        }
        t8v t8vVar = (t8v) obj;
        return Intrinsics.f(this.a, t8vVar.a) && Intrinsics.f(this.b, t8vVar.b) && Intrinsics.f(this.c, t8vVar.c) && Intrinsics.f(this.d, t8vVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.d;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("Section(sectionType=", this.a, ", sectionIndex=", this.b, ", detailedSectionType=");
        sbH.append(this.c);
        sbH.append(", itemTypes=");
        sbH.append(this.d);
        sbH.append(")");
        return sbH.toString();
    }
}
