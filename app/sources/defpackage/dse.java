package defpackage;

import ch.qos.logback.classic.Level;
import java.io.Serializable;
import java.time.ZoneId;
import java.time.ZonedDateTime;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dse implements hq10 {
    public final r7s a;
    public final pcz b;
    public final sfk c;
    public final gvi d;
    public final io6 e;

    public dse(r7s r7sVar, pcz pczVar, sfk sfkVar, gvi gviVar, io6 io6Var) {
        r7sVar.getClass();
        pczVar.getClass();
        sfkVar.getClass();
        gviVar.getClass();
        io6Var.getClass();
        this.a = r7sVar;
        this.b = pczVar;
        this.c = sfkVar;
        this.d = gviVar;
        this.e = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(ggz ggzVar, Long l, yk6 yk6Var) {
        bse bseVar;
        ggz ggzVar2;
        Long l2;
        Object objF;
        if (yk6Var instanceof bse) {
            bseVar = (bse) yk6Var;
            int i = bseVar.l;
            if ((i & Level.ALL_INT) != 0) {
                bseVar.l = i - Level.ALL_INT;
            } else {
                bseVar = new bse(this, yk6Var);
            }
        } else {
            bseVar = new bse(this, yk6Var);
        }
        Object obj = bseVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bseVar.l;
        gvi gviVar = this.d;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                ggzVar2 = ggzVar;
                bseVar.h = ggzVar2;
                l2 = l;
                bseVar.i = l2;
                bseVar.l = 1;
                objF = gviVar.f(bseVar);
                if (objF != vo6Var) {
                }
                return vo6Var;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    hzg.W(obj);
                    return ((gct) obj).b;
                }
                if (i2 == 3) {
                    hzg.W(obj);
                    return ((gct) obj).b;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l2 = bseVar.i;
            ggz ggzVar3 = bseVar.h;
            hzg.W(obj);
            objF = obj;
            ggzVar2 = ggzVar3;
            Long l3 = l2;
            jri jriVar = (jri) objF;
            if (jriVar != null) {
                String uid = ggzVar2.getUid();
                uid.getClass();
                jri jriVarA = jri.a(jriVar, 0L, l3, null, null, uid, 375);
                bseVar.h = null;
                bseVar.i = null;
                bseVar.l = 2;
                Object objK = gviVar.k(jriVarA, bseVar);
                if (objK != vo6Var) {
                    return objK;
                }
            } else {
                String string = ZonedDateTime.now().toInstant().toString();
                string.getClass();
                String uid2 = ggzVar2.getUid();
                uid2.getClass();
                nri nriVar = new nri(l3, string, uid2, ZoneId.systemDefault().getId());
                bseVar.h = null;
                bseVar.i = null;
                bseVar.l = 3;
                Object objB = gviVar.b(nriVar, bseVar);
                if (objB != vo6Var) {
                    return objB;
                }
            }
            return vo6Var;
        } catch (Exception e) {
            ect ectVar = gct.c;
            return new fct(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.hq10
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Serializable a(yk6 yk6Var) {
        cse cseVar;
        Object fctVar;
        if (yk6Var instanceof cse) {
            cseVar = (cse) yk6Var;
            int i = cseVar.j;
            if ((i & Level.ALL_INT) != 0) {
                cseVar.j = i - Level.ALL_INT;
            } else {
                cseVar = new cse(this, yk6Var);
            }
        } else {
            cseVar = new cse(this, yk6Var);
        }
        Object objK0 = cseVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cseVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objK0);
                ect ectVar = gct.c;
                io6 io6Var = this.e;
                xb1 xb1Var = new xb1(this, null);
                cseVar.j = 1;
                objK0 = ln1.K0(io6Var, xb1Var, cseVar);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objK0);
            }
            gct gctVar = (gct) objK0;
            Object obj = gctVar.b;
            fctVar = gctVar;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        return thB == null ? (gct) fctVar : new gct(new fct(thB));
    }
}
