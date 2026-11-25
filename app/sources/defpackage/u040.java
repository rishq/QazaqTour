package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class u040 {
    public long a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final List h;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    public u040(String str, a040 a040Var) {
        String str2 = a040Var.b;
        long j = a040Var.c;
        long j2 = a040Var.d;
        long j3 = a040Var.e;
        long j4 = a040Var.f;
        ?? arrayList = a040Var.h;
        if (arrayList == 0) {
            Map map = a040Var.g;
            arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new g040((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        this(str, str2, j, j2, j3, j4, arrayList);
    }

    public static u040 a(nr3 nr3Var) throws IOException {
        if (w040.d(nr3Var) != 538247942) {
            throw new IOException();
        }
        String strG = w040.g(nr3Var);
        String strG2 = w040.g(nr3Var);
        long jE = w040.e(nr3Var);
        long jE2 = w040.e(nr3Var);
        long jE3 = w040.e(nr3Var);
        long jE4 = w040.e(nr3Var);
        int iD = w040.d(nr3Var);
        if (iD < 0) {
            k530.n(fbu.f(iD, "readHeaderList size="));
            return null;
        }
        List arrayList = iD == 0 ? Collections.EMPTY_LIST : new ArrayList();
        for (int i = 0; i < iD; i++) {
            arrayList.add(new g040(w040.g(nr3Var).intern(), w040.g(nr3Var).intern()));
        }
        return new u040(strG, strG2, jE, jE2, jE3, jE4, arrayList);
    }

    public u040(String str, String str2, long j, long j2, long j3, long j4, List list) {
        this.b = str;
        this.c = true == "".equals(str2) ? null : str2;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = list;
    }
}
