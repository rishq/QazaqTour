package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dn10 {
    public final String a;
    public final np4 b;
    public final u8v c;

    public dn10(String str, np4 np4Var, u8v u8vVar) {
        this.a = str;
        this.b = np4Var;
        this.c = u8vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dn10)) {
            return false;
        }
        dn10 dn10Var = (dn10) obj;
        return this.a.equals(dn10Var.a) && this.b.equals(dn10Var.b) && Intrinsics.f(this.c, dn10Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        u8v u8vVar = this.c;
        return iHashCode + (u8vVar == null ? 0 : u8vVar.hashCode());
    }

    public final String toString() {
        return "UpsellPayload(sectionId=" + a9v.a(this.a) + ", clickAction=" + this.b + ", eventProperties=" + this.c + ")";
    }
}
