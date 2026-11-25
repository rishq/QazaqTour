package defpackage;

import android.content.res.Resources;
import com.qazaqtour.qazaqtour.R;
import java.text.NumberFormat;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k0a {
    public final /* synthetic */ byte a;
    public final Resources b;
    public final boolean c;

    public k0a(Resources resources, boolean z, byte b) {
        this.a = b;
        resources.getClass();
        switch (b) {
            case 1:
                this.b = resources;
                this.c = z;
                break;
            case 2:
                this.b = resources;
                this.c = z;
                break;
            default:
                this.b = resources;
                this.c = z;
                break;
        }
    }

    public static String a(int i) {
        String str = NumberFormat.getIntegerInstance().format(Integer.valueOf(i));
        str.getClass();
        return str;
    }

    public static String b(int i) {
        String str = NumberFormat.getIntegerInstance().format(Integer.valueOf(i));
        str.getClass();
        return str;
    }

    public static String c(int i) {
        String str = NumberFormat.getIntegerInstance().format(Integer.valueOf(i));
        str.getClass();
        return str;
    }

    public String d(int i, boolean z) {
        boolean z2 = this.c;
        Resources resources = this.b;
        if (z2) {
            String string = z ? resources.getString(R.string.elevation_meters_label_plus, a(i)) : resources.getString(R.string.elevation_meters_label, a(i));
            string.getClass();
            return string;
        }
        String string2 = z ? resources.getString(R.string.elevation_feet_label_plus, a(i)) : resources.getString(R.string.elevation_feet_label, a(i));
        string2.getClass();
        return string2;
    }

    public String e(int i, boolean z) {
        boolean z2 = this.c;
        Resources resources = this.b;
        if (z2) {
            String string = z ? resources.getString(R.string.highest_point_meters_label_plus, b(i)) : resources.getString(R.string.highest_point_meters_label, b(i));
            string.getClass();
            return string;
        }
        String string2 = z ? resources.getString(R.string.highest_point_feet_label_plus, b(i)) : resources.getString(R.string.highest_point_feet_label, b(i));
        string2.getClass();
        return string2;
    }

    public String f(int i, boolean z) {
        boolean z2 = this.c;
        Resources resources = this.b;
        if (z2) {
            String string = z ? resources.getString(R.string.distance_kilometers_label_plus, c(i)) : resources.getString(R.string.distance_kilometers_label, c(i));
            string.getClass();
            return string;
        }
        String string2 = z ? resources.getString(R.string.distance_miles_label_plus, c(i)) : resources.getString(R.string.distance_miles_label, c(i));
        string2.getClass();
        return string2;
    }

    public final String g(gxr gxrVar) {
        int i = 0;
        switch (this.a) {
            case 0:
                String strD = d(gmk.a(gxrVar.s()), false);
                String strD2 = d(gmk.a(gxrVar.o()), gxrVar.w());
                StringBuilder sb = new StringBuilder();
                while (i < strD2.length()) {
                    char cCharAt = strD2.charAt(i);
                    if (cCharAt != '+') {
                        sb.append(cCharAt);
                    }
                    i++;
                }
                if (strD.equals(sb.toString())) {
                    return strD2;
                }
                return gmk.a(gxrVar.s()) + "-" + strD2;
            case 1:
                String strE = e(gmk.a(gxrVar.s()), false);
                String strE2 = e(gmk.a(gxrVar.o()), gxrVar.w());
                StringBuilder sb2 = new StringBuilder();
                while (i < strE2.length()) {
                    char cCharAt2 = strE2.charAt(i);
                    if (cCharAt2 != '+') {
                        sb2.append(cCharAt2);
                    }
                    i++;
                }
                if (strE.equals(sb2.toString())) {
                    return strE2;
                }
                return gmk.a(gxrVar.s()) + "-" + strE2;
            default:
                String strF = f(gmk.a(gxrVar.s()), false);
                String strF2 = f(gmk.a(gxrVar.o()), gxrVar.w());
                StringBuilder sb3 = new StringBuilder();
                while (i < strF2.length()) {
                    char cCharAt3 = strF2.charAt(i);
                    if (cCharAt3 != '+') {
                        sb3.append(cCharAt3);
                    }
                    i++;
                }
                if (strF.equals(sb3.toString())) {
                    return strF2;
                }
                return gmk.a(gxrVar.s()) + "-" + strF2;
        }
    }
}
