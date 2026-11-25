package defpackage;

import com.alltrails.alltrails.R;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sqx {
    public static final BigDecimal a = new BigDecimal(100);
    public static final BigDecimal b = new BigDecimal(1000);

    public static final cpy a(double d, Locale locale) {
        BigDecimal bigDecimal = new BigDecimal(d);
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal scale = bigDecimal.setScale(1, roundingMode);
        BigDecimal scale2 = new BigDecimal(d).setScale(0, roundingMode);
        if (scale.compareTo(a) < 0) {
            String str = new DecimalFormat("0.#", DecimalFormatSymbols.getInstance(locale)).format(scale);
            return yjx.g(str, str);
        }
        BigDecimal bigDecimal2 = b;
        if (scale2.compareTo(bigDecimal2) < 0) {
            String str2 = new DecimalFormat("0.#", DecimalFormatSymbols.getInstance(locale)).format(scale2);
            return yjx.g(str2, str2);
        }
        String str3 = new DecimalFormat("0.#", DecimalFormatSymbols.getInstance(locale)).format(scale2.divide(bigDecimal2).setScale(1, roundingMode));
        str3.getClass();
        return dpy.e(R.string.activity_summary_stat_thousands, new apy(str3));
    }
}
