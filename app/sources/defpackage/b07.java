package defpackage;

import com.mapbox.maps.interactions.standard.generated.StandardPoi;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class b07 {
    public static final a07 Companion = new a07();
    public final double a;
    public final double b;
    public final String c;
    public final Long d;
    public final String e;
    public final double f;

    public /* synthetic */ b07(int i, double d, double d2, String str, Long l, String str2, double d3) {
        if (39 != (i & 39)) {
            waj.j0(i, 39, zz6.a.getDescriptor());
            throw null;
        }
        this.a = d;
        this.b = d2;
        this.c = str;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = l;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        this.f = d3;
    }

    public final xz6 a() {
        rwl rwlVar;
        vie vieVar = new vie(this.a, this.b, (n3l) null);
        String str = this.c;
        h17 e17Var = null;
        if (Intrinsics.f(str, StandardPoi.FEATURESET_ID)) {
            Long l = this.d;
            if (l == null) {
                k530.l("cueId must not be null for POI cue type");
                return null;
            }
            e17Var = new f17(l.longValue());
        } else {
            switch (str) {
                case "keep-left":
                    rwlVar = rwl.KeepLeft;
                    break;
                case "uturn-left":
                    rwlVar = rwl.UTurnLeft;
                    break;
                case "slight-right":
                    rwlVar = rwl.SlightRight;
                    break;
                case "sharp-left":
                    rwlVar = rwl.SharpLeft;
                    break;
                case "roundabout-left":
                    rwlVar = rwl.RoundaboutLeft;
                    break;
                case "uturn-right":
                    rwlVar = rwl.UTurnRight;
                    break;
                case "slight-left":
                    rwlVar = rwl.SlightLeft;
                    break;
                case "continue":
                    rwlVar = rwl.Continue;
                    break;
                case "end":
                    rwlVar = rwl.End;
                    break;
                case "left":
                    rwlVar = rwl.Left;
                    break;
                case "right":
                    rwlVar = rwl.Right;
                    break;
                case "start":
                    rwlVar = rwl.Start;
                    break;
                case "sharp-right":
                    rwlVar = rwl.SharpRight;
                    break;
                case "keep-right":
                    rwlVar = rwl.KeepRight;
                    break;
                case "roundabout-right":
                    rwlVar = rwl.RoundaboutRight;
                    break;
                case "roundabout-straight":
                    rwlVar = rwl.RoundaboutStraight;
                    break;
                default:
                    rwlVar = null;
                    break;
            }
            if (rwlVar != null) {
                e17Var = new e17(rwlVar);
            }
        }
        if (e17Var == null) {
            e17Var = g17.a;
        }
        return new xz6(vieVar, this.e, this.f, e17Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b07)) {
            return false;
        }
        b07 b07Var = (b07) obj;
        return Double.compare(this.a, b07Var.a) == 0 && Double.compare(this.b, b07Var.b) == 0 && Intrinsics.f(this.c, b07Var.c) && Intrinsics.f(this.d, b07Var.d) && Intrinsics.f(this.e, b07Var.e) && Double.compare(this.f, b07Var.f) == 0;
    }

    public final int hashCode() {
        int iA = fbu.a(jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31, this.c);
        Long l = this.d;
        int iHashCode = (iA + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.e;
        return Double.hashCode(this.f) + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("CueApiModel(latitude=", this.a, ", longitude=");
        sbT.append(this.b);
        sbT.append(", cueType=");
        sbT.append(this.c);
        sbT.append(", cueId=");
        sbT.append(this.d);
        sbT.append(", directionDescription=");
        sbT.append(this.e);
        return coi.l(sbT, ", distanceFromStartMeters=", this.f, ")");
    }
}
