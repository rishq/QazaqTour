package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class z110 implements f210 {
    public final m17 a;
    public final cpy b;
    public final cpy c;
    public final boolean d;
    public final n03 e;

    public z110(m17 m17Var, cpy cpyVar, cpy cpyVar2, boolean z, n03 n03Var) {
        this.a = m17Var;
        this.b = cpyVar;
        this.c = cpyVar2;
        this.d = z;
        this.e = n03Var;
    }

    public cpy b() {
        return this.c;
    }

    public cpy c() {
        return this.b;
    }

    public m17 d() {
        return this.a;
    }

    public boolean e() {
        return this.d;
    }

    @Override // defpackage.f210
    public n03 getKey() {
        return this.e;
    }
}
