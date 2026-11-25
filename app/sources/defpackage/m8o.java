package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class m8o implements rxo {
    public static final l8o Companion = new l8o();
    public final String a;
    public final String b;
    public final String c;
    public final x8v d;

    public /* synthetic */ m8o(int i, String str, String str2, String str3, x8v x8vVar) {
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
            this.c = str3;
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
        if (!(obj instanceof m8o)) {
            return false;
        }
        m8o m8oVar = (m8o) obj;
        return Intrinsics.f(this.a, m8oVar.a) && Intrinsics.f(this.b, m8oVar.b) && Intrinsics.f(this.c, m8oVar.c) && Intrinsics.f(this.d, m8oVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        x8v x8vVar = this.d;
        return iHashCode3 + (x8vVar != null ? x8vVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("OnePercentForThePlanetCardSectionDto(title=", this.a, ", subtitle=", this.b, ", sectionId=");
        sbW.append(this.c);
        sbW.append(", eventProperties=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
