package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class l8a {
    public final aih a;
    public final ufy b;
    public final g8a c;
    public final int d;
    public final Object e;
    public final v2y f;

    public l8a(aih aihVar, xs5 xs5Var, ufy ufyVar, g8a g8aVar) {
        Integer num;
        aihVar.getClass();
        xs5Var.getClass();
        this.a = aihVar;
        this.b = ufyVar;
        this.c = g8aVar;
        mys mysVar = (mys) ((zs5) xs5Var).p.b;
        this.d = Math.min((mysVar == null || (num = mysVar.o) == null) ? 100 : num.intValue(), 200);
        this.e = new Object();
        this.f = myh.b(new p37(this, (byte) 23));
    }

    public final Map a() {
        return (Map) this.f.getValue();
    }
}
