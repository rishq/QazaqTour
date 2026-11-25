package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class juf implements il20 {
    public static final vs5 d = new vs5();
    public final pn8 a;
    public final il20 b;
    public final kk c;

    public juf(pn8 pn8Var, il20 il20Var, i550 i550Var) {
        this.a = pn8Var;
        this.b = il20Var;
        this.c = new kk(i550Var, (byte) 1);
    }

    @Override // defpackage.il20
    public final bl20 a(Class cls, fgl fglVar) {
        return this.a.containsKey(cls) ? this.c.a(cls, fglVar) : this.b.a(cls, fglVar);
    }

    @Override // defpackage.il20
    public final bl20 c(Class cls) {
        if (!this.a.containsKey(cls)) {
            return this.b.c(cls);
        }
        baj.g0();
        throw null;
    }
}
