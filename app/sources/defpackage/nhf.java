package defpackage;

import ch.qos.logback.classic.Level;
import java.time.Clock;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nhf {
    public final swp a;
    public final wyr b;
    public final aq8 c;
    public final Clock d;

    public nhf(swp swpVar, wyr wyrVar, aq8 aq8Var) {
        Clock clockSystemDefaultZone = Clock.systemDefaultZone();
        clockSystemDefaultZone.getClass();
        this.a = swpVar;
        this.b = wyrVar;
        this.c = aq8Var;
        this.d = clockSystemDefaultZone;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        mhf mhfVar;
        if (yk6Var instanceof mhf) {
            mhfVar = (mhf) yk6Var;
            int i = mhfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                mhfVar.j = i - Level.ALL_INT;
            } else {
                mhfVar = new mhf(this, yk6Var);
            }
        } else {
            mhfVar = new mhf(this, yk6Var);
        }
        Object obj = mhfVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mhfVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            aq8 aq8Var = this.c;
            if (!aq8Var.a()) {
                long jMillis = this.d.millis();
                mhfVar.j = 1;
                if (aq8Var.b(jMillis, mhfVar) == vo6Var) {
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
        wyr wyrVar = this.b;
        this.a.j(wyrVar, wyrVar, (8 & 4) == 0, zwp.Unknown);
        return Unit.a;
    }
}
