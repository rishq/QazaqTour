package defpackage;

import android.content.res.Resources;
import com.qazaqtour.qazaqtour.R;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q3l implements cc10 {
    public static final q3l a = new q3l();

    @Override // defpackage.cc10
    public final String a(Resources resources, double d) {
        String string = resources.getString(R.string.elevation_meters_label, ec10.c(d));
        string.getClass();
        return string;
    }

    @Override // defpackage.cc10
    public final String b(Resources resources, double d) {
        resources.getClass();
        String string = resources.getString(R.string.accessibility_navigator_elevation_gain_meters, Integer.valueOf((int) d));
        string.getClass();
        return string;
    }

    @Override // defpackage.cc10
    public final String c(Resources resources, double d) {
        resources.getClass();
        String strC = ec10.c(d);
        strC.getClass();
        String string = resources.getString(R.string.distance_meters_label, strC);
        string.getClass();
        return string;
    }

    @Override // defpackage.cc10
    public final String d(Resources resources) {
        resources.getClass();
        String string = resources.getString(R.string.elevation_meters_unit_only);
        string.getClass();
        return string;
    }

    @Override // defpackage.cc10
    public final long e(double d) {
        if (d == 0.0d) {
            vu9 vu9Var = wu9.c;
            return bb20.G0(0, cv9.SECONDS);
        }
        vu9 vu9Var2 = wu9.c;
        return bb20.F0((1.0d / d) * 1000.0d, cv9.SECONDS);
    }

    @Override // defpackage.cc10
    public final String f(Resources resources, double d, bc10 bc10Var) {
        resources.getClass();
        bc10Var.getClass();
        String string = resources.getString(R.string.distance_kilometers_label, thj.D(new xih(n3l.i(d)), bc10Var));
        string.getClass();
        return string;
    }

    @Override // defpackage.cc10
    public final String g(Resources resources, double d, bc10 bc10Var) {
        resources.getClass();
        bc10Var.getClass();
        String string = resources.getString(R.string.elevation_meters_label, thj.D(new n3l(d), bc10Var));
        string.getClass();
        return string;
    }

    @Override // defpackage.cc10
    public final String h(Resources resources) {
        resources.getClass();
        String string = resources.getString(R.string.distance_kilmometers_label_only);
        string.getClass();
        return string;
    }

    @Override // defpackage.cc10
    public final String i(Resources resources, double d, bc10 bc10Var) {
        String strA;
        bc10Var.getClass();
        double d2 = d * 3.6d;
        int i = dc10.a[bc10Var.ordinal()];
        if (i == 1) {
            strA = ec10.a(d2);
            strA.getClass();
        } else if (i == 2) {
            strA = ec10.b(d2);
            strA.getClass();
        } else {
            if (i != 3) {
                k530.a();
                return null;
            }
            strA = ec10.c(d2);
            strA.getClass();
        }
        String string = resources.getString(R.string.speed_kilometers_per_hour_label, strA);
        string.getClass();
        return string;
    }

    @Override // defpackage.cc10
    public final String j(Resources resources, double d) {
        resources.getClass();
        String strA = ec10.a(n3l.i(d));
        strA.getClass();
        String string = resources.getString(R.string.distance_kilometers_label, strA);
        string.getClass();
        return string;
    }

    @Override // defpackage.cc10
    public final String k(long j, Resources resources) {
        resources.getClass();
        String string = resources.getString(R.string.accessibility_navigator_pace_header);
        string.getClass();
        String strE = thj.E(resources, j, string);
        String quantityString = resources.getQuantityString(R.plurals.kilometers, 1);
        quantityString.getClass();
        String string2 = resources.getString(R.string.accessibility_navigator_pace_time_per_unit_miles_or_kilometers, strE, quantityString);
        string2.getClass();
        return string2;
    }

    @Override // defpackage.cc10
    public final String l(long j, Resources resources) {
        resources.getClass();
        String string = resources.getString(R.string.accessibility_navigator_time_elapsed_header);
        string.getClass();
        return thj.E(resources, j, string);
    }

    @Override // defpackage.cc10
    public final String m(Resources resources, double d, bc10 bc10Var) {
        resources.getClass();
        bc10Var.getClass();
        Locale locale = ec10.a;
        if (d >= 1000.0d) {
            String string = resources.getString(R.string.distance_kilometers_label, thj.D(new xih(n3l.i(d)), bc10Var));
            string.getClass();
            return string;
        }
        String string2 = resources.getString(R.string.distance_meters_label, thj.D(new n3l(d), bc10Var));
        string2.getClass();
        return string2;
    }

    @Override // defpackage.cc10
    public final String n(double d, bc10 bc10Var) {
        bc10Var.getClass();
        return thj.D(new xih(n3l.i(d)), bc10Var);
    }

    @Override // defpackage.cc10
    public final String o(Resources resources, double d) {
        resources.getClass();
        String string = resources.getString(R.string.accessibility_navigator_speed_kilometers_per_hour, b3j.R(d * 3.6d, 1));
        string.getClass();
        return string;
    }

    @Override // defpackage.cc10
    public final String p(Resources resources) {
        resources.getClass();
        String string = resources.getString(R.string.speed_kilometers_per_hour_label_only);
        string.getClass();
        return string;
    }

    @Override // defpackage.cc10
    public final String q(long j, Resources resources) {
        resources.getClass();
        String string = resources.getString(R.string.accessibility_navigator_time_remaining_header);
        string.getClass();
        return thj.E(resources, j, string);
    }

    @Override // defpackage.cc10
    public final String r(Resources resources, double d) {
        resources.getClass();
        String string = resources.getString(R.string.accessibility_navigator_distance_kilometers, b3j.R(n3l.i(d), 2));
        string.getClass();
        return string;
    }
}
