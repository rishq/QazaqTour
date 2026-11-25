package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.regex.Pattern;
import org.jsoup.SerializationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ja2 implements Map.Entry, Cloneable {
    public static final String[] e = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};
    public static final Pattern f = Pattern.compile("[a-zA-Z_:][-a-zA-Z0-9_:.]*");
    public static final Pattern g = Pattern.compile("[^-a-zA-Z0-9_:.]");
    public static final Pattern h = Pattern.compile("[^\\x00-\\x1f\\x7f-\\x9f \"'/=]+");
    public static final Pattern i = Pattern.compile("[\\x00-\\x1f\\x7f-\\x9f \"'/=]");
    public final String b;
    public String c;
    public ob2 d;

    public ja2(String str, String str2, ob2 ob2Var) {
        tb20.K(str);
        String strTrim = str.trim();
        tb20.I(strTrim);
        this.b = strTrim;
        this.c = str2;
        this.d = ob2Var;
    }

    public static String a(String str, pk9 pk9Var) {
        if (pk9Var == pk9.xml) {
            Pattern pattern = f;
            if (!pattern.matcher(str).matches()) {
                String strReplaceAll = g.matcher(str).replaceAll("");
                if (pattern.matcher(strReplaceAll).matches()) {
                    return strReplaceAll;
                }
                return null;
            }
        }
        if (pk9Var == pk9.html) {
            Pattern pattern2 = h;
            if (!pattern2.matcher(str).matches()) {
                String strReplaceAll2 = i.matcher(str).replaceAll("");
                if (pattern2.matcher(strReplaceAll2).matches()) {
                    return strReplaceAll2;
                }
                return null;
            }
        }
        return str;
    }

    public static void b(String str, String str2, Appendable appendable, qk9 qk9Var) throws IOException {
        appendable.append(str);
        if (qk9Var.f == pk9.html) {
            if (str2 == null) {
                return;
            }
            if ((str2.isEmpty() || str2.equalsIgnoreCase(str)) && Arrays.binarySearch(e, syi.K(str)) >= 0) {
                return;
            }
        }
        appendable.append("=\"");
        mpa.b(appendable, ob2.k(str2), qk9Var, true, false, false, false);
        appendable.append('\"');
    }

    public final Object clone() {
        try {
            return (ja2) super.clone();
        } catch (CloneNotSupportedException e2) {
            i1f.q(e2);
            return null;
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ja2.class != obj.getClass()) {
            return false;
        }
        ja2 ja2Var = (ja2) obj;
        if (!this.b.equals(ja2Var.b)) {
            return false;
        }
        String str = this.c;
        String str2 = ja2Var.c;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return ob2.k(this.c);
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        String str = this.c;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        String str = (String) obj;
        String strN = this.c;
        ob2 ob2Var = this.d;
        String str2 = this.b;
        int iR = ob2Var.r(str2);
        if (iR != -1) {
            strN = this.d.n(str2);
            this.d.d[iR] = str;
        }
        this.c = str;
        return ob2.k(strN);
    }

    public final String toString() {
        StringBuilder sbB = hdx.b();
        try {
            qk9 qk9Var = new sk9("").k;
            String str = this.b;
            String str2 = this.c;
            String strA = a(str, qk9Var.f);
            if (strA != null) {
                b(strA, str2, sbB, qk9Var);
            }
            return hdx.g(sbB);
        } catch (IOException e2) {
            throw new SerializationException(e2);
        }
    }
}
