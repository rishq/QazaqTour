package defpackage;

import java.util.List;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m3h {
    public static final Regex a = new Regex("([+-]\\d+(?:\\.\\d+)?)([+-]\\d+(?:\\.\\d+)?)([+-]\\d+(?:\\.\\d+)?)?/?");

    public static final vie a(String str) {
        String str2;
        String str3;
        String str4;
        String string;
        alk alkVarE;
        List listB = (str == null || (string = StringsKt.r0(str).toString()) == null || (alkVarE = a.e(string)) == null) ? null : alkVarE.b();
        Double dF = (listB == null || (str4 = (String) ((ykk) listB).get(1)) == null) ? null : b.f(str4);
        Double dF2 = (listB == null || (str3 = (String) ((ykk) listB).get(2)) == null) ? null : b.f(str3);
        Double dF3 = (listB == null || (str2 = (String) ((ykk) listB).get(3)) == null) ? null : b.f(str2);
        if (dF != null && dF2 != null) {
            double dDoubleValue = dF.doubleValue();
            if (-90.0d <= dDoubleValue && dDoubleValue <= 90.0d) {
                double dDoubleValue2 = dF2.doubleValue();
                if (-180.0d <= dDoubleValue2 && dDoubleValue2 <= 180.0d) {
                    return new vie(dF.doubleValue(), dF2.doubleValue(), dF3);
                }
            }
        }
        return null;
    }
}
