package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class osb {
    public final String a;
    public final msb b;
    public final String c;
    public final vrb d;
    public final wrb e;
    public final boolean f;
    public final boolean g;
    public final nsb h;
    public final List i;
    public final w2v j;
    public final wpb k;

    public osb(String str, msb msbVar, String str2, vrb vrbVar, wrb wrbVar, boolean z, boolean z2, nsb nsbVar, List list, w2v w2vVar, wpb wpbVar) {
        list.getClass();
        this.a = str;
        this.b = msbVar;
        this.c = str2;
        this.d = vrbVar;
        this.e = wrbVar;
        this.f = z;
        this.g = z2;
        this.h = nsbVar;
        this.i = list;
        this.j = w2vVar;
        this.k = wpbVar;
    }

    public final ArrayList a() {
        List<jsb> list = this.i;
        ArrayList arrayList = new ArrayList();
        for (jsb jsbVar : list) {
            isb isbVar = jsbVar instanceof isb ? (isb) jsbVar : null;
            if (isbVar != null) {
                arrayList.add(isbVar);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0018  */
    /* JADX WARN: Code duplicated, block: B:25:0x003b  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zJ;
        if (this != obj) {
            if (obj instanceof osb) {
                osb osbVar = (osb) obj;
                String str = osbVar.a;
                String str2 = this.a;
                if (str2 == null) {
                    if (str == null) {
                        zEquals = true;
                    } else {
                        zEquals = false;
                    }
                } else if (str == null) {
                    zEquals = false;
                } else {
                    zEquals = str2.equals(str);
                }
                if (zEquals && this.b.equals(osbVar.b)) {
                    String str3 = osbVar.c;
                    String str4 = this.c;
                    if (str4 == null) {
                        if (str3 == null) {
                            zJ = true;
                        } else {
                            zJ = false;
                        }
                    } else if (str3 == null) {
                        zJ = false;
                    } else {
                        zJ = hj30.J(str4, str3);
                    }
                    if (zJ && Intrinsics.f(this.d, osbVar.d) && Intrinsics.f(this.e, osbVar.e) && this.f == osbVar.f && this.g == osbVar.g && this.h.equals(osbVar.h) && Intrinsics.f(this.i, osbVar.i) && Intrinsics.f(this.j, osbVar.j) && Intrinsics.f(this.k, osbVar.k)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        String str2 = this.c;
        int iM = (iHashCode + (str2 == null ? 0 : hj30.M(str2))) * 31;
        vrb vrbVar = this.d;
        int iHashCode2 = (iM + (vrbVar == null ? 0 : vrbVar.hashCode())) * 31;
        wrb wrbVar = this.e;
        int iB = fbu.b((this.h.hashCode() + jg3.b(jg3.b((iHashCode2 + (wrbVar == null ? 0 : wrbVar.hashCode())) * 31, 31, this.f), 31, this.g)) * 31, 31, this.i);
        w2v w2vVar = this.j;
        int iHashCode3 = (iB + (w2vVar == null ? 0 : w2vVar.hashCode())) * 31;
        wpb wpbVar = this.k;
        return iHashCode3 + (wpbVar != null ? wpbVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.a;
        String strB = str == null ? "null" : d6e.B("QueryId(value=", str, ")");
        String str2 = this.c;
        return "ExploreSearchResults(queryId=" + strB + ", bounds=" + this.b + ", parkBounds=" + (str2 != null ? hj30.Y(str2) : "null") + ", park=" + this.d + ", poi=" + this.e + ", isExpandable=" + this.f + ", isPlaceInBounds=" + this.g + ", summary=" + this.h + ", results=" + this.i + ", searchConfig=" + this.j + ", place=" + this.k + ")";
    }
}
