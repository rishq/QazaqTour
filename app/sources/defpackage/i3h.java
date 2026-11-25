package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i3h implements f3h {
    public final oj10 a;

    public i3h(oj10 oj10Var) {
        oj10Var.getClass();
        this.a = oj10Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(UpsellTrigger.Behavioral behavioral, yk6 yk6Var) {
        h3h h3hVar;
        long jLongValue;
        long j;
        if (yk6Var instanceof h3h) {
            h3hVar = (h3h) yk6Var;
            int i = h3hVar.l;
            if ((i & Level.ALL_INT) != 0) {
                h3hVar.l = i - Level.ALL_INT;
            } else {
                h3hVar = new h3h(this, yk6Var);
            }
        } else {
            h3hVar = new h3h(this, yk6Var);
        }
        Object objJ = h3hVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = h3hVar.l;
        oj10 oj10Var = this.a;
        if (i2 == 0) {
            hzg.W(objJ);
            h3hVar.h = behavioral;
            h3hVar.l = 1;
            if (oj10Var.a(h3hVar) != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            behavioral = h3hVar.h;
            hzg.W(objJ);
        } else {
            if (i2 == 2) {
                behavioral = h3hVar.h;
                hzg.W(objJ);
                jLongValue = ((Number) objJ).longValue();
                h3hVar.h = null;
                h3hVar.i = jLongValue;
                h3hVar.l = 3;
                k98 k98Var = oj10Var.b;
                fj10 cooloff = behavioral.getCooloff();
                cooloff.getClass();
                objJ = p9q.J(k98Var, new d0r(d6e.m(cooloff.name(), "_snooze_timestamp_key")), new Long(0L), new gj10(oj10Var, (byte) 1), h3hVar);
                if (objJ != vo6Var) {
                    j = jLongValue;
                }
                return vo6Var;
            }
            if (i2 != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = h3hVar.i;
            hzg.W(objJ);
        }
        return Boolean.valueOf(Math.max(j, ((Number) objJ).longValue()) > System.currentTimeMillis());
        h3hVar.h = behavioral;
        h3hVar.l = 2;
        k98 k98Var2 = oj10Var.b;
        fj10 cooloff2 = behavioral.getCooloff();
        cooloff2.getClass();
        objJ = p9q.J(k98Var2, new d0r(d6e.m(cooloff2.name(), "_upsell_cooloff_timestamp_key")), new Long(0L), new gj10(oj10Var, (byte) 3), h3hVar);
        if (objJ != vo6Var) {
            jLongValue = ((Number) objJ).longValue();
            h3hVar.h = null;
            h3hVar.i = jLongValue;
            h3hVar.l = 3;
            k98 k98Var3 = oj10Var.b;
            fj10 cooloff3 = behavioral.getCooloff();
            cooloff3.getClass();
            objJ = p9q.J(k98Var3, new d0r(d6e.m(cooloff3.name(), "_snooze_timestamp_key")), new Long(0L), new gj10(oj10Var, (byte) 1), h3hVar);
            if (objJ != vo6Var) {
                j = jLongValue;
                return Boolean.valueOf(Math.max(j, ((Number) objJ).longValue()) > System.currentTimeMillis());
            }
        }
        return vo6Var;
    }
}
