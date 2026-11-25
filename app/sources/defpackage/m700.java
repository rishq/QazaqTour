package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m700 {
    public final yza a;
    public final uov b;
    public final n030 c;
    public final ofy d;
    public final f2w e;
    public final anc f;
    public final ih00 g;
    public final wpq h;
    public final qf4 i;
    public final io6 j;

    public m700(yza yzaVar, uov uovVar, n030 n030Var, ofy ofyVar, f2w f2wVar, anc ancVar, ih00 ih00Var, wpq wpqVar, qf4 qf4Var, io6 io6Var) {
        yzaVar.getClass();
        uovVar.getClass();
        ofyVar.getClass();
        wpqVar.getClass();
        io6Var.getClass();
        this.a = yzaVar;
        this.b = uovVar;
        this.c = n030Var;
        this.d = ofyVar;
        this.e = f2wVar;
        this.f = ancVar;
        this.g = ih00Var;
        this.h = wpqVar;
        this.i = qf4Var;
        this.j = io6Var;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 13901. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object a(defpackage.lvw r51, int r52, long r53, java.util.List r55, defpackage.tb60 r56, defpackage.owm r57, defpackage.yk6 r58) {
        /*
            Method dump skipped, instruction units count: 1390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m700.a(lvw, int, long, java.util.List, tb60, owm, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x0092, please report this as an issue */
    public final Object b(lvw lvwVar, ec00 ec00Var, yk6 yk6Var) {
        k700 k700Var;
        Throwable th;
        Object fctVar;
        Throwable thB;
        if (yk6Var instanceof k700) {
            k700Var = (k700) yk6Var;
            int i = k700Var.l;
            if ((i & Level.ALL_INT) != 0) {
                k700Var.l = i - Level.ALL_INT;
            } else {
                k700Var = new k700(this, yk6Var);
            }
        } else {
            k700Var = new k700(this, yk6Var);
        }
        Object obj = k700Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = k700Var.l;
        if (i2 == 0) {
            hzg.W(obj);
            try {
                ect ectVar = gct.c;
                Continuation continuation = null;
                tfj.b(lvwVar.d, "TrailDownloader", "Downloaded trail " + ec00Var.getName() + ", attempting to write to DatabaseContent", null, 12);
                io6 io6Var = this.j;
                try {
                    lhy lhyVar = new lhy(this, lvwVar, ec00Var, continuation, (byte) 11);
                    k700Var.h = lvwVar;
                    k700Var.i = ec00Var;
                    k700Var.l = 1;
                    if (ln1.K0(io6Var, lhyVar, k700Var) == vo6Var) {
                        return vo6Var;
                    }
                    lvwVar = lvwVar;
                    ec00Var = ec00Var;
                } catch (Throwable th2) {
                    th = th2;
                    lvwVar = lvwVar;
                    ec00Var = ec00Var;
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                ect ectVar3 = gct.c;
                fctVar = new fct(th);
                thB = gct.b(fctVar);
                if (thB != null) {
                    tfj.h(lvwVar.d, "TrailDownloader", "Problem storing trail " + ec00Var.getCanonicalId(), thB, null, null, 24);
                }
                return Unit.a;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ec00Var = k700Var.i;
            lvwVar = k700Var.h;
            try {
                hzg.W(obj);
            } catch (Throwable th4) {
                th = th4;
                th = th;
                ect ectVar4 = gct.c;
                fctVar = new fct(th);
            }
        }
        fctVar = Unit.a;
        ect ectVar5 = gct.c;
        thB = gct.b(fctVar);
        if (thB != null) {
            tfj.h(lvwVar.d, "TrailDownloader", "Problem storing trail " + ec00Var.getCanonicalId(), thB, null, null, 24);
        }
        return Unit.a;
    }
}
