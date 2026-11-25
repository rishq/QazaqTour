package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u8y {
    public final yza a;
    public final qpv b;
    public final ofy c;

    public u8y(yza yzaVar, qpv qpvVar, ofy ofyVar) {
        yzaVar.getClass();
        qpvVar.getClass();
        ofyVar.getClass();
        this.a = yzaVar;
        this.b = qpvVar;
        this.c = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object a(long j, long j2, yk6 yk6Var) {
        r8y r8yVar;
        Object objA;
        long j3;
        if (yk6Var instanceof r8y) {
            r8yVar = (r8y) yk6Var;
            int i = r8yVar.k;
            if ((i & Level.ALL_INT) != 0) {
                r8yVar.k = i - Level.ALL_INT;
            } else {
                r8yVar = new r8y(this, yk6Var);
            }
        } else {
            r8yVar = new r8y(this, yk6Var);
        }
        r8y r8yVar2 = r8yVar;
        Object obj = r8yVar2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = r8yVar2.k;
        if (i2 == 0) {
            hzg.W(obj);
            s8y s8yVar = new s8y(this, j, j2, null);
            t8y t8yVar = new t8y(2, null);
            r8yVar2.h = j;
            r8yVar2.k = 1;
            objA = this.a.a(s8yVar, t8yVar, r8yVar2);
            if (objA == vo6Var) {
                return vo6Var;
            }
            j3 = j;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j3 = r8yVar2.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB != null) {
            tfj.k(this.c.a(), "TagalongUntagForMapImpl", d6e.i(j3, "Error deleting tagalong tag for mapId: "), thB, null, null, 24);
        }
        return objA;
    }
}
