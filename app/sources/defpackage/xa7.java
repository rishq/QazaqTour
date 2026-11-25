package defpackage;

import com.alltrails.invalid.localmunity.service.privacy.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class xa7 {
    public static final h50 a(lr20 lr20Var) {
        lr20Var.getClass();
        double d = lr20Var.k;
        double d2 = lr20Var.l;
        Double d3 = lr20Var.m;
        a.c cVar = null;
        vie vieVar = new vie(d, d2, d3 != null ? new n3l(d3.doubleValue()) : null);
        long j = lr20Var.a;
        long j2 = lr20Var.b;
        long j3 = lr20Var.c;
        String str = lr20Var.d;
        str.getClass();
        String str2 = lr20Var.e;
        String str3 = str2 != null ? str2 : null;
        String str4 = lr20Var.f;
        String str5 = str4 != null ? str4 : null;
        String str6 = lr20Var.g;
        String str7 = str6 != null ? str6 : null;
        String str8 = lr20Var.h;
        String str9 = str8 != null ? str8 : null;
        String str10 = lr20Var.i;
        String str11 = str10 != null ? str10 : null;
        int i = lr20Var.j;
        k40 k40Var = new k40(null, vieVar);
        g50 g50Var = lr20Var.n;
        Boolean bool = lr20Var.o;
        if (bool != null) {
            cVar = bool.booleanValue() ? a.Companion.getPUBLIC() : a.Companion.getONLY_ME();
        }
        return new h50(j, j2, j3, str, str3, str5, str7, str9, str11, i, k40Var, g50Var, cVar, lr20Var.p, null, false, false, 16384);
    }

    public static final cci b(fci fciVar) {
        guq guqVar;
        fciVar.getClass();
        kuq kuqVar = fciVar.b;
        Double dValueOf = Double.valueOf(100000.0d);
        kuqVar.getClass();
        int i = wa7.a[kuqVar.ordinal()];
        if (i == 1) {
            guqVar = new guq(iz4.j(fg9.LATITUDE, fg9.LONGITUDE), iz4.j(dValueOf, dValueOf));
        } else if (i == 2) {
            guqVar = new guq(iz4.j(fg9.REFERENCE_INDEX, fg9.ELEVATION), iz4.j(dValueOf, dValueOf));
        } else if (i == 3) {
            guqVar = new guq(kotlin.collections.a.c(fg9.ELEVATION), kotlin.collections.a.c(dValueOf));
        } else {
            if (i != 4) {
                k530.a();
                return null;
            }
            fg9 fg9Var = fg9.LATITUDE;
            fg9 fg9Var2 = fg9.LONGITUDE;
            fg9 fg9Var3 = fg9.ELEVATION;
            fg9 fg9Var4 = fg9.TIMESTAMP;
            fg9 fg9Var5 = fg9.HACCURACY;
            guqVar = new guq(iz4.j(fg9Var, fg9Var2, fg9Var3, fg9Var4, fg9Var5, fg9Var5), iz4.j(dValueOf, dValueOf, dValueOf, Double.valueOf(100.0d), dValueOf, dValueOf));
        }
        return new cci(l3j.D(fciVar.c, guqVar), fciVar.a, null);
    }
}
