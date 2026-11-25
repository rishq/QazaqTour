package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e8x {
    public static final DecimalFormat a;
    public static final DecimalFormat b;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setMinimumFractionDigits(1);
        decimalFormat.setMaximumFractionDigits(1);
        a = decimalFormat;
        DecimalFormat decimalFormat2 = new DecimalFormat();
        decimalFormat2.setMaximumFractionDigits(0);
        b = decimalFormat2;
    }

    public static final String a(lb10 lb10Var) {
        lb10Var.getClass();
        String str = a.format(lb10Var.getValue());
        str.getClass();
        return str;
    }

    public static final String b(lb10 lb10Var) {
        lb10Var.getClass();
        String str = b.format(lb10Var.getValue());
        str.getClass();
        return str;
    }

    public static final o1g c(long j) {
        vu9 vu9Var = wu9.c;
        cv9 cv9Var = cv9.HOURS;
        long jQ = wu9.q(j, cv9Var);
        long jH0 = bb20.H0(jQ, cv9Var);
        cv9 cv9Var2 = cv9.SECONDS;
        double dAbs = Math.abs(wu9.q(jH0, cv9Var2) - wu9.q(j, cv9Var2)) / 60.0d;
        cv9 cv9Var3 = cv9.MINUTES;
        return new o1g(String.valueOf((int) jQ), String.valueOf((int) wu9.q(bb20.F0(dAbs, cv9Var3), cv9Var3)));
    }

    public static final uoy d(double d, vok vokVar) {
        vokVar.getClass();
        int i = d8x.a[vokVar.ordinal()];
        if (i == 1) {
            return dpy.e(R.string.distance_kilometers_label, new apy(a(new xih(n3l.i(d)))));
        }
        if (i == 2) {
            return dpy.e(R.string.distance_miles_label, new apy(a(new w3l(n3l.j(d)))));
        }
        k530.a();
        return null;
    }

    public static final uoy e(double d, vok vokVar) {
        vokVar.getClass();
        int i = d8x.a[vokVar.ordinal()];
        if (i == 1) {
            return dpy.e(R.string.elevation_meters_label, new apy(b(new n3l(d))));
        }
        if (i == 2) {
            return dpy.e(R.string.elevation_feet_label, new apy(b(new lqc(n3l.h(d)))));
        }
        k530.a();
        return null;
    }
}
