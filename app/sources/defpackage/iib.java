package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iib {
    public final /* synthetic */ byte a;
    public final j6b b;

    public iib(j6b j6bVar, byte b) {
        this.a = b;
        j6bVar.getClass();
        switch (b) {
            case 1:
                this.b = j6bVar;
                break;
            default:
                this.b = j6bVar;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    public final Object a(yk6 yk6Var) {
        hib hibVar;
        bol bolVar;
        byte b = this.a;
        j6b j6bVar = this.b;
        switch (b) {
            case 0:
                if (yk6Var instanceof hib) {
                    hibVar = (hib) yk6Var;
                    int i = hibVar.j;
                    if ((i & Level.ALL_INT) != 0) {
                        hibVar.j = i - Level.ALL_INT;
                    } else {
                        hibVar = new hib(this, yk6Var);
                    }
                } else {
                    hibVar = new hib(this, yk6Var);
                }
                Object objF = hibVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = hibVar.j;
                if (i2 == 0) {
                    hzg.W(objF);
                    gib gibVar = gib.h;
                    hibVar.j = 1;
                    objF = j6bVar.f(gibVar, hibVar);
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
                return Boolean.valueOf(objF == fib.TREATMENT);
            default:
                if (yk6Var instanceof bol) {
                    bolVar = (bol) yk6Var;
                    int i3 = bolVar.j;
                    if ((i3 & Level.ALL_INT) != 0) {
                        bolVar.j = i3 - Level.ALL_INT;
                    } else {
                        bolVar = new bol(this, yk6Var);
                    }
                } else {
                    bolVar = new bol(this, yk6Var);
                }
                Object objF2 = bolVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = bolVar.j;
                if (i4 == 0) {
                    hzg.W(objF2);
                    ynl ynlVar = ynl.h;
                    bolVar.j = 1;
                    objF2 = j6bVar.f(ynlVar, bolVar);
                    if (objF2 == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(objF2);
                }
                return Boolean.valueOf(objF2 == col.TREATMENT);
        }
    }
}
