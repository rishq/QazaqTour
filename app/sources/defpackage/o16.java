package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class o16 {
    public final p56 a;
    public final hm2 b;
    public final q0b c;
    public final gif d;
    public final io6 e;
    public final hpr f = new hpr();
    public final al5 g = new al5();

    public o16(p56 p56Var, hm2 hm2Var, q0b q0bVar, gif gifVar, io6 io6Var) {
        this.a = p56Var;
        this.b = hm2Var;
        this.c = q0bVar;
        this.d = gifVar;
        this.e = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, yk6 yk6Var) {
        m16 m16Var;
        if (yk6Var instanceof m16) {
            m16Var = (m16) yk6Var;
            int i = m16Var.j;
            if ((i & Level.ALL_INT) != 0) {
                m16Var.j = i - Level.ALL_INT;
            } else {
                m16Var = new m16(this, yk6Var);
            }
        } else {
            m16Var = new m16(this, yk6Var);
        }
        Object connectionIntegrationsResultAsSuspend = m16Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = m16Var.j;
        if (i2 == 0) {
            hzg.W(connectionIntegrationsResultAsSuspend);
            m16Var.j = 1;
            connectionIntegrationsResultAsSuspend = this.a.getConnectionIntegrationsResultAsSuspend(j, m16Var);
            if (connectionIntegrationsResultAsSuspend == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(connectionIntegrationsResultAsSuspend);
        }
        z36 z36Var = z36.c;
        return fos.x((y36) connectionIntegrationsResultAsSuspend);
    }

    public final long b() {
        return this.b.k.p();
    }

    public final ehn c() {
        return new nhn(new qin(new nhn(new nhn(this.f, (byte) 1), (byte) 0), new f84(new oi5((byte) 14), (byte) 11), (byte) 0).B(new jvp()), (byte) 0).w(this.d);
    }

    public final ne5 d(String str) {
        str.getClass();
        z36 z36Var = z36.c;
        this.f.g(fos.B());
        return this.a.putFacebookToken(b(), new b9c(null, null, str, 3, null)).f(new l16(this, (byte) 1)).k(this.c);
    }

    public final void e() {
        al5 al5Var = this.g;
        al5Var.d();
        ddw<y36> connectionIntegrations = this.a.getConnectionIntegrations(b());
        f84 f84Var = new f84(new oi5((byte) 17), (byte) 8);
        connectionIntegrations.getClass();
        byte b = 1;
        al5Var.a(ln1.D0(new qin(new bfw(connectionIntegrations, f84Var, b).m().s(new f84(new k16(this, b), (byte) 12), Integer.MAX_VALUE), new f84(new oi5((byte) 16), HttpConstants.CR), (byte) 2).E(this.c), "ConnectionIntegrationsWorker", null, null, new k16(this, (byte) 2), 6));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(long j, yk6 yk6Var) {
        n16 n16Var;
        Object fctVar;
        if (yk6Var instanceof n16) {
            n16Var = (n16) yk6Var;
            int i = n16Var.j;
            if ((i & Level.ALL_INT) != 0) {
                n16Var.j = i - Level.ALL_INT;
            } else {
                n16Var = new n16(this, yk6Var);
            }
        } else {
            n16Var = new n16(this, yk6Var);
        }
        Object objRemoveSyncedContacts = n16Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = n16Var.j;
        try {
            if (i2 == 0) {
                hzg.W(objRemoveSyncedContacts);
                ect ectVar = gct.c;
                p56 p56Var = this.a;
                n16Var.j = 1;
                objRemoveSyncedContacts = p56Var.removeSyncedContacts(j, n16Var);
                if (objRemoveSyncedContacts == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objRemoveSyncedContacts);
            }
            fctVar = (l36) objRemoveSyncedContacts;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        if (!(fctVar instanceof fct)) {
            e();
        }
        return fctVar;
    }
}
