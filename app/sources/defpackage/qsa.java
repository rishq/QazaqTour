package defpackage;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qsa implements psa {
    public final xs5 a;
    public final c1g b;
    public final xm1 c;
    public final ia9 d;
    public final Integer e;
    public final qyn f;
    public final ConcurrentHashMap g;

    public qsa(xs5 xs5Var, c1g c1gVar, xm1 xm1Var, ia9 ia9Var, Integer num, qyn qynVar) {
        xs5Var.getClass();
        xm1Var.getClass();
        this.a = xs5Var;
        this.b = c1gVar;
        this.c = xm1Var;
        this.d = ia9Var;
        this.e = num;
        this.f = qynVar;
        this.g = new ConcurrentHashMap();
    }

    public final void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.g.put(str, str2);
    }

    public final nsa b() {
        zs5 zs5Var = (zs5) this.a;
        ov9 ov9Var = zs5Var.f;
        String str = (String) ov9Var.g;
        String str2 = (String) ov9Var.h;
        String str3 = (String) ov9Var.e;
        mo1 mo1Var = zs5Var.y;
        String str4 = (String) ov9Var.b;
        String str5 = (String) ov9Var.c;
        String str6 = (String) ov9Var.d;
        String value = this.c.getValue();
        c1g c1gVar = this.b;
        String strT = c1gVar.t();
        String strV = c1gVar.v();
        String str7 = (String) this.f.invoke();
        String strF = c1gVar.f();
        String strR = c1gVar.r();
        ia9 ia9Var = this.d;
        r3y r3yVar = ia9Var.b;
        String str8 = r3yVar.f;
        String str9 = r3yVar.g;
        String archName = zs5Var.z.getArchName();
        Boolean bool = ia9Var.d;
        long jLongValue = ((Number) ia9Var.i.getValue()).longValue();
        String str10 = r3yVar.b;
        String str11 = r3yVar.a;
        String str12 = r3yVar.d;
        String str13 = r3yVar.e;
        String str14 = ia9Var.e;
        int i = ia9Var.h;
        Boolean bool2 = ia9Var.f;
        String str15 = ia9Var.j;
        Map mapM = sjk.m(this.g);
        return new nsa(str, mo1Var, str4, str3, str5, str6, value, str2, this.e, str7, strF, strT, strV, strR, str8, str9, archName, bool, Long.valueOf(jLongValue), str10, str11, str12, str13, str14, Integer.valueOf(i), bool2, str15, mapM, 2048);
    }
}
