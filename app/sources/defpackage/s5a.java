package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s5a {
    public static final d0r c = new d0r("premium_upsell_banner_closed");
    public final k98 a;
    public final g4y b;

    public s5a(ozq ozqVar, k98 k98Var, g4y g4yVar) {
        ozqVar.getClass();
        k98Var.getClass();
        g4yVar.getClass();
        this.a = k98Var;
        this.b = g4yVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(l5a l5aVar, yk6 yk6Var) {
        m5a m5aVar;
        if (yk6Var instanceof m5a) {
            m5aVar = (m5a) yk6Var;
            int i = m5aVar.j;
            if ((i & Level.ALL_INT) != 0) {
                m5aVar.j = i - Level.ALL_INT;
            } else {
                m5aVar = new m5a(this, yk6Var);
            }
        } else {
            m5aVar = new m5a(this, yk6Var);
        }
        Object obj = m5aVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = m5aVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            qs qsVar = new qs((Object) l5aVar, (Object) this, continuation, (byte) 19);
            m5aVar.j = 1;
            if (jq6.x(this.a, qsVar, m5aVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(boolean z, yk6 yk6Var) {
        r5a r5aVar;
        if (yk6Var instanceof r5a) {
            r5aVar = (r5a) yk6Var;
            int i = r5aVar.j;
            if ((i & Level.ALL_INT) != 0) {
                r5aVar.j = i - Level.ALL_INT;
            } else {
                r5aVar = new r5a(this, yk6Var);
            }
        } else {
            r5aVar = new r5a(this, yk6Var);
        }
        Object obj = r5aVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = r5aVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            cb9 cb9Var = new cb9(z, null);
            r5aVar.j = 1;
            if (jq6.x(this.a, cb9Var, r5aVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}
