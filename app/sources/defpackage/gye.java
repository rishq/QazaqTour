package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gye implements bye {
    public final l9w a;
    public final b9w b;
    public final f9w c;
    public final j6b d;
    public final dte e;

    public gye(l9w l9wVar, b9w b9wVar, f9w f9wVar, j6b j6bVar, dte dteVar) {
        f9wVar.getClass();
        j6bVar.getClass();
        dteVar.getClass();
        this.a = l9wVar;
        this.b = b9wVar;
        this.c = f9wVar;
        this.d = j6bVar;
        this.e = dteVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        if (r8 == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r6, defpackage.yk6 r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof defpackage.dye
            if (r0 == 0) goto L13
            r0 = r8
            dye r0 = (defpackage.dye) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            dye r0 = new dye
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r8)
            goto L64
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            r5 = 0
            return r5
        L31:
            long r6 = r0.h
            defpackage.hzg.W(r8)
            goto L47
        L37:
            defpackage.hzg.W(r8)
            r0.h = r6
            r0.k = r4
            l9w r8 = r5.a
            java.lang.Object r8 = r8.a(r6, r0)
            if (r8 != r1) goto L47
            goto L63
        L47:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L57
            zxe r5 = new zxe
            com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger$Behavioral r6 = com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger.Behavioral.SingleTrailViewedMultipleTimes
            r5.<init>(r6)
            return r5
        L57:
            r0.h = r6
            r0.k = r3
            b9w r5 = r5.b
            java.lang.Object r8 = r5.a(r0)
            if (r8 != r1) goto L64
        L63:
            return r1
        L64:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r5 = r8.booleanValue()
            if (r5 == 0) goto L74
            zxe r5 = new zxe
            com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger$Behavioral r6 = com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger.Behavioral.MultipleDistinctTrailsViewed
            r5.<init>(r6)
            return r5
        L74:
            yxe r5 = defpackage.yxe.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gye.a(long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        eye eyeVar;
        if (yk6Var instanceof eye) {
            eyeVar = (eye) yk6Var;
            int i = eyeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                eyeVar.j = i - Level.ALL_INT;
            } else {
                eyeVar = new eye(this, yk6Var);
            }
        } else {
            eyeVar = new eye(this, yk6Var);
        }
        Object objB = eyeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = eyeVar.j;
        if (i2 == 0) {
            hzg.W(objB);
            k6o k6oVar = k6o.TRAIL;
            eyeVar.j = 1;
            objB = ((j9w) this.c).b(k6oVar, eyeVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        return ((Boolean) objB).booleanValue() ? new zxe(UpsellTrigger.Behavioral.SecondPageView) : yxe.a;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j, yk6 yk6Var) {
        fye fyeVar;
        long j2;
        aye ayeVar;
        ie10 ie10Var;
        if (yk6Var instanceof fye) {
            fyeVar = (fye) yk6Var;
            int i = fyeVar.l;
            if ((i & Level.ALL_INT) != 0) {
                fyeVar.l = i - Level.ALL_INT;
            } else {
                fyeVar = new fye(this, yk6Var);
            }
        } else {
            fyeVar = new fye(this, yk6Var);
        }
        Object objF = fyeVar.j;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = fyeVar.l;
        j6b j6bVar = this.d;
        if (i2 == 0) {
            hzg.W(objF);
            if (this.e.c() instanceof b3r) {
                ie10 ie10Var2 = ie10.h;
                fyeVar.h = j;
                fyeVar.l = 2;
                objF = j6bVar.f(ie10Var2, fyeVar);
                if (objF != obj) {
                }
            } else {
                fyeVar.h = j;
                fyeVar.l = 1;
                Object objA = a(j, fyeVar);
                if (objA != obj) {
                    return objA;
                }
            }
            return obj;
        }
        if (i2 == 1) {
            hzg.W(objF);
            return objF;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                j2 = fyeVar.h;
                hzg.W(objF);
                ayeVar = (aye) objF;
                ie10Var = ie10.h;
                fyeVar.i = ayeVar;
                fyeVar.h = j2;
                fyeVar.l = 5;
                if (j6bVar.i(ie10Var, fyeVar) == obj) {
                    return obj;
                }
                return ayeVar;
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aye ayeVar2 = fyeVar.i;
                hzg.W(objF);
                return ayeVar2;
            }
            j2 = fyeVar.h;
            hzg.W(objF);
            ayeVar = (aye) objF;
            ie10Var = ie10.h;
            fyeVar.i = ayeVar;
            fyeVar.h = j2;
            fyeVar.l = 5;
            if (j6bVar.i(ie10Var, fyeVar) == obj) {
                return obj;
            }
            return ayeVar;
        }
        j = fyeVar.h;
        hzg.W(objF);
        int i3 = cye.a[((he10) objF).ordinal()];
        if (i3 == 1) {
            fyeVar.h = j;
            fyeVar.l = 3;
            objF = b(fyeVar);
            if (objF != obj) {
                j2 = j;
                ayeVar = (aye) objF;
                ie10Var = ie10.h;
                fyeVar.i = ayeVar;
                fyeVar.h = j2;
                fyeVar.l = 5;
                if (j6bVar.i(ie10Var, fyeVar) == obj) {
                    return ayeVar;
                }
            }
        } else {
            if (i3 != 2) {
                k530.a();
                return null;
            }
            fyeVar.h = j;
            fyeVar.l = 4;
            objF = a(j, fyeVar);
            if (objF != obj) {
                j2 = j;
                ayeVar = (aye) objF;
                ie10Var = ie10.h;
                fyeVar.i = ayeVar;
                fyeVar.h = j2;
                fyeVar.l = 5;
                if (j6bVar.i(ie10Var, fyeVar) == obj) {
                    return ayeVar;
                }
            }
        }
        return obj;
    }
}
