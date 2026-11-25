package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lvo implements svo {
    public final String a;
    public final u8v b;
    public final np4 c;
    public final qc5 d;

    public lvo(String str, u8v u8vVar, np4 np4Var, qc5 qc5Var) {
        str.getClass();
        this.a = str;
        this.b = u8vVar;
        this.c = np4Var;
        this.d = qc5Var;
    }

    @Override // defpackage.svo
    public final u8v b() {
        return this.b;
    }

    @Override // defpackage.svo
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lvo)) {
            return false;
        }
        lvo lvoVar = (lvo) obj;
        return Intrinsics.f(this.a, lvoVar.a) && Intrinsics.f(this.b, lvoVar.b) && this.c.equals(lvoVar.c) && this.d.equals(lvoVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        u8v u8vVar = this.b;
        return this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (u8vVar == null ? 0 : u8vVar.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "MembershipBanner(sectionId=" + a9v.a(this.a) + ", eventProperties=" + this.b + ", clickAction=" + this.c + ", viewState=" + this.d + ")";
    }
}
