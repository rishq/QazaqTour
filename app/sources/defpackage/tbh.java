package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class tbh {
    public static final LinkedHashSet a = nuv.g("java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;", s2l.E("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"));
    public static final LinkedHashSet b;
    public static final LinkedHashSet c;
    public static final LinkedHashSet d;
    public static final LinkedHashSet e;
    public static final LinkedHashSet f;
    public static final LinkedHashSet g;

    static {
        List<vch> listJ = iz4.j(vch.BOOLEAN, vch.CHAR);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (vch vchVar : listJ) {
            String strB = vchVar.getWrapperFqName().a.g().b();
            strB.getClass();
            oz4.w(linkedHashSet, s2l.D(strB, vchVar.getJavaKeywordName() + "Value()" + vchVar.getDesc()));
        }
        b = nuv.h(nuv.h(nuv.h(nuv.h(nuv.h(nuv.h(linkedHashSet, s2l.E("List", "sort(Ljava/util/Comparator;)V", "reversed()Ljava/util/List;")), s2l.D("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), s2l.D("Double", "isInfinite()Z", "isNaN()Z")), s2l.D("Float", "isInfinite()Z", "isNaN()Z")), s2l.D("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V")), s2l.D("CharSequence", "isEmpty()Z"));
        c = s2l.E("List", "getFirst()Ljava/lang/Object;", "getLast()Ljava/lang/Object;");
        d = nuv.h(nuv.h(nuv.h(nuv.h(nuv.h(nuv.h(s2l.D("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), s2l.E("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), s2l.D("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), s2l.D("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), s2l.E("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), s2l.E("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), s2l.E("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        e = nuv.h(nuv.h(s2l.E("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), s2l.E("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), s2l.E("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        vch vchVar2 = vch.BOOLEAN;
        vch vchVar3 = vch.BYTE;
        List listJ2 = iz4.j(vchVar2, vchVar3, vch.DOUBLE, vch.FLOAT, vchVar3, vch.INT, vch.LONG, vch.SHORT);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = listJ2.iterator();
        while (it.hasNext()) {
            String strB2 = ((vch) it.next()).getWrapperFqName().a.g().b();
            strB2.getClass();
            String[] strArrA = s2l.A("Ljava/lang/String;");
            oz4.w(linkedHashSet2, s2l.D(strB2, (String[]) Arrays.copyOf(strArrA, strArrA.length)));
        }
        String[] strArrA2 = s2l.A("D");
        LinkedHashSet linkedHashSetH = nuv.h(linkedHashSet2, s2l.D("Float", (String[]) Arrays.copyOf(strArrA2, strArrA2.length)));
        String[] strArrA3 = s2l.A("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        f = nuv.h(linkedHashSetH, s2l.D("String", (String[]) Arrays.copyOf(strArrA3, strArrA3.length)));
        String[] strArrA4 = s2l.A("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        g = s2l.D("Throwable", (String[]) Arrays.copyOf(strArrA4, strArrA4.length));
    }

    public static LinkedHashSet a() {
        return f;
    }

    public static LinkedHashSet b() {
        return e;
    }

    public static LinkedHashSet c() {
        return g;
    }

    public static boolean d(fvd fvdVar) {
        fvdVar.getClass();
        return fvdVar.equals(j2x.g) || j2x.g0.get(fvdVar) != null;
    }

    public static boolean e(fvd fvdVar) {
        if (d(fvdVar)) {
            return true;
        }
        String str = v6h.a;
        jn4 jn4VarG = v6h.g(fvdVar);
        if (jn4VarG == null) {
            return false;
        }
        try {
            return Serializable.class.isAssignableFrom(Class.forName(jn4VarG.a().a.a));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
