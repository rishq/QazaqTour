package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class bb00 implements rxo {
    public static final ab00 Companion = new ab00();
    public static final xvh[] f = {null, null, myh.a(f2i.PUBLICATION, new e3z(22)), null, null};
    public final Boolean a;
    public final Boolean b;
    public final List c;
    public final String d;
    public final x8v e;

    public /* synthetic */ bb00(int i, Boolean bool, Boolean bool2, List list, String str, x8v x8vVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = x8vVar;
        }
    }

    @Override // defpackage.rxo
    public final String a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bb00)) {
            return false;
        }
        bb00 bb00Var = (bb00) obj;
        return Intrinsics.f(this.a, bb00Var.a) && Intrinsics.f(this.b, bb00Var.b) && Intrinsics.f(this.c, bb00Var.c) && Intrinsics.f(this.d, bb00Var.d) && Intrinsics.f(this.e, bb00Var.e);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.b;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List list = this.c;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        x8v x8vVar = this.e;
        return iHashCode4 + (x8vVar != null ? x8vVar.hashCode() : 0);
    }

    public final String toString() {
        return "TrailListSectionDto(ranked=" + this.a + ", showMap=" + this.b + ", trails=" + this.c + ", sectionId=" + this.d + ", eventProperties=" + this.e + ")";
    }
}
