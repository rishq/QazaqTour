package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o8x implements thy {
    public final String b;
    public final String c;
    public final String d;

    public o8x(String str, String str2, String str3) {
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    @Override // defpackage.thy
    public final String G() {
        return thy.H(this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o8x)) {
            return false;
        }
        o8x o8xVar = (o8x) obj;
        return Intrinsics.f(this.b, o8xVar.b) && this.c.equals(o8xVar.c) && Intrinsics.f(this.d, o8xVar.d);
    }

    @Override // defpackage.thy
    public final String getName() {
        return "statusbadge_component";
    }

    public final int hashCode() {
        String str = this.b;
        int iA = fbu.a((str == null ? 0 : str.hashCode()) * 31, 31, this.c);
        String str2 = this.d;
        return iA + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return u.p(rr4.w("StatusBadgeTestTagParams(text=", this.b, ", variant=", this.c, ", additionalContext="), this.d, ")");
    }
}
