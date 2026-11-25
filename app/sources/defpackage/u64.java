package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u64 {
    public final wvh a;
    public final xil b;
    public final vm6 c;

    public u64(wvh wvhVar, xil xilVar, vm6 vm6Var) {
        wvhVar.getClass();
        xilVar.getClass();
        vm6Var.getClass();
        this.a = wvhVar;
        this.b = xilVar;
        this.c = vm6Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, yk6 yk6Var) {
        s64 s64Var;
        vi20 vi20Var;
        if (yk6Var instanceof s64) {
            s64Var = (s64) yk6Var;
            int i = s64Var.j;
            if ((i & Level.ALL_INT) != 0) {
                s64Var.j = i - Level.ALL_INT;
            } else {
                s64Var = new s64(this, yk6Var);
            }
        } else {
            s64Var = new s64(this, yk6Var);
        }
        Object objM = s64Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = s64Var.j;
        if (i2 == 0) {
            hzg.W(objM);
            y830 y830Var = (y830) this.a.get();
            ycd ycdVarE = s9j.E(y830Var.c.E(), ((i930) y830Var.d).b, str);
            ycdVarE.getClass();
            s64Var.j = 1;
            objM = cn3.M(ycdVarE, s64Var);
            if (objM == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objM);
        }
        objM.getClass();
        Iterator it = ((Iterable) objM).iterator();
        while (it.hasNext()) {
            Object objP0 = x2j.p0(((u830) it.next()).d);
            ect ectVar = gct.c;
            if (objP0 instanceof fct) {
                objP0 = null;
            }
            hh20 hh20Var = (hh20) objP0;
            String str2 = hh20Var != null ? hh20Var.c : null;
            vi20Var = str2 != null ? new vi20(str2) : null;
            if (vi20Var != null) {
                if (vi20Var != null) {
                    return vi20Var.a;
                }
                return null;
            }
        }
        vi20Var = null;
        if (vi20Var != null) {
            return vi20Var.a;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0085  */
    /* JADX WARN: Code duplicated, block: B:34:0x0094  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cc A[PHI: r2 r12
  0x00cc: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v8 java.lang.String) binds: [B:30:0x0083, B:38:0x00ca] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r12v4 java.lang.String) = (r12v1 java.lang.String), (r12v8 java.lang.String) binds: [B:30:0x0083, B:38:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        if (r10 == r1) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.yk6 r10, java.io.File r11, java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u64.b(yk6, java.io.File, java.lang.String):java.lang.Object");
    }
}
