package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o0u implements hi00 {
    public final c0u a;
    public final dc8 b;

    public o0u(c0u c0uVar, dc8 dc8Var) {
        dc8Var.getClass();
        this.a = c0uVar;
        this.b = dc8Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        if ((r8 instanceof defpackage.dv3) != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r6, defpackage.yk6 r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof defpackage.n0u
            if (r0 == 0) goto L13
            r0 = r8
            n0u r0 = (defpackage.n0u) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            n0u r0 = new n0u
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L2e
            if (r2 != r4) goto L28
            defpackage.hzg.W(r8)
            goto L3c
        L28:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            return r3
        L2e:
            defpackage.hzg.W(r8)
            r0.j = r4
            c0u r5 = r5.a
            java.lang.Object r8 = r5.a(r6, r0)
            if (r8 != r1) goto L3c
            return r1
        L3c:
            ev3 r8 = (defpackage.ev3) r8
            if (r8 == 0) goto L53
            boolean r5 = r8 instanceof defpackage.cv3
            if (r5 == 0) goto L49
            cv3 r8 = (defpackage.cv3) r8
            azt r3 = r8.a
            goto L4d
        L49:
            boolean r5 = r8 instanceof defpackage.dv3
            if (r5 == 0) goto L53
        L4d:
            l0u r5 = new l0u
            r5.<init>(r3)
            return r5
        L53:
            defpackage.k530.a()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o0u.a(long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.hi00
    public final Object b(long j, Continuation continuation) {
        m0u m0uVar;
        if (continuation instanceof m0u) {
            m0uVar = (m0u) continuation;
            int i = m0uVar.j;
            if ((i & Level.ALL_INT) != 0) {
                m0uVar.j = i - Level.ALL_INT;
            } else {
                m0uVar = new m0u(this, (yk6) continuation);
            }
        } else {
            m0uVar = new m0u(this, (yk6) continuation);
        }
        Object objA = m0uVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = m0uVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            qa8 qa8Var = (qa8) CollectionsKt.firstOrNull(this.b.K(j));
            Long l = qa8Var != null ? qa8Var.f : null;
            if (l != null) {
                long jLongValue = l.longValue();
                m0uVar.j = 1;
                objA = a(jLongValue, m0uVar);
                if (objA == obj) {
                    return obj;
                }
            }
            return new l0u(null);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objA);
        l0u l0uVar = (l0u) objA;
        if (l0uVar != null) {
            return l0uVar;
        }
        return new l0u(null);
    }
}
