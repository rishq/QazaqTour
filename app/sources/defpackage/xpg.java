package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xpg implements dqg {
    public final String a;
    public final String b;
    public final lyw c;

    public xpg(String str, String str2, lyw lywVar) {
        this.a = str;
        this.b = str2;
        this.c = lywVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xpg)) {
            return false;
        }
        xpg xpgVar = (xpg) obj;
        return this.a.equals(xpgVar.a) && Intrinsics.f(this.b, xpgVar.b) && Intrinsics.f(this.c, xpgVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        lyw lywVar = this.c;
        return iHashCode2 + (lywVar != null ? lywVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("HeaderContentSection(titleRichText=", this.a, ", paragraphText=", this.b, ", sponsoredComponent=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
