package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hdw implements thy {
    public final String b;
    public final int c;
    public final String d;

    public hdw(String str, int i, String str2) {
        str.getClass();
        this.b = str;
        this.c = i;
        this.d = str2;
    }

    @Override // defpackage.thy
    public final String G() {
        return thy.H(this.b, String.valueOf(this.c), this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hdw)) {
            return false;
        }
        hdw hdwVar = (hdw) obj;
        return Intrinsics.f(this.b, hdwVar.b) && this.c == hdwVar.c && this.d.equals(hdwVar.d);
    }

    @Override // defpackage.thy
    public final String getName() {
        return "chip_component";
    }

    public final int hashCode() {
        return this.d.hashCode() + d6e.a(this.c, this.b.hashCode() * 31, 31);
    }

    public final String toString() {
        return u.p(u.s(this.c, "ChipTestTagParams(label=", this.b, ", position=", ", additionalContext="), this.d, ")");
    }
}
