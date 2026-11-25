package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class d8f implements rxo {
    public static final c8f Companion = new c8f();
    public static final xvh[] e = {null, myh.a(f2i.PUBLICATION, new a7f(5)), null, null};
    public final String a;
    public final List b;
    public final String c;
    public final x8v d;

    public /* synthetic */ d8f(int i, String str, List list, String str2, x8v x8vVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = x8vVar;
        }
    }

    @Override // defpackage.rxo
    public final String a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d8f)) {
            return false;
        }
        d8f d8fVar = (d8f) obj;
        return Intrinsics.f(this.a, d8fVar.a) && Intrinsics.f(this.b, d8fVar.b) && Intrinsics.f(this.c, d8fVar.c) && Intrinsics.f(this.d, d8fVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        x8v x8vVar = this.d;
        return iHashCode3 + (x8vVar != null ? x8vVar.hashCode() : 0);
    }

    public final String toString() {
        return "GroupSectionDto(title=" + this.a + ", items=" + this.b + ", sectionId=" + this.c + ", eventProperties=" + this.d + ")";
    }
}
