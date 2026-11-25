package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tpg implements dqg {
    public final String a;
    public final String b;
    public final kiy c;
    public final la6 d;

    public tpg(String str, String str2, kiy kiyVar, la6 la6Var) {
        kiyVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = kiyVar;
        this.d = la6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tpg)) {
            return false;
        }
        tpg tpgVar = (tpg) obj;
        return Intrinsics.f(this.a, tpgVar.a) && Intrinsics.f(this.b, tpgVar.b) && this.c == tpgVar.c && Intrinsics.f(this.d, tpgVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        la6 la6Var = this.d;
        return iHashCode2 + (la6Var != null ? la6Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ContentSection(title=", this.a, ", paragraph=", this.b, ", textColor=");
        sbW.append(this.c);
        sbW.append(", button=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
