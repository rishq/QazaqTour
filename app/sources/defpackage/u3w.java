package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u3w {
    public final String a;
    public final String b;
    public final String c;
    public final x8g d;
    public final ufx e;

    public u3w(String str, String str2, String str3, x8g x8gVar, ufx ufxVar) {
        d6e.y(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = x8gVar;
        this.e = ufxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u3w)) {
            return false;
        }
        u3w u3wVar = (u3w) obj;
        return Intrinsics.f(this.a, u3wVar.a) && Intrinsics.f(this.b, u3wVar.b) && Intrinsics.f(this.c, u3wVar.c) && Intrinsics.f(this.d, u3wVar.d) && Intrinsics.f(this.e, u3wVar.e);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        x8g x8gVar = this.d;
        int iHashCode = (iA + (x8gVar == null ? 0 : x8gVar.hashCode())) * 31;
        ufx ufxVar = this.e;
        return iHashCode + (ufxVar != null ? ufxVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ShareableInfoCardViewState(title=", this.a, ", label=", this.b, ", description=");
        sbW.append(this.c);
        sbW.append(", icon=");
        sbW.append(this.d);
        sbW.append(", iconTint=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
