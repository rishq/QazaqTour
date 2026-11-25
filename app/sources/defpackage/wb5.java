package defpackage;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wb5 {
    public final String a;
    public final String b;
    public final vie c;
    public final String d;
    public final String e;
    public final long f;

    public wb5(Long l, String str, String str2, vie vieVar, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = vieVar;
        this.d = str3;
        this.e = str4;
        this.f = l != null ? l.longValue() : -1L;
    }

    public final h50 a() {
        g50 g50Var;
        Object next;
        String str = this.a;
        if (str == null) {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = this.d;
        String str4 = str3 != null ? str3 : null;
        k40 k40Var = new k40(null, this.c);
        String str5 = this.b;
        if (str5 != null) {
            g50.Companion.getClass();
            Iterator<E> it = g50.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.f(((g50) next).getUid(), str5));
            g50Var = (g50) next;
        } else {
            g50Var = null;
        }
        String str6 = this.e;
        String str7 = str6 != null ? str6 : null;
        long j = this.f;
        return new h50(j, j, 0L, str2, null, null, str4, null, null, 0, k40Var, g50Var, null, true, str7, false, false, 98304);
    }
}
