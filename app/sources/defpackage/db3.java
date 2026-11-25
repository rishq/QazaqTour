package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class db3 {
    public int a;
    public int b;
    public String c;

    public static cb3 a() {
        cb3 cb3Var = new cb3();
        cb3Var.c = 0;
        cb3Var.d = "";
        return cb3Var;
    }

    public final String toString() {
        int i = this.a;
        int i2 = tq40.a;
        xt40 xt40Var = n740.c;
        Integer numValueOf = Integer.valueOf(i);
        return u.j("Response Code: ", (!xt40Var.containsKey(numValueOf) ? n740.RESPONSE_CODE_UNSPECIFIED : (n740) xt40Var.get(numValueOf)).toString(), ", Debug Message: ", this.c);
    }
}
