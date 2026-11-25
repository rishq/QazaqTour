package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b4v {
    public static final yob a(t3v t3vVar) {
        t3vVar.getClass();
        String str = t3vVar.a;
        dpb dpbVar = dpb.PLACE;
        String str2 = t3vVar.c;
        return new yob(str, dpbVar, str2, null, new veb(t3vVar.e, str, null, null, 0.0d, str2, t3vVar.f, null, dpbVar, t3vVar.j, t3vVar.h, t3vVar.i, null, null, 115296), t3vVar.b, null, null, t3vVar.d, null, null, t3vVar.g, null, null, null, null, null, false, 0.0d, null, null, null, t3vVar.k, null, null, 125824456);
    }

    public static final yob b(x3v x3vVar) {
        epb epbVar;
        x3vVar.getClass();
        String str = x3vVar.a;
        dpb dpbVar = dpb.TRAIL;
        String str2 = x3vVar.c;
        String str3 = x3vVar.b;
        String str4 = x3vVar.d;
        Long l = x3vVar.e;
        long jLongValue = l != null ? l.longValue() : 0L;
        String str5 = x3vVar.a;
        String str6 = x3vVar.f;
        str5.getClass();
        ysb ysbVar = new ysb(null, new s60("", "", str5, str5, "", null, q60.b, ""), new y60(-1L, jLongValue, new x60(null, str6), 0L), new c900(), new i70(new h70(null, null, null, null, null, null, null, null, null), new vie(0.0d, 0.0d, (n3l) null)), null, 0.0d, new z70(0, 0, 0, 0), new f80(2), 0.0d);
        v3v v3vVar = x3vVar.g;
        if (v3vVar != null) {
            String str7 = v3vVar.a;
            Double d = v3vVar.b;
            g600 g600Var = v3vVar.c;
            epbVar = new epb(str7, d, g600Var != null ? g600Var.toLabel() : null, v3vVar.d, v3vVar.f, v3vVar.g);
        } else {
            epbVar = null;
        }
        return new yob(str, dpbVar, str2, ysbVar, null, str3, null, null, str4, null, null, null, null, null, null, null, null, false, 0.0d, null, null, epbVar, null, null, null, 130022864);
    }
}
