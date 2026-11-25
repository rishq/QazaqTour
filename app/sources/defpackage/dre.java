package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dre {
    public final j6b a;
    public final s9 b;

    public dre(j6b j6bVar, s9 s9Var) {
        j6bVar.getClass();
        s9Var.getClass();
        this.a = j6bVar;
        this.b = s9Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(r20 r20Var, yk6 yk6Var) {
        cre creVar;
        if (yk6Var instanceof cre) {
            creVar = (cre) yk6Var;
            int i = creVar.k;
            if ((i & Level.ALL_INT) != 0) {
                creVar.k = i - Level.ALL_INT;
            } else {
                creVar = new cre(this, yk6Var);
            }
        } else {
            creVar = new cre(this, yk6Var);
        }
        Object objF = creVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = creVar.k;
        Object obj = ttp.a;
        j6b j6bVar = this.a;
        if (i2 == 0) {
            hzg.W(objF);
            s9 s9Var = this.b;
            s9Var.getClass();
            ws10 ws10Var = s9Var.a.k;
            ws10Var.getClass();
            if (ws10Var.s() && r20Var != r20.Discount) {
                nl10 nl10Var = nl10.h;
                creVar.h = this;
                creVar.k = 1;
                objF = j6bVar.f(nl10Var, creVar);
                if (objF != vo6Var) {
                }
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wtp wtpVar = (wtp) creVar.h;
            hzg.W(objF);
            return wtpVar;
        }
        this = (dre) creVar.h;
        hzg.W(objF);
        this.getClass();
        int i3 = bre.a[((ml10) objF).ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                obj = utp.a;
            } else {
                if (i3 != 3) {
                    k530.a();
                    return null;
                }
                obj = vtp.a;
            }
        }
        nl10 nl10Var2 = nl10.h;
        creVar.h = obj;
        creVar.k = 2;
        return j6bVar.i(nl10Var2, creVar) == vo6Var ? vo6Var : obj;
    }
}
