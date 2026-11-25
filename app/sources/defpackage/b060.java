package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b060 {
    public static dt60 a(Object obj, Object obj2) {
        dt60 dt60Var = (dt60) obj;
        dt60 dt60Var2 = (dt60) obj2;
        if (!dt60Var2.isEmpty()) {
            if (!dt60Var.b) {
                if (dt60Var.isEmpty()) {
                    dt60Var = new dt60();
                } else {
                    dt60 dt60Var3 = new dt60(dt60Var);
                    dt60Var3.b = true;
                    dt60Var = dt60Var3;
                }
            }
            dt60Var.b();
            if (!dt60Var2.isEmpty()) {
                dt60Var.putAll(dt60Var2);
            }
        }
        return dt60Var;
    }

    public static String b(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String strK;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            if (obj == null) {
                strK = "null";
            } else {
                try {
                    strK = obj.toString();
                } catch (Exception e) {
                    String strB = d6e.B(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strB), (Throwable) e);
                    strK = u.k("<", strB, " threw ", e.getClass().getName(), ">");
                }
            }
            objArr[i2] = strK;
            i2++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i3 = 0;
        while (true) {
            length2 = objArr.length;
            if (i >= length2 || (iIndexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(objArr[i]);
            i++;
            i3 = iIndexOf + 2;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < length2) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }
}
