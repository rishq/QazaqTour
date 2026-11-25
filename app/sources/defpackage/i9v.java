package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i9v implements thy {
    public final String b;
    public final String c;

    public i9v(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    @Override // defpackage.thy
    public final String G() {
        return thy.H(this.b, this.c, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i9v)) {
            return false;
        }
        i9v i9vVar = (i9v) obj;
        return Intrinsics.f(this.b, i9vVar.b) && Intrinsics.f(this.c, i9vVar.c);
    }

    @Override // defpackage.thy
    public final String getName() {
        return "sectionmessage_component";
    }

    public final int hashCode() {
        String str = this.b;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.c;
        return (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return u.k("SectionMessageTestTagParams(text=", this.b, ", title=", this.c, ", additionalContext=null)");
    }
}
