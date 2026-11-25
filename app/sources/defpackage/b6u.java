package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b6u {
    public final List a;
    public final String b;
    public final vok c;
    public final Boolean d;

    public b6u(List list, String str, vok vokVar, Boolean bool) {
        list.getClass();
        this.a = list;
        this.b = str;
        this.c = vokVar;
        this.d = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b6u)) {
            return false;
        }
        b6u b6uVar = (b6u) obj;
        return Intrinsics.f(this.a, b6uVar.a) && Intrinsics.f(this.b, b6uVar.b) && this.c == b6uVar.c && this.d.equals(b6uVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        vok vokVar = this.c;
        return cy3.c(this.d, (iHashCode2 + (vokVar != null ? vokVar.hashCode() : 0)) * 31, 961);
    }

    public final String toString() {
        return "RouteSummaryRequest(segments=" + this.a + ", userPrompt=" + this.b + ", sentenceUnits=" + this.c + ", includePois=" + this.d + ", validation=null, model=null)";
    }
}
