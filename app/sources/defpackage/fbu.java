package defpackage;

import android.net.Uri;
import com.mapbox.bindgen.RecordUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class fbu {
    public static int a(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static int b(int i, int i2, List list) {
        return (list.hashCode() + i) * i2;
    }

    public static int c(Set set, int i, int i2) {
        return (set.hashCode() + i) * i2;
    }

    public static String d(char c, String str, String str2) {
        return str + str2 + c;
    }

    public static String e(int i, int i2, String str, String str2, String str3) {
        return str + i + str2 + i2 + str3;
    }

    public static String f(int i, String str) {
        return str + i;
    }

    public static String g(uos uosVar, Class cls, StringBuilder sb) {
        sb.append(uosVar.b(cls));
        return sb.toString();
    }

    public static String h(Uri uri, String str) {
        return str + uri;
    }

    public static String i(Class cls, String str) {
        return str + cls;
    }

    public static String j(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String k(String str, HashMap map, String str2, String str3) {
        map.put(s39.z(str), str2);
        return s39.z(str3);
    }

    public static String l(String str, Map map) {
        return str + map;
    }

    public static String m(StringBuilder sb, Map map, char c) {
        sb.append(map);
        sb.append(c);
        return sb.toString();
    }

    public static String n(StringBuilder sb, boolean z, char c) {
        sb.append(z);
        sb.append(c);
        return sb.toString();
    }

    public static StringBuilder o(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder p(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static void q(double d, String str, StringBuilder sb) {
        sb.append(RecordUtils.fieldToString(Double.valueOf(d)));
        sb.append(str);
    }

    public static void r(int i, int i2, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
    }

    public static void s(int i, String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(i);
        sb.append(str3);
    }

    public static void t(b5c b5cVar, ayx ayxVar, String str) {
        ayxVar.g(new skr(str, b5cVar));
    }

    public static /* synthetic */ void u(Object obj) {
        if (obj == null) {
            return;
        }
        rbc.f();
    }
}
