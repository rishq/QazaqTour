package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class buw implements auw {
    public final mt2 a;
    public final String b;
    public final byte[] c;
    public final String d;
    public final y9z e;
    public final boolean f;
    public final boolean g;
    public final naz h;

    public buw(mt2 mt2Var) {
        mt2Var.getClass();
        this.a = mt2Var;
        String str = mt2Var.a;
        str.getClass();
        this.b = str;
        str.getClass();
        this.c = ta20.Q(str);
        String str2 = mt2Var.b;
        str2.getClass();
        this.d = str2;
        str2.getClass();
        ta20.Q(str2);
        fgg fggVar = mt2Var.c;
        fggVar.getClass();
        this.e = new y9z(fggVar);
        this.f = mt2Var.f;
        this.g = mt2Var.e;
        tq2 tq2Var = mt2Var.d;
        tq2Var.getClass();
        this.h = new naz(tq2Var);
    }

    @Override // defpackage.auw
    public final boolean a() {
        return this.g;
    }

    @Override // defpackage.auw
    public final maz b() {
        return this.h;
    }

    @Override // defpackage.auw
    public final x9z c() {
        return this.e;
    }

    @Override // defpackage.auw
    public final String d() {
        return this.b;
    }

    @Override // defpackage.auw
    public final byte[] e() {
        return this.c;
    }

    @Override // defpackage.auw
    public final String f() {
        return this.d;
    }

    @Override // defpackage.auw
    public final boolean isValid() {
        return this.f;
    }
}
