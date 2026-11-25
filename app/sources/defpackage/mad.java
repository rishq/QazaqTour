package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mad {
    public final jpy a;
    public final vz4 b;
    public final Double c;
    public final List d;
    public final Boolean e;
    public final Boolean f;
    public final xhy g;

    public mad(jpy jpyVar, vz4 vz4Var, List list, Boolean bool, xhy xhyVar, int i) {
        Double dValueOf = Double.valueOf(13.0d);
        Boolean bool2 = Boolean.FALSE;
        vz4Var = (i & 2) != 0 ? null : vz4Var;
        dValueOf = (i & 8) != 0 ? null : dValueOf;
        bool2 = (i & 64) != 0 ? null : bool2;
        xhyVar = (i & 128) != 0 ? null : xhyVar;
        this.a = jpyVar;
        this.b = vz4Var;
        this.c = dValueOf;
        this.d = list;
        this.e = bool;
        this.f = bool2;
        this.g = xhyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mad)) {
            return false;
        }
        mad madVar = (mad) obj;
        return this.a.equals(madVar.a) && Intrinsics.f(this.b, madVar.b) && Intrinsics.f(this.c, madVar.c) && Intrinsics.f(this.d, madVar.d) && this.e.equals(madVar.e) && Intrinsics.f(this.f, madVar.f) && this.g == madVar.g;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.a.hashCode() * 31;
        vz4 vz4Var = this.b;
        if (vz4Var == null) {
            iHashCode = 0;
        } else {
            long j = vz4Var.a;
            k610 k610Var = l610.c;
            iHashCode = Long.hashCode(j);
        }
        int i = (((iHashCode2 + iHashCode) * 31) + 1383565822) * 31;
        Double d = this.c;
        int iHashCode3 = (i + (d == null ? 0 : d.hashCode())) * 31;
        List list = this.d;
        int iC = cy3.c(this.e, (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31, 31);
        Boolean bool = this.f;
        int iHashCode4 = (iC + (bool == null ? 0 : bool.hashCode())) * 31;
        xhy xhyVar = this.g;
        return (iHashCode4 + (xhyVar != null ? xhyVar.hashCode() : 0)) * 961;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlexMapTextProperties(text=");
        sb.append(this.a);
        sb.append(", textColor=");
        sb.append(this.b);
        sb.append(", textFont=AllTrails Aeonik Medium, textSize=");
        sb.append(this.c);
        sb.append(", textOffset=");
        sb.append(this.d);
        sb.append(", textAllowOverlap=");
        coi.s(sb, this.e, ", textIgnorePlacement=", this.f, ", textAnchor=");
        sb.append(this.g);
        sb.append(", textHaloColor=null, textHaloWidth=null)");
        return sb.toString();
    }
}
