package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ok30 {
    public static final Regex a = new Regex("\\s*=\\s*");

    public static final String a(String str, String str2) {
        str.getClass();
        if (str.length() == 0 || b(str)) {
            return str;
        }
        if (str2 != null && str2.length() != 0 && b(str2)) {
            int iQ = StringsKt.Q(str2, ';', 0, 6);
            String strSubstring = iQ != -1 ? str2.substring(iQ) : null;
            if (strSubstring != null) {
                return d6e.m(StringsKt.r0(StringsKt.m0(';', str, str)).toString(), strSubstring);
            }
        }
        return null;
    }

    public static final boolean b(String str) {
        str.getClass();
        int iQ = StringsKt.Q(str, ';', 0, 6);
        if (iQ != -1) {
            List listB0 = StringsKt.b0(str.substring(iQ + 1), new char[]{';'});
            if (!(listB0 instanceof Collection) || !listB0.isEmpty()) {
                Iterator it = listB0.iterator();
                while (it.hasNext()) {
                    String strReplace = a.replace(StringsKt.v0((String) it.next()).toString(), "=");
                    if (c.t(strReplace, "Domain=", true) && strReplace.length() > 7) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
