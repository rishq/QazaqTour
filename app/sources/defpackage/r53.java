package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r53 {
    public final j6b a;

    public r53(j6b j6bVar, byte b) {
        j6bVar.getClass();
        switch (b) {
            case 1:
                this.a = j6bVar;
                break;
            case 2:
                this.a = j6bVar;
                break;
            default:
                this.a = j6bVar;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(yk6 yk6Var) {
        q53 q53Var;
        if (yk6Var instanceof q53) {
            q53Var = (q53) yk6Var;
            int i = q53Var.j;
            if ((i & Level.ALL_INT) != 0) {
                q53Var.j = i - Level.ALL_INT;
            } else {
                q53Var = new q53(this, yk6Var);
            }
        } else {
            q53Var = new q53(this, yk6Var);
        }
        Object objF = q53Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = q53Var.j;
        if (i2 == 0) {
            hzg.W(objF);
            n53 n53Var = n53.h;
            q53Var.j = 1;
            objF = this.a.f(n53Var, q53Var);
            if (objF == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objF);
        }
        return Boolean.valueOf(objF == y53.TREATMENT);
    }
}
