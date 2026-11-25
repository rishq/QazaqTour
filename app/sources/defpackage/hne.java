package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hne {
    public final zfk a;
    public final s9 b;

    public hne(zfk zfkVar, s9 s9Var) {
        s9Var.getClass();
        this.a = zfkVar;
        this.b = s9Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        gne gneVar;
        Object objA;
        if (yk6Var instanceof gne) {
            gneVar = (gne) yk6Var;
            int i = gneVar.j;
            if ((i & Level.ALL_INT) != 0) {
                gneVar.j = i - Level.ALL_INT;
            } else {
                gneVar = new gne(this, yk6Var);
            }
        } else {
            gneVar = new gne(this, yk6Var);
        }
        Object obj = gneVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = gneVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            s9 s9Var = this.b;
            s9Var.getClass();
            ws10 ws10Var = s9Var.a.k;
            ws10Var.getClass();
            long jN = ws10Var.n();
            gneVar.j = 1;
            objA = this.a.a(jN, gneVar, "track");
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        List list = (List) (objA instanceof fct ? null : objA);
        return new Integer(list != null ? list.size() : 0);
    }
}
