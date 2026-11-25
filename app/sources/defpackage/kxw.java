package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kxw {
    public final List a;
    public final int b;
    public final String c;
    public final vok d;
    public final Boolean e;
    public final n3n f;

    public kxw(List list, int i, String str, vok vokVar, Boolean bool, n3n n3nVar) {
        list.getClass();
        this.a = list;
        this.b = i;
        this.c = str;
        this.d = vokVar;
        this.e = bool;
        this.f = n3nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kxw)) {
            return false;
        }
        kxw kxwVar = (kxw) obj;
        return Intrinsics.f(this.a, kxwVar.a) && this.b == kxwVar.b && Intrinsics.f(this.c, kxwVar.c) && this.d == kxwVar.d && this.e.equals(kxwVar.e) && this.f.equals(kxwVar.f);
    }

    public final int hashCode() {
        int iA = d6e.a(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        vok vokVar = this.d;
        return Boolean.hashCode(false) + cy3.c(this.e, (iHashCode + (vokVar == null ? 0 : vokVar.hashCode())) * 31, 961);
    }

    public final String toString() {
        return "SplitRouteRequest(routeCoordinates=" + this.a + ", numSegments=" + this.b + ", userPrompt=" + this.c + ", sentenceUnits=" + this.d + ", includePois=" + this.e + ", segmentLength=null, validation=" + this.f + ")";
    }
}
