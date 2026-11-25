package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dvn {
    public final mxt a;
    public final e6x b;
    public final g1s c;

    public dvn(mxt mxtVar) {
        this.a = mxtVar;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        e6x e6xVarO = al6.O(aaaVar);
        this.b = e6xVarO;
        this.c = oo3.s(e6xVarO);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, isn isnVar, yk6 yk6Var) {
        avn avnVar;
        Object value;
        Object value2;
        if (yk6Var instanceof avn) {
            avnVar = (avn) yk6Var;
            int i = avnVar.k;
            if ((i & Level.ALL_INT) != 0) {
                avnVar.k = i - Level.ALL_INT;
            } else {
                avnVar = new avn(this, yk6Var);
            }
        } else {
            avnVar = new avn(this, yk6Var);
        }
        Object obj = avnVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = avnVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            e6x e6xVar = this.b;
            Object h4hVar = (j4h) ((Map) e6xVar.getValue()).get(new Long(j));
            if (h4hVar == null) {
                h4hVar = new h4h(null);
            }
            if (h4hVar instanceof h4h) {
                String str = ((h4h) h4hVar).a;
                if (str != null) {
                    do {
                        value2 = e6xVar.getValue();
                    } while (!e6xVar.k(value2, sjk.i((Map) value2, new Pair(new Long(j), new i4h(str)))));
                } else {
                    avnVar.h = isnVar;
                    avnVar.k = 1;
                    if (b(j, avnVar) == obj2) {
                        return obj2;
                    }
                }
            } else if (h4hVar instanceof i4h) {
                String str2 = ((i4h) h4hVar).a;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, sjk.i((Map) value, new Pair(new Long(j), new h4h(str2)))));
            } else if (!(h4hVar instanceof g4h)) {
                k530.a();
                return null;
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        isnVar = avnVar.h;
        hzg.W(obj);
        isnVar.invoke();
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0094, code lost:
    
        if (((defpackage.ycd) r14).collect(r2, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r12, defpackage.yk6 r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof defpackage.bvn
            if (r0 == 0) goto L13
            r0 = r14
            bvn r0 = (defpackage.bvn) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            bvn r0 = new bvn
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r14)
            goto L97
        L2a:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r11)
            r11 = 0
            return r11
        L31:
            long r12 = r0.h
            defpackage.hzg.W(r14)
            goto L84
        L37:
            defpackage.hzg.W(r14)
        L3a:
            e6x r14 = r11.b
            java.lang.Object r2 = r14.getValue()
            r5 = r2
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Long r6 = new java.lang.Long
            r6.<init>(r12)
            kotlin.Pair r7 = new kotlin.Pair
            g4h r8 = defpackage.g4h.a
            r7.<init>(r6, r8)
            java.util.Map r5 = defpackage.sjk.i(r5, r7)
            boolean r14 = r14.k(r2, r5)
            if (r14 == 0) goto L3a
            r0.h = r12
            r0.k = r4
            wc1 r5 = new wc1
            r10 = 19
            mxt r6 = r11.a
            r9 = 0
            r7 = r12
            r5.<init>(r6, r7, r9, r10)
            cgu r12 = new cgu
            r12.<init>(r5)
            mkq r13 = new mkq
            r14 = 3
            r13.<init>(r14, r9, r3)
            xdd r14 = new xdd
            r14.<init>(r12, r13, r4)
            java.lang.Object r12 = r6.d
            io6 r12 = (defpackage.io6) r12
            ycd r14 = defpackage.p45.G(r14, r12)
            if (r14 != r1) goto L83
            goto L96
        L83:
            r12 = r7
        L84:
            ycd r14 = (defpackage.ycd) r14
            cvn r2 = new cvn
            r4 = 0
            r2.<init>(r11, r12, r4)
            r0.h = r12
            r0.k = r3
            java.lang.Object r11 = r14.collect(r2, r0)
            if (r11 != r1) goto L97
        L96:
            return r1
        L97:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dvn.b(long, yk6):java.lang.Object");
    }
}
