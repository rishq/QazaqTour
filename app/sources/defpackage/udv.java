package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class udv {
    public final Object a;
    public final y3e b;
    public final y3e c;
    public final Object d;
    public final lwx e;
    public final y3e f;
    public Object g;
    public int h = -1;
    public final /* synthetic */ wdv i;

    public udv(wdv wdvVar, Object obj, y3e y3eVar, y3e y3eVar2, Object obj2, lwx lwxVar, y3e y3eVar3) {
        this.i = wdvVar;
        this.a = obj;
        this.b = y3eVar;
        this.c = y3eVar2;
        this.d = obj2;
        this.e = lwxVar;
        this.f = y3eVar3;
    }

    public final void a() {
        Object obj = this.g;
        if (obj instanceof nbv) {
            ((nbv) obj).h(this.h, this.i.b);
            return;
        }
        ij9 ij9Var = obj instanceof ij9 ? (ij9) obj : null;
        if (ij9Var != null) {
            ij9Var.dispose();
        }
    }
}
