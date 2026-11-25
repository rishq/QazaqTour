package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oyx extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public final /* synthetic */ pyx j;
    public final /* synthetic */ p2y k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oyx(pyx pyxVar, p2y p2yVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = pyxVar;
        this.k = p2yVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        p2y p2yVar = this.k;
        pyx pyxVar = this.j;
        switch (b) {
            case 0:
                return new oyx(pyxVar, p2yVar, continuation, (byte) 0);
            default:
                return new oyx(pyxVar, p2yVar, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((oyx) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (defpackage.ta20.x(r10, r9) == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a5, code lost:
    
        if (defpackage.ta20.x(r10, r9) == r7) goto L31;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            byte r0 = r9.h
            p2y r1 = r9.k
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            pyx r4 = r9.j
            r5 = 1
            r6 = 2
            switch(r0) {
                case 0: goto L5e;
                default: goto Le;
            }
        Le:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r7 = r9.i
            if (r7 == 0) goto L24
            if (r7 == r5) goto L20
            if (r7 != r6) goto L1c
            defpackage.hzg.W(r10)
            goto L5b
        L1c:
            defpackage.k530.f(r3)
            goto L5d
        L20:
            defpackage.hzg.W(r10)
            goto L4d
        L24:
            defpackage.hzg.W(r10)
            vyx r10 = r4.a
            j8k r2 = r4.b
            r10.getClass()
            r2.getClass()
            r1.getClass()
            f8k r3 = new f8k
            r3.<init>(r10, r1, r2, r6)
            de5 r10 = new de5
            r10.<init>(r3, r6)
            q0b r1 = r4.e
            ne5 r10 = r10.k(r1)
            r9.i = r5
            java.lang.Object r10 = defpackage.p45.m(r10, r9)
            if (r10 != r0) goto L4d
            goto L59
        L4d:
            vyx r10 = r4.a
            v93 r10 = r10.z
            r9.i = r6
            java.lang.Object r9 = defpackage.ta20.x(r10, r9)
            if (r9 != r0) goto L5b
        L59:
            r2 = r0
            goto L5d
        L5b:
            kotlin.Unit r2 = kotlin.Unit.a
        L5d:
            return r2
        L5e:
            vyx r0 = r4.a
            vo6 r7 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r8 = r9.i
            if (r8 == 0) goto L76
            if (r8 == r5) goto L72
            if (r8 != r6) goto L6e
            defpackage.hzg.W(r10)
            goto La9
        L6e:
            defpackage.k530.f(r3)
            goto Lab
        L72:
            defpackage.hzg.W(r10)
            goto L9d
        L76:
            defpackage.hzg.W(r10)
            wni r10 = r4.c
            r0.getClass()
            r10.getClass()
            r1.getClass()
            f8k r2 = new f8k
            r2.<init>(r0, r1, r10, r6)
            de5 r10 = new de5
            r10.<init>(r2, r6)
            q0b r1 = r4.e
            ne5 r10 = r10.k(r1)
            r9.i = r5
            java.lang.Object r10 = defpackage.p45.m(r10, r9)
            if (r10 != r7) goto L9d
            goto La7
        L9d:
            v93 r10 = r0.z
            r9.i = r6
            java.lang.Object r9 = defpackage.ta20.x(r10, r9)
            if (r9 != r7) goto La9
        La7:
            r2 = r7
            goto Lab
        La9:
            kotlin.Unit r2 = kotlin.Unit.a
        Lab:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oyx.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
