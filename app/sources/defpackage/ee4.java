package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ee4 implements rxo {
    public static final de4 Companion = new de4();
    public static final xvh[] f = {null, null, myh.a(f2i.PUBLICATION, new au1(26)), null, null};
    public final String a;
    public final String b;
    public final List c;
    public final String d;
    public final x8v e;

    public /* synthetic */ ee4(int i, String str, String str2, List list, String str3, x8v x8vVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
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
        if (!(obj instanceof ee4)) {
            return false;
        }
        ee4 ee4Var = (ee4) obj;
        return Intrinsics.f(this.a, ee4Var.a) && Intrinsics.f(this.b, ee4Var.b) && Intrinsics.f(this.c, ee4Var.c) && Intrinsics.f(this.d, ee4Var.d) && Intrinsics.f(this.e, ee4Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.c;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        x8v x8vVar = this.e;
        return iHashCode4 + (x8vVar != null ? x8vVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ChallengeCarouselSectionDto(title=", this.a, ", backgroundColor=", this.b, ", items=");
        sbW.append(this.c);
        sbW.append(", sectionId=");
        sbW.append(this.d);
        sbW.append(", eventProperties=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
