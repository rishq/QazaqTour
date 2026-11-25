package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class htc {
    public final yza a;
    public final qpv b;
    public final ofy c;

    public htc(yza yzaVar, qpv qpvVar, ofy ofyVar) {
        yzaVar.getClass();
        qpvVar.getClass();
        ofyVar.getClass();
        this.a = yzaVar;
        this.b = qpvVar;
        this.c = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, yk6 yk6Var) {
        etc etcVar;
        Object objA;
        if (yk6Var instanceof etc) {
            etcVar = (etc) yk6Var;
            int i = etcVar.k;
            if ((i & Level.ALL_INT) != 0) {
                etcVar.k = i - Level.ALL_INT;
            } else {
                etcVar = new etc(this, yk6Var);
            }
        } else {
            etcVar = new etc(this, yk6Var);
        }
        Object obj = etcVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = etcVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            ftc ftcVar = new ftc(this, j, null);
            gtc gtcVar = new gtc(2, null);
            etcVar.h = j;
            etcVar.k = 1;
            objA = this.a.a(ftcVar, gtcVar, etcVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = etcVar.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB != null) {
            tfj.k(this.c.a(), "FetchTagalongInvitationForMapImpl", d6e.i(j, "Error fetching tagalong invitation for mapId: "), thB, null, null, 24);
        }
        return objA;
    }
}
