package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class upb implements vpb {
    public final tpb a;
    public final rie b;
    public final ArrayList c;
    public final String d;
    public final String e;
    public final jsb f;
    public final wpb g;
    public final boolean h;
    public final nsb i;
    public final w2v j;
    public final boolean k;
    public final faa l;
    public final boolean m;

    public upb(tpb tpbVar, rie rieVar, ArrayList arrayList, String str, String str2, jsb jsbVar, wpb wpbVar, boolean z, nsb nsbVar, w2v w2vVar, boolean z2, faa faaVar, boolean z3) {
        this.a = tpbVar;
        this.b = rieVar;
        this.c = arrayList;
        this.d = str;
        this.e = str2;
        this.f = jsbVar;
        this.g = wpbVar;
        this.h = z;
        this.i = nsbVar;
        this.j = w2vVar;
        this.k = z2;
        this.l = faaVar;
        this.m = z3;
    }

    public final List a() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof upb) {
                upb upbVar = (upb) obj;
                if (Intrinsics.f(this.a, upbVar.a) && Intrinsics.f(this.b, upbVar.b) && this.c.equals(upbVar.c)) {
                    String str = upbVar.d;
                    String str2 = this.d;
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
                    if (zEquals && Intrinsics.f(this.e, upbVar.e) && Intrinsics.f(this.f, upbVar.f) && Intrinsics.f(this.g, upbVar.g) && this.h == upbVar.h && this.i.equals(upbVar.i) && Intrinsics.f(this.j, upbVar.j) && this.k == upbVar.k && Intrinsics.f(this.l, upbVar.l) && this.m == upbVar.m) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        tpb tpbVar = this.a;
        int iHashCode = (tpbVar == null ? 0 : tpbVar.hashCode()) * 31;
        rie rieVar = this.b;
        int iC = jwo.c(this.c, (iHashCode + (rieVar == null ? 0 : rieVar.hashCode())) * 31, 31);
        String str = this.d;
        int iHashCode2 = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        jsb jsbVar = this.f;
        int iHashCode4 = (iHashCode3 + (jsbVar == null ? 0 : jsbVar.hashCode())) * 31;
        wpb wpbVar = this.g;
        int iHashCode5 = (this.i.hashCode() + jg3.b((iHashCode4 + (wpbVar == null ? 0 : wpbVar.hashCode())) * 31, 31, this.h)) * 31;
        w2v w2vVar = this.j;
        int iB = jg3.b((iHashCode5 + (w2vVar == null ? 0 : w2vVar.hashCode())) * 31, 31, this.k);
        faa faaVar = this.l;
        return Boolean.hashCode(this.m) + ((iB + (faaVar != null ? faaVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.d;
        String strB = str == null ? "null" : d6e.B("QueryId(value=", str, ")");
        StringBuilder sb = new StringBuilder("Success(newBoundsToAnimateTo=");
        sb.append(this.a);
        sb.append(", boundsFromServer=");
        sb.append(this.b);
        sb.append(", items=");
        sb.append(this.c);
        sb.append(", queryId=");
        sb.append(strB);
        sb.append(", parkGeoJson=");
        sb.append(this.e);
        sb.append(", place=");
        sb.append(this.f);
        sb.append(", resolvedPlace=");
        sb.append(this.g);
        sb.append(", isExpandable=");
        sb.append(this.h);
        sb.append(", summary=");
        sb.append(this.i);
        sb.append(", searchConfig=");
        sb.append(this.j);
        sb.append(", isPlaceInBounds=");
        sb.append(this.k);
        sb.append(", emptyReason=");
        sb.append(this.l);
        sb.append(", isLocationOutsideBounds=");
        return u.m(")", sb, this.m);
    }
}
