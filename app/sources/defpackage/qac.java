package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qac {
    public final sac a;
    public final e6x b;
    public final g1s c;
    public final e6x d;
    public final g1s e;
    public final e6x f;
    public final g1s g;
    public final e6x h;
    public final g1s i;

    public qac(sac sacVar) {
        sacVar.getClass();
        this.a = sacVar;
        e6x e6xVarO = al6.O(nac.e.a);
        this.b = e6xVarO;
        this.c = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(null);
        this.d = e6xVarO2;
        this.e = oo3.s(e6xVarO2);
        e6x e6xVarO3 = al6.O(null);
        this.f = e6xVarO3;
        this.g = oo3.s(e6xVarO3);
        e6x e6xVarO4 = al6.O(12);
        this.h = e6xVarO4;
        this.i = oo3.s(e6xVarO4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        pac pacVar;
        if (yk6Var instanceof pac) {
            pacVar = (pac) yk6Var;
            int i = pacVar.j;
            if ((i & Level.ALL_INT) != 0) {
                pacVar.j = i - Level.ALL_INT;
            } else {
                pacVar = new pac(this, yk6Var);
            }
        } else {
            pacVar = new pac(this, yk6Var);
        }
        Object objA = pacVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pacVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            pacVar.j = 1;
            objA = this.a.a(pacVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        nac nacVar = (nac) objA;
        this.b.l(nacVar.a);
        this.h.m(null, new Integer(nacVar.b));
        this.f.l(nacVar.c);
        this.d.l(nacVar.d);
        return objA;
    }
}
