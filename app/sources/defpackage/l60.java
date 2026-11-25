package defpackage;

import kotlin.time.TimeMark;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class l60 implements Comparable, TimeMark {
    public static long a(long j) {
        mal.a.getClass();
        long jA = mal.a();
        cv9 cv9Var = cv9.NANOSECONDS;
        cv9Var.getClass();
        return (1 | (j - 1)) == Long.MAX_VALUE ? wu9.s(zti.H(j)) : zti.O(jA, j, cv9Var);
    }

    public static String b(int i) {
        return d6e.h(i, "AspectCount(count=", ")");
    }
}
