package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import java.io.IOException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oj10 {
    public final g4y a;
    public final k98 b;
    public final k98 c;
    public final tfj d;

    public oj10(g4y g4yVar, k98 k98Var, k98 k98Var2, tfj tfjVar) {
        g4yVar.getClass();
        k98Var.getClass();
        k98Var2.getClass();
        tfjVar.getClass();
        this.a = g4yVar;
        this.b = k98Var;
        this.c = k98Var2;
        this.d = tfjVar;
    }

    public static Object c(oj10 oj10Var, UpsellTrigger.Behavioral behavioral, yk6 yk6Var) {
        long jM416getSnoozeDurationUwyO8pc = behavioral.getCooloff().m416getSnoozeDurationUwyO8pc();
        k98 k98Var = oj10Var.b;
        fj10 cooloff = behavioral.getCooloff();
        cooloff.getClass();
        d0r d0rVar = new d0r(d6e.m(cooloff.name(), "_upsell_cooloff_timestamp_key"));
        ((duy) oj10Var.a).getClass();
        Object objL = p9q.L(k98Var, d0rVar, new Long(wu9.f(jM416getSnoozeDurationUwyO8pc) + System.currentTimeMillis()), new gj10(oj10Var, (byte) 0), yk6Var);
        return objL == vo6.COROUTINE_SUSPENDED ? objL : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
    
        if (r7.H(r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.yk6 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.lj10
            if (r0 == 0) goto L13
            r0 = r7
            lj10 r0 = (defpackage.lj10) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            lj10 r0 = new lj10
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            k98 r3 = r6.b
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2c
            defpackage.hzg.W(r7)
            goto L64
        L2c:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L33:
            defpackage.hzg.W(r7)
            goto L4c
        L37:
            defpackage.hzg.W(r7)
            d0r r7 = new d0r
            java.lang.String r2 = "upsell_cooloff_legacy_migrations_key"
            r7.<init>(r2)
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.j = r5
            java.lang.Object r7 = defpackage.p9q.K(r3, r7, r2, r0)
            if (r7 != r1) goto L4c
            goto L63
        L4c:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L67
            zxm r7 = new zxm
            k98 r6 = r6.c
            r7.<init>(r3, r6)
            r0.j = r4
            java.lang.Object r6 = r7.H(r0)
            if (r6 != r1) goto L64
        L63:
            return r1
        L64:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L67:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oj10.a(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v6 */
    public final Object b(UpsellTrigger.Behavioral behavioral, yk6 yk6Var) {
        mj10 mj10Var;
        if (yk6Var instanceof mj10) {
            mj10Var = (mj10) yk6Var;
            int i = mj10Var.j;
            if ((i & Level.ALL_INT) != 0) {
                mj10Var.j = i - Level.ALL_INT;
            } else {
                mj10Var = new mj10(this, yk6Var);
            }
        } else {
            mj10Var = new mj10(this, yk6Var);
        }
        Object obj = mj10Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mj10Var.j;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                k98 k98Var = this.b;
                nj10 nj10Var = new nj10(behavioral, null);
                mj10Var.j = 1;
                Object objX = jq6.x(k98Var, nj10Var, mj10Var);
                this = objX;
                if (objX == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                this = this;
            }
        } catch (IOException e) {
            tfj.k(this.d, "UpsellCooloffDatastoreRepository", "Error clearing upsell cooloff and snooze in Datastore", e, null, null, 24);
        }
        return Unit.a;
    }
}
