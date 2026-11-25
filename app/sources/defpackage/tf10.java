package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tf10 {
    public final ba20 a;
    public final hm2 b;
    public final s9 c;
    public final wo4 d;
    public final ofy e;

    public tf10(ba20 ba20Var, hm2 hm2Var, s9 s9Var, wo4 wo4Var, ofy ofyVar) {
        ba20Var.getClass();
        hm2Var.getClass();
        s9Var.getClass();
        wo4Var.getClass();
        ofyVar.getClass();
        this.a = ba20Var;
        this.b = hm2Var;
        this.c = s9Var;
        this.d = wo4Var;
        this.e = ofyVar;
    }

    public final Object a(pee peeVar, yk6 yk6Var) {
        s9 s9Var = this.c;
        s9Var.getClass();
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        ArrayList arrayListO0 = CollectionsKt.O0(ws10Var.h());
        arrayListO0.remove(peeVar.getSerializedName());
        Object objC = c(new xf1(arrayListO0, (byte) 8), yk6Var);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (objC != vo6Var) {
            objC = Unit.a;
        }
        return objC == vo6Var ? objC : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006b, code lost:
    
        if (r1 == r3) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.wq10 r19, defpackage.yk6 r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r20
            boolean r2 = r1 instanceof defpackage.rf10
            if (r2 == 0) goto L17
            r2 = r1
            rf10 r2 = (defpackage.rf10) r2
            int r3 = r2.k
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.k = r3
            goto L1c
        L17:
            rf10 r2 = new rf10
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.i
            vo6 r3 = defpackage.vo6.COROUTINE_SUSPENDED
            int r4 = r2.k
            r5 = 12
            java.lang.String r6 = "UpdateUserPremiumStatusOnClient"
            r7 = 0
            r8 = 2
            r9 = 1
            ofy r10 = r0.e
            if (r4 == 0) goto L46
            if (r4 == r9) goto L3f
            if (r4 != r8) goto L39
            defpackage.hzg.W(r1)
            gct r1 = (defpackage.gct) r1
            java.lang.Object r1 = r1.b
            goto L6e
        L39:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r7
        L3f:
            wq10 r4 = r2.h
            defpackage.hzg.W(r1)
            r1 = r4
            goto L61
        L46:
            defpackage.hzg.W(r1)
            tfj r1 = r10.a()
            java.lang.String r4 = "First clearing subscription and offer caches"
            defpackage.tfj.i(r1, r6, r4, r7, r5)
            r1 = r19
            r2.h = r1
            r2.k = r9
            wo4 r4 = r0.d
            java.lang.Object r4 = r4.b(r2)
            if (r4 != r3) goto L61
            goto L6d
        L61:
            r2.h = r7
            r2.k = r8
            ba20 r4 = r0.a
            java.io.Serializable r1 = r4.j0(r1, r2)
            if (r1 != r3) goto L6e
        L6d:
            return r3
        L6e:
            java.lang.Throwable r14 = defpackage.gct.b(r1)
            if (r14 != 0) goto L93
            wq10 r1 = (defpackage.wq10) r1
            hm2 r0 = r0.b
            r0.h(r7, r1)
            tfj r0 = r10.a()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "User upgraded to Plus: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            defpackage.tfj.i(r0, r6, r1, r7, r5)
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        L93:
            tfj r11 = r10.a()
            r16 = 0
            r17 = 24
            java.lang.String r12 = "UpdateUserPremiumStatusOnClient"
            java.lang.String r13 = "User upgrade to Plus failed"
            r15 = 0
            defpackage.tfj.k(r11, r12, r13, r14, r15, r16, r17)
            fct r0 = new fct
            r0.<init>(r14)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf10.b(wq10, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        if (r4.j0(r15, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(kotlin.jvm.functions.Function1 r14, defpackage.yk6 r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof defpackage.sf10
            if (r0 == 0) goto L13
            r0 = r15
            sf10 r0 = (defpackage.sf10) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            sf10 r0 = new sf10
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 0
            ba20 r4 = r13.a
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L41
            if (r2 == r6) goto L37
            if (r2 != r5) goto L31
            defpackage.hzg.W(r15)
            gct r15 = (defpackage.gct) r15
            java.lang.Object r13 = r15.b
            goto L65
        L31:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r13)
            return r3
        L37:
            kotlin.jvm.functions.Function1 r14 = r0.h
            defpackage.hzg.W(r15)
            gct r15 = (defpackage.gct) r15
            java.lang.Object r15 = r15.b
            goto L4f
        L41:
            defpackage.hzg.W(r15)
            r0.h = r14
            r0.k = r6
            java.io.Serializable r15 = r4.b0(r0)
            if (r15 != r1) goto L4f
            goto L64
        L4f:
            java.lang.Throwable r9 = defpackage.gct.b(r15)
            if (r9 != 0) goto L68
            wq10 r15 = (defpackage.wq10) r15
            r14.invoke(r15)
            r0.h = r3
            r0.k = r5
            java.io.Serializable r13 = r4.j0(r15, r0)
            if (r13 != r1) goto L65
        L64:
            return r1
        L65:
            ect r13 = defpackage.gct.c
            goto L79
        L68:
            ofy r13 = r13.e
            tfj r6 = r13.a()
            r11 = 0
            r12 = 24
            java.lang.String r7 = "UpdateUserPremiumStatusOnClient"
            java.lang.String r8 = "Premium status update failed"
            r10 = 0
            defpackage.tfj.k(r6, r7, r8, r9, r10, r11, r12)
        L79:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf10.c(kotlin.jvm.functions.Function1, yk6):java.lang.Object");
    }
}
