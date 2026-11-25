package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q0j extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public add i;
    public byte j;
    public /* synthetic */ Object k;
    public final /* synthetic */ m45 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q0j(m45 m45Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = m45Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        m45 m45Var = this.l;
        switch (b) {
            case 0:
                q0j q0jVar = new q0j(m45Var, continuation, (byte) 0);
                q0jVar.k = obj;
                return q0jVar;
            default:
                q0j q0jVar2 = new q0j(m45Var, continuation, (byte) 1);
                q0jVar2.k = obj;
                return q0jVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((q0j) create(addVar, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
    
        if (r0.emit(r9, r8) == r6) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b1, code lost:
    
        if (r0.emit(r1, r8) == r6) goto L34;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            byte r0 = r8.h
            m45 r1 = r8.l
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r3 = 1
            r4 = 2
            r5 = 0
            switch(r0) {
                case 0: goto L5a;
                default: goto Lc;
            }
        Lc:
            java.lang.Object r0 = r8.k
            add r0 = (defpackage.add) r0
            vo6 r6 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r7 = r8.j
            if (r7 == 0) goto L2c
            if (r7 == r3) goto L22
            if (r7 != r4) goto L1e
            defpackage.hzg.W(r9)
            goto L57
        L1e:
            defpackage.k530.f(r2)
            goto L59
        L22:
            add r0 = r8.i
            defpackage.hzg.W(r9)
            gct r9 = (defpackage.gct) r9
            java.lang.Object r9 = r9.b
            goto L46
        L2c:
            defpackage.hzg.W(r9)
            java.lang.Object r9 = r1.e
            o0j r9 = (defpackage.o0j) r9
            java.lang.Object r1 = r1.b
            kzi r1 = (defpackage.kzi) r1
            java.lang.String r1 = r1.i
            r8.k = r5
            r8.i = r0
            r8.j = r3
            java.lang.Object r9 = r9.c(r1, r8)
            if (r9 != r6) goto L46
            goto L55
        L46:
            defpackage.hzg.W(r9)
            r8.k = r5
            r8.i = r5
            r8.j = r4
            java.lang.Object r8 = r0.emit(r9, r8)
            if (r8 != r6) goto L57
        L55:
            r5 = r6
            goto L59
        L57:
            kotlin.Unit r5 = kotlin.Unit.a
        L59:
            return r5
        L5a:
            java.lang.Object r0 = r8.k
            add r0 = (defpackage.add) r0
            vo6 r6 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r7 = r8.j
            if (r7 == 0) goto L7a
            if (r7 == r3) goto L70
            if (r7 != r4) goto L6c
            defpackage.hzg.W(r9)
            goto Lb5
        L6c:
            defpackage.k530.f(r2)
            goto Lb7
        L70:
            add r0 = r8.i
            defpackage.hzg.W(r9)
            gct r9 = (defpackage.gct) r9
            java.lang.Object r9 = r9.b
            goto L94
        L7a:
            defpackage.hzg.W(r9)
            java.lang.Object r9 = r1.e
            o0j r9 = (defpackage.o0j) r9
            java.lang.Object r1 = r1.b
            kzi r1 = (defpackage.kzi) r1
            java.lang.String r1 = r1.i
            r8.k = r5
            r8.i = r0
            r8.j = r3
            java.lang.Object r9 = r9.c(r1, r8)
            if (r9 != r6) goto L94
            goto Lb3
        L94:
            ect r1 = defpackage.gct.c
            boolean r1 = r9 instanceof defpackage.fct
            if (r1 != 0) goto La2
            h220 r9 = (defpackage.h220) r9
            fy10 r9 = r9.a
            g020 r9 = defpackage.i220.c(r9)
        La2:
            gct r1 = new gct
            r1.<init>(r9)
            r8.k = r5
            r8.i = r5
            r8.j = r4
            java.lang.Object r8 = r0.emit(r1, r8)
            if (r8 != r6) goto Lb5
        Lb3:
            r5 = r6
            goto Lb7
        Lb5:
            kotlin.Unit r5 = kotlin.Unit.a
        Lb7:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q0j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
