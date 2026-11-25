package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class atc {
    public final rt60 a;
    public final m3v b;

    public atc(rt60 rt60Var, m3v m3vVar) {
        this.a = rt60Var;
        this.b = m3vVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(arb arbVar, yk6 yk6Var) {
        ysc yscVar;
        byte b;
        if (yk6Var instanceof ysc) {
            yscVar = (ysc) yk6Var;
            int i = yscVar.j;
            if ((i & Level.ALL_INT) != 0) {
                yscVar.j = i - Level.ALL_INT;
            } else {
                yscVar = new ysc(this, yk6Var);
            }
        } else {
            yscVar = new ysc(this, yk6Var);
        }
        Object objE = yscVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yscVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objE);
                ect ectVar = gct.c;
                rt60 rt60Var = this.a;
                yscVar.j = 1;
                objE = rt60Var.E(arbVar, null, yscVar);
                if (objE == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objE);
            }
            fqb fqbVar = (fqb) objE;
            if (fqbVar == null) {
                b = -1;
            } else if (fqbVar instanceof eqb) {
                b = 0;
            } else if (fqbVar instanceof cqb) {
                b = 1;
            } else {
                b = fqbVar instanceof dqb ? (byte) 2 : (byte) -2;
            }
            if (b != 0) {
                if (b == 1) {
                    throw new IllegalStateException(((cqb) fqbVar).a.toString());
                }
                if (b != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                throw new IllegalStateException("Offline");
            }
            Object objH = nw4.H(((eqb) fqbVar).a);
            hzg.W(objH);
            u5v u5vVar = (u5v) objH;
            ect ectVar2 = gct.c;
            return u5vVar;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            return new fct(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0091, code lost:
    
        if (r7 == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.y3v r8, defpackage.yk6 r9) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.atc.b(y3v, yk6):java.lang.Object");
    }
}
