package defpackage;

import android.icu.text.DecimalFormat;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ltn implements utn {
    public final yhz a;
    public final String b;
    public final n3l c;
    public final String d;
    public final String e;
    public final boolean f;
    public final uoy g;
    public final uoy h;

    public ltn(yhz yhzVar, String str, n3l n3lVar, String str2, String str3, boolean z) {
        uoy uoyVarE;
        uoy uoyVarE2;
        this.a = yhzVar;
        this.b = str;
        this.c = n3lVar;
        this.d = str2;
        this.e = str3;
        this.f = z;
        uoy uoyVar = null;
        if (n3lVar != null) {
            double d = n3lVar.a;
            if (z) {
                DecimalFormat decimalFormat = new DecimalFormat();
                decimalFormat.setMaximumFractionDigits(0);
                Unit unit = Unit.a;
                String str4 = decimalFormat.format(d);
                uoyVarE = dpy.e(R.string.distance_meters_label, yjx.g(str4, str4));
            } else {
                DecimalFormat decimalFormat2 = new DecimalFormat();
                decimalFormat2.setMaximumFractionDigits(0);
                Unit unit2 = Unit.a;
                String str5 = decimalFormat2.format(n3l.h(d));
                str5.getClass();
                uoyVarE = dpy.e(R.string.distance_feet_label, new apy(str5));
            }
        } else {
            uoyVarE = null;
        }
        this.g = uoyVarE;
        if (n3lVar != null) {
            double d2 = n3lVar.a;
            if (z) {
                DecimalFormat decimalFormat3 = new DecimalFormat();
                decimalFormat3.setMaximumFractionDigits(0);
                Unit unit3 = Unit.a;
                String str6 = decimalFormat3.format(d2);
                uoyVarE2 = dpy.e(R.string.distance_meters_label_content_description, yjx.g(str6, str6));
            } else {
                DecimalFormat decimalFormat4 = new DecimalFormat();
                decimalFormat4.setMaximumFractionDigits(0);
                Unit unit4 = Unit.a;
                String str7 = decimalFormat4.format(n3l.h(d2));
                str7.getClass();
                uoyVarE2 = dpy.e(R.string.distance_feet_label_content_description, new apy(str7));
            }
            uoyVar = uoyVarE2;
        }
        this.h = uoyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ltn)) {
            return false;
        }
        ltn ltnVar = (ltn) obj;
        return Intrinsics.f(this.a, ltnVar.a) && Intrinsics.f(this.b, ltnVar.b) && Intrinsics.f(this.c, ltnVar.c) && Intrinsics.f(this.d, ltnVar.d) && Intrinsics.f(this.e, ltnVar.e) && this.f == ltnVar.f;
    }

    public final int hashCode() {
        yhz yhzVar = this.a;
        int iHashCode = (yhzVar == null ? 0 : yhzVar.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        n3l n3lVar = this.c;
        int iHashCode3 = (iHashCode2 + (n3lVar == null ? 0 : Double.hashCode(n3lVar.a))) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return Boolean.hashCode(this.f) + ((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Details(trailCardListItemViewState=" + this.a + ", location=" + this.b + ", elevation=" + this.c + ", date=" + this.d + ", time=" + this.e + ", isMetric=" + this.f + ")";
    }
}
