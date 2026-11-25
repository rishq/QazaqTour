package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xxt {
    public final List a;
    public final int b;
    public final String c;
    public final vok d;
    public final boolean e;

    public xxt(List list, int i, String str, vok vokVar, boolean z) {
        list.getClass();
        this.a = list;
        this.b = i;
        this.c = str;
        this.d = vokVar;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xxt)) {
            return false;
        }
        xxt xxtVar = (xxt) obj;
        return Intrinsics.f(this.a, xxtVar.a) && this.b == xxtVar.b && Intrinsics.f(this.c, xxtVar.c) && this.d == xxtVar.d && this.e == xxtVar.e;
    }

    public final int hashCode() {
        int iA = d6e.a(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        vok vokVar = this.d;
        return Boolean.hashCode(true) + jg3.b((iHashCode + (vokVar != null ? vokVar.hashCode() : 0)) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RouteAssistantSplitDataInput(stitchedCoordinates=");
        sb.append(this.a);
        sb.append(", numSegments=");
        sb.append(this.b);
        sb.append(", userPrompt=");
        sb.append(this.c);
        sb.append(", sentenceUnits=");
        sb.append(this.d);
        sb.append(", supportsSummaries=");
        return u.m(", includePois=true)", sb, this.e);
    }
}
