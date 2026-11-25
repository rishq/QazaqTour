package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class u {
    public static void A(int i, wce wceVar, wa1 wa1Var, wce wceVar2, qa0 qa0Var) {
        h7z.b(wceVar, Integer.valueOf(i), wa1Var);
        h7z.e(wceVar2, qa0Var);
    }

    public static void B(long j, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
    }

    public static void C(String str, String str2, LinkedHashMap linkedHashMap) {
        linkedHashMap.put(str2, new sz0(str));
    }

    public static void D(rt60 rt60Var, long j) {
        rt60Var.k().i();
        rt60Var.K(j);
    }

    public static float a(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static int b(int i, int i2, long j) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static un8 c(l8i l8iVar, l8i l8iVar2) {
        l8iVar.getClass();
        return new un8(l8iVar2);
    }

    public static lgl d(wce wceVar) {
        lgl lglVar = new lgl();
        wceVar.R0(lglVar);
        return lglVar;
    }

    public static ClassCastException e(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static Object f(int i, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i);
    }

    public static String g(aaa aaaVar, String str, aaa aaaVar2) {
        aaaVar.getClass();
        return str + aaaVar2;
    }

    public static String h(String str, double d, String str2) {
        return str + d + str2;
    }

    public static String i(String str, float f, String str2) {
        return str + f + str2;
    }

    public static String j(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String k(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String l(String str, StringBuilder sb, List list) {
        sb.append(list);
        sb.append(str);
        return sb.toString();
    }

    public static String m(String str, StringBuilder sb, boolean z) {
        sb.append(z);
        sb.append(str);
        return sb.toString();
    }

    public static String n(StringBuilder sb, long j, char c) {
        sb.append(j);
        sb.append(c);
        return sb.toString();
    }

    public static String o(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    public static String p(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static String q(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static StringBuilder r(int i, String str) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        return sb;
    }

    public static StringBuilder s(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder t(long j, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(j);
        return sb;
    }

    public static StringBuilder u(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static HashMap v(Class cls, o82 o82Var) {
        HashMap map = new HashMap();
        map.put(cls, o82Var);
        return map;
    }

    public static LinkedHashMap w(gb0 gb0Var) {
        gb0Var.getClass();
        return new LinkedHashMap();
    }

    public static Map x(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    public static KotlinNothingValueException y(String str) {
        gmg.c(str);
        return new KotlinNothingValueException();
    }

    public static void z(int i, wce wceVar, int i2, wa1 wa1Var) {
        wceVar.R0(Integer.valueOf(i));
        wceVar.b(Integer.valueOf(i2), wa1Var);
    }
}
