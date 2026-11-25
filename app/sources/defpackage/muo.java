package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class muo {
    public final String a;
    public final String b;
    public final np4 c;
    public final u8v d;

    public muo(String str, String str2, np4 np4Var, u8v u8vVar) {
        this.a = str;
        this.b = str2;
        this.c = np4Var;
        this.d = u8vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof muo)) {
            return false;
        }
        muo muoVar = (muo) obj;
        return this.a.equals(muoVar.a) && Intrinsics.f(this.b, muoVar.b) && this.c.equals(muoVar.c) && Intrinsics.f(this.d, muoVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        u8v u8vVar = this.d;
        return iHashCode2 + (u8vVar != null ? u8vVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Content(title=", this.a, ", subtitle=", this.b, ", clickAction=");
        sbW.append(this.c);
        sbW.append(", eventProperties=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
