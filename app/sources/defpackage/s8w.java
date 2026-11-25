package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s8w {
    public final f3h a;
    public final yn10 b;
    public final r53 c;
    public final qf4 d;
    public final s0o e;
    public final yif f;
    public final UpsellTrigger.Behavioral g;

    public s8w(f3h f3hVar, yn10 yn10Var, r53 r53Var, qf4 qf4Var, s0o s0oVar, yif yifVar) {
        f3hVar.getClass();
        yn10Var.getClass();
        s0oVar.getClass();
        yifVar.getClass();
        this.a = f3hVar;
        this.b = yn10Var;
        this.c = r53Var;
        this.d = qf4Var;
        this.e = s0oVar;
        this.f = yifVar;
        this.g = UpsellTrigger.Behavioral.BackOnlineUpsell;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        p8w p8wVar;
        if (yk6Var instanceof p8w) {
            p8wVar = (p8w) yk6Var;
            int i = p8wVar.j;
            if ((i & Level.ALL_INT) != 0) {
                p8wVar.j = i - Level.ALL_INT;
            } else {
                p8wVar = new p8w(this, yk6Var);
            }
        } else {
            p8wVar = new p8w(this, yk6Var);
        }
        Object objB = p8wVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = p8wVar.j;
        if (i2 == 0) {
            hzg.W(objB);
            afe afeVar = afe.b;
            p8wVar.j = 1;
            objB = ((zif) this.f).b(afeVar, p8wVar);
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
        return Boolean.valueOf(!((Boolean) objB).booleanValue());
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0080 A[PHI: r9
  0x0080: PHI (r9v14 java.lang.Object) = (r9v13 java.lang.Object), (r9v1 java.lang.Object) binds: [B:33:0x007d, B:17:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0090, code lost:
    
        if (r9 == r1) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.yk6 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.q8w
            if (r0 == 0) goto L13
            r0 = r9
            q8w r0 = (defpackage.q8w) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            q8w r0 = new q8w
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L44
            if (r2 == r7) goto L40
            if (r2 == r6) goto L3c
            if (r2 == r5) goto L38
            if (r2 != r4) goto L31
            defpackage.hzg.W(r9)
            goto L93
        L31:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            r8 = 0
            return r8
        L38:
            defpackage.hzg.W(r9)
            goto L80
        L3c:
            defpackage.hzg.W(r9)
            goto L61
        L40:
            defpackage.hzg.W(r9)
            goto L50
        L44:
            defpackage.hzg.W(r9)
            r0.j = r7
            java.lang.Object r9 = r8.a(r0)
            if (r9 != r1) goto L50
            goto L92
        L50:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto La0
            r0.j = r6
            java.lang.Object r9 = r8.c(r0)
            if (r9 != r1) goto L61
            goto L92
        L61:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto La0
            s0o r9 = r8.e
            boolean r9 = r9.isConnected()
            if (r9 == 0) goto La0
            r0.j = r5
            com.alltrails.infra.plus.upsell.domain.UpsellTrigger$Behavioral r9 = r8.g
            f3h r2 = r8.a
            i3h r2 = (defpackage.i3h) r2
            java.lang.Object r9 = r2.a(r9, r0)
            if (r9 != r1) goto L80
            goto L92
        L80:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto La0
            r0.j = r4
            yn10 r8 = r8.b
            java.lang.Object r9 = r8.c(r0)
            if (r9 != r1) goto L93
        L92:
            return r1
        L93:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            if (r9 == 0) goto L9c
            boolean r8 = r9.booleanValue()
            goto L9d
        L9c:
            r8 = r3
        L9d:
            if (r8 == 0) goto La0
            r3 = r7
        La0:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r3)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s8w.b(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(yk6 yk6Var) {
        r8w r8wVar;
        if (yk6Var instanceof r8w) {
            r8wVar = (r8w) yk6Var;
            int i = r8wVar.j;
            if ((i & Level.ALL_INT) != 0) {
                r8wVar.j = i - Level.ALL_INT;
            } else {
                r8wVar = new r8w(this, yk6Var);
            }
        } else {
            r8wVar = new r8w(this, yk6Var);
        }
        Object objA = r8wVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = r8wVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            r8wVar.j = 1;
            objA = this.c.a(r8wVar);
            if (objA != vo6Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(objA);
                return objA;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objA);
        if (((Boolean) objA).booleanValue()) {
            return Boolean.TRUE;
        }
        r8wVar.j = 2;
        Object objB = this.d.a.b(ggc.BaseOfflineMapRollout, r8wVar);
        return objB == vo6Var ? vo6Var : objB;
    }
}
