package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wuk extends bl20 {
    public final zz5 c;
    public final wic d;
    public final g0r e;
    public final w520 f;
    public final m4w g;
    public final e6x h;
    public final g1s i;

    public wuk(zz5 zz5Var, wic wicVar, g0r g0rVar, w520 w520Var, i710 i710Var) {
        zz5Var.getClass();
        wicVar.getClass();
        g0rVar.getClass();
        i710Var.getClass();
        this.c = zz5Var;
        this.d = wicVar;
        this.e = g0rVar;
        this.f = w520Var;
        Continuation continuation = null;
        m4w m4wVarC = cn1.c(1, 0, null, 6);
        this.g = m4wVarC;
        e6x e6xVarO = al6.O(Boolean.valueOf(g0rVar.a.getBoolean("HAS_DIMISSED_MEMBER_SEARCH_PROMPT", false)));
        this.h = e6xVarO;
        this.i = oo3.U(ued.c(i710Var.h, new jnz(continuation, (Object) new nfd(o41.u(j740.v(m4wVarC), aoy.a), e6xVarO, new uuk(this, continuation, (byte) 0)), (byte) 5)), a930.G(this), new t4x(5000L, Long.MAX_VALUE), yuk.a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B6(String str, yk6 yk6Var) {
        vuk vukVar;
        if (yk6Var instanceof vuk) {
            vukVar = (vuk) yk6Var;
            int i = vukVar.k;
            if ((i & Level.ALL_INT) != 0) {
                vukVar.k = i - Level.ALL_INT;
            } else {
                vukVar = new vuk(this, yk6Var);
            }
        } else {
            vukVar = new vuk(this, yk6Var);
        }
        Object objK0 = vukVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vukVar.k;
        if (i2 == 0) {
            hzg.W(objK0);
            vukVar.h = str;
            vukVar.k = 1;
            w520 w520Var = this.f;
            objK0 = ln1.K0(w520Var.a, new v520(w520Var, str, null), vukVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = vukVar.h;
            hzg.W(objK0);
        }
        String str2 = str;
        p520 p520Var = (p520) objK0;
        if (p520Var != null) {
            if (p520Var instanceof o520) {
                List list = ((o520) p520Var).a;
                int size = list.size();
                zz5 zz5Var = this.c;
                zz5Var.getClass();
                str2.getClass();
                zz5Var.b.b(new tuk(size, str2.length(), str2));
                return list.isEmpty() ? new avk(str2) : new xuk(str2, list);
            }
            if (p520Var instanceof n520) {
                return new zuk(str2);
            }
        }
        k530.a();
        return null;
    }
}
