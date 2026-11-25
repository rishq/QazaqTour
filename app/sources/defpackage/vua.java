package defpackage;

import java.text.NumberFormat;
import java.util.List;
import kotlin.text.Regex;
import kotlin.text.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vua {
    public static final Regex a = new Regex("[-–]");

    public static String a(String str, boolean z) {
        Double dF;
        if (str.length() == 0) {
            return "—";
        }
        if (str.equals("24")) {
            return "24+";
        }
        Regex regex = a;
        if (!regex.a(str)) {
            return str;
        }
        try {
            List listH = regex.h(0, str);
            String str2 = (String) listH.get(0);
            Double dF2 = null;
            if (z) {
                Number number = NumberFormat.getInstance().parse(str2);
                dF = number != null ? Double.valueOf(number.doubleValue()) : null;
            } else {
                dF = b.f(str2);
            }
            if (dF == null) {
                return str;
            }
            double dDoubleValue = dF.doubleValue();
            String str3 = (String) listH.get(1);
            if (z) {
                Number number2 = NumberFormat.getInstance().parse(str3);
                if (number2 != null) {
                    dF2 = Double.valueOf(number2.doubleValue());
                }
            } else {
                dF2 = b.f(str3);
            }
            if (dF2 == null) {
                return str;
            }
            double dDoubleValue2 = dF2.doubleValue();
            if (dDoubleValue < 1.0d) {
                return "<1";
            }
            if (dDoubleValue > 12.0d) {
                return "12+";
            }
            return ((int) Math.floor(dDoubleValue)) + "–" + ((int) Math.ceil(dDoubleValue2));
        } catch (Exception unused) {
            return str;
        }
    }
}
