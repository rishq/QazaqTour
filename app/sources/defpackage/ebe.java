package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ebe {
    public final x700 a;

    public ebe(x700 x700Var) {
        x700Var.getClass();
        this.a = x700Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, yk6 yk6Var) {
        abe abeVar;
        if (yk6Var instanceof abe) {
            abeVar = (abe) yk6Var;
            int i = abeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                abeVar.j = i - Level.ALL_INT;
            } else {
                abeVar = new abe(this, yk6Var);
            }
        } else {
            abeVar = new abe(this, yk6Var);
        }
        Object objO = abeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = abeVar.j;
        if (i2 == 0) {
            hzg.W(objO);
            dbe dbeVarB = b(j);
            abeVar.j = 1;
            objO = cn3.O(dbeVarB, abeVar);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objO);
        }
        w700 w700Var = (w700) objO;
        return w700Var == null ? new w700(false, false, false, false) : w700Var;
    }

    public final dbe b(long j) {
        return new dbe(mwr.F(this.a.a, false, new String[]{"trail_gallery_sections_available"}, new f9s(j, (byte) 17)), (byte) 0);
    }
}
