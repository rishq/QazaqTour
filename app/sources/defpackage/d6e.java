package defpackage;

import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d6e {
    public static int A(int i, int i2, int i3, int i4) {
        return os4.d(i) + i2 + i3 + i4;
    }

    public static String B(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static void C(String str, String str2, String str3) {
        y.a(str3, str + str2);
    }

    public static int D(int i, int i2, int i3, int i4) {
        return ((i * i2) / i3) + i4;
    }

    public static int a(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static int b(int i, int i2, int i3, int i4) {
        return ((i / i2) * i3) + i4;
    }

    public static els c(Object obj) {
        hzg.W(obj);
        return new els();
    }

    public static Object d(int i, int i2, wce wceVar) {
        wceVar.G0(i);
        wceVar.G0(i2);
        return wceVar.o0();
    }

    public static String e(char c, String str, String str2) {
        return str + c + str2;
    }

    public static String f(double d, String str, StringBuilder sb) {
        sb.append(d);
        sb.append(str);
        return sb.toString();
    }

    public static String g(int i, int i2, String str) {
        return str.substring(i2, str.length() - i);
    }

    public static String h(int i, String str, String str2) {
        return str + i + str2;
    }

    public static String i(long j, String str) {
        return str + j;
    }

    public static String j(long j, String str, String str2) {
        return str + j + str2;
    }

    public static String k(String str, int i, char c) {
        return str + i + c;
    }

    public static String l(String str, int i, int i2, String str2) {
        return str + i + str2 + i2;
    }

    public static String m(String str, String str2) {
        return str + str2;
    }

    public static String n(String str, String str2, Object obj) {
        return str + obj + str2;
    }

    public static String o(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String p(String str, boolean z) {
        return str + z;
    }

    public static String q(StringBuilder sb, String str, int i) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String r(StringBuilder sb, String str, long j) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder s(int i, int i2, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder t(String str, char c) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(c);
        return sb;
    }

    public static StringBuilder u(String str, long j, String str2, Long l) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        sb.append(l);
        return sb;
    }

    public static StringBuilder v(String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        return sb;
    }

    public static Map w(String str, String str2) {
        return rjk.b(new Pair(str, str2));
    }

    public static KotlinNothingValueException x(String str) {
        jmg.b(str);
        return new KotlinNothingValueException();
    }

    public static void y(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    public static void z(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
    }
}
