package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f2v {
    public static final f2v d = new f2v("", false, null);
    public final String a;
    public final boolean b;
    public final a3v c;

    public f2v(String str, boolean z, a3v a3vVar) {
        this.a = str;
        this.b = z;
        this.c = a3vVar;
    }

    public static f2v a(f2v f2vVar, String str, boolean z, a3v a3vVar, int i) {
        if ((i & 1) != 0) {
            str = f2vVar.a;
        }
        if ((i & 2) != 0) {
            z = f2vVar.b;
        }
        f2vVar.getClass();
        f2vVar.getClass();
        f2vVar.getClass();
        f2vVar.getClass();
        f2vVar.getClass();
        f2vVar.getClass();
        f2vVar.getClass();
        if ((i & 512) != 0) {
            a3vVar = f2vVar.c;
        }
        f2vVar.getClass();
        return new f2v(str, z, a3vVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2v)) {
            return false;
        }
        f2v f2vVar = (f2v) obj;
        return this.a.equals(f2vVar.a) && this.b == f2vVar.b && Float.compare(0.0f, 0.0f) == 0 && Intrinsics.f(this.c, f2vVar.c);
    }

    public final int hashCode() {
        int iB = jg3.b(h18.b(jg3.b(jg3.b(jg3.b(jg3.b(d6e.a(0, jg3.b(this.a.hashCode() * 31, 31, this.b), 31), 31, false), 31, false), 31, false), 31, false), 0.0f, 31), 31, false);
        a3v a3vVar = this.c;
        return iB + (a3vVar != null ? a3vVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "SearchBarViewState(searchText=", this.a, ", isFocused=", ", filterButtonCount=0, collectionsVisibility=false, isFilterIconEnabled=false, isInMoreMapMode=false, isNullStateVisible=false, searchResultsBottomSheetExpandedRatio=0.0, isClearBoundaryButtonVisible=false, searchHint=");
        sbR.append(this.c);
        sbR.append(")");
        return sbR.toString();
    }
}
