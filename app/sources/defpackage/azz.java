package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class azz {
    public final mvz a;
    public final mvz b;
    public final String c;
    public final String d;

    public azz(mvz mvzVar, mvz mvzVar2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = mvzVar;
        this.b = mvzVar2;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof azz)) {
            return false;
        }
        azz azzVar = (azz) obj;
        return Intrinsics.f(this.a, azzVar.a) && Intrinsics.f(this.b, azzVar.b) && Intrinsics.f(this.c, azzVar.c) && Intrinsics.f(this.d, azzVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        mvz mvzVar = this.b;
        return this.d.hashCode() + fbu.a((iHashCode + (mvzVar == null ? 0 : mvzVar.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailDetailsPreviewAndPhotoTourCardsViewState(previewCard=");
        sb.append(this.a);
        sb.append(", photoTourCard=");
        sb.append(this.b);
        sb.append(", trailName=");
        return rr4.r(sb, this.c, ", location=", this.d, ")");
    }
}
