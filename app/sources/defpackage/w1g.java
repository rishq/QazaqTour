package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class w1g extends n7l implements vsq {
    public lgl p;
    public q1g q;

    @Override // defpackage.n7l
    public final void V0() {
        e1();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c1(yk6 yk6Var) {
        t1g t1gVar;
        q1g q1gVar;
        if (yk6Var instanceof t1g) {
            t1gVar = (t1g) yk6Var;
            int i = t1gVar.k;
            if ((i & Level.ALL_INT) != 0) {
                t1gVar.k = i - Level.ALL_INT;
            } else {
                t1gVar = new t1g(this, yk6Var);
            }
        } else {
            t1gVar = new t1g(this, yk6Var);
        }
        Object obj = t1gVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = t1gVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            if (this.q == null) {
                q1g q1gVar2 = new q1g();
                lgl lglVar = this.p;
                t1gVar.h = q1gVar2;
                t1gVar.k = 1;
                if (lglVar.a(q1gVar2, t1gVar) == vo6Var) {
                    return vo6Var;
                }
                q1gVar = q1gVar2;
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        q1gVar = t1gVar.h;
        hzg.W(obj);
        this.q = q1gVar;
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d1(yk6 yk6Var) {
        u1g u1gVar;
        if (yk6Var instanceof u1g) {
            u1gVar = (u1g) yk6Var;
            int i = u1gVar.j;
            if ((i & Level.ALL_INT) != 0) {
                u1gVar.j = i - Level.ALL_INT;
            } else {
                u1gVar = new u1g(this, yk6Var);
            }
        } else {
            u1gVar = new u1g(this, yk6Var);
        }
        Object obj = u1gVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = u1gVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            q1g q1gVar = this.q;
            if (q1gVar != null) {
                r1g r1gVar = new r1g(q1gVar);
                lgl lglVar = this.p;
                u1gVar.j = 1;
                if (lglVar.a(r1gVar, u1gVar) == vo6Var) {
                    return vo6Var;
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        this.q = null;
        return Unit.a;
    }

    public final void e1() {
        q1g q1gVar = this.q;
        if (q1gVar != null) {
            this.p.b(new r1g(q1gVar));
            this.q = null;
        }
    }

    @Override // defpackage.vsq
    public final void m0() {
        e1();
    }

    @Override // defpackage.vsq
    public final void s(msq msqVar, nsq nsqVar, long j) {
        if (nsqVar == nsq.Main) {
            int i = msqVar.f;
            Continuation continuation = null;
            if (i == 4) {
                ln1.f0(Q0(), null, null, new v1g(this, continuation, (byte) 0), 3);
            } else if (i == 5) {
                ln1.f0(Q0(), null, null, new v1g(this, continuation, (byte) 1), 3);
            }
        }
    }
}
