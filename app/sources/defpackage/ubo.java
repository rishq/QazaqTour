package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ubo implements ri6 {
    public final qi6 a;
    public final vbo b;

    public ubo(qi6 qi6Var, vbo vboVar) {
        qi6Var.getClass();
        vboVar.getClass();
        this.a = qi6Var;
        this.b = vboVar;
    }

    @Override // defpackage.ri6
    public final ri6 a(zl8 zl8Var, Object obj) {
        vbo vboVar = this.b;
        Map map = vboVar.a;
        map.getClass();
        Object fj6Var = map.get(zl8Var);
        if (fj6Var == null) {
            fj6Var = new fj6(zl8Var);
            map.put(zl8Var, fj6Var);
        }
        return new ubo(this.a.b((ej6) fj6Var, obj), vboVar);
    }

    @Override // defpackage.ri6
    public final Object b(zl8 zl8Var) {
        Map map = this.b.a;
        map.getClass();
        Object fj6Var = map.get(zl8Var);
        if (fj6Var == null) {
            fj6Var = new fj6(zl8Var);
            map.put(zl8Var, fj6Var);
        }
        return this.a.a((ej6) fj6Var);
    }

    public ubo(qi6 qi6Var) {
        this(qi6Var, vbo.b);
    }
}
