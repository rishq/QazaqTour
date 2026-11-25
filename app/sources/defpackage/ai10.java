package defpackage;

import ch.qos.logback.classic.Level;
import java.time.Instant;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ai10 {
    public final h92 a;
    public final xil b;
    public final vm6 c;
    public final ofy d;

    public ai10(h92 h92Var, xil xilVar, vm6 vm6Var, ofy ofyVar) {
        h92Var.getClass();
        xilVar.getClass();
        vm6Var.getClass();
        ofyVar.getClass();
        this.a = h92Var;
        this.b = xilVar;
        this.c = vm6Var;
        this.d = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(wi20 wi20Var, hh20 hh20Var, yk6 yk6Var) {
        yh10 yh10Var;
        Object objA;
        if (yk6Var instanceof yh10) {
            yh10Var = (yh10) yk6Var;
            int i = yh10Var.l;
            if ((i & Level.ALL_INT) != 0) {
                yh10Var.l = i - Level.ALL_INT;
            } else {
                yh10Var = new yh10(this, yk6Var);
            }
        } else {
            yh10Var = new yh10(this, yk6Var);
        }
        yh10 yh10Var2 = yh10Var;
        Object obj = yh10Var2.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = yh10Var2.l;
        if (i2 == 0) {
            hzg.W(obj);
            long j = wi20Var.d;
            long j2 = hh20Var.a;
            vie vieVar = wi20Var.e;
            Instant instant = wi20Var.f;
            yh10Var2.h = wi20Var;
            yh10Var2.i = hh20Var;
            yh10Var2.l = 1;
            objA = this.a.a(j, j2, vieVar, instant, yh10Var2);
            if (objA != obj2) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hh20Var = yh10Var2.i;
        wi20Var = yh10Var2.h;
        hzg.W(obj);
        objA = ((gct) obj).b;
        Throwable thB = gct.b(objA);
        if (thB != null) {
            return new fct(thB);
        }
        tfj.i(this.d.a(), "VideoUpload", cy3.i(hh20Var.a, "Attached video ", " to map ", e92.a(wi20Var.d)), null, 12);
        yh10Var2.h = null;
        yh10Var2.i = null;
        yh10Var2.l = 2;
        Object objB = b(wi20Var, hh20Var, yh10Var2);
        return objB == obj2 ? obj2 : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b2, code lost:
    
        if (r20.c.a(r1, r4) == r5) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.wi20 r21, defpackage.hh20 r22, defpackage.yk6 r23) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ai10.b(wi20, hh20, yk6):java.lang.Object");
    }
}
