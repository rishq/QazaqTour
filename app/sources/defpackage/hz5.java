package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hz5 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public final /* synthetic */ nz5 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hz5(nz5 nz5Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = nz5Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        nz5 nz5Var = this.j;
        switch (b) {
            case 0:
                return new hz5(nz5Var, continuation, (byte) 0);
            default:
                return new hz5(nz5Var, continuation, (byte) 1);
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
        return ((hz5) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
    
        if (r7 == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b8, code lost:
    
        if (r8.emit(r5, r7) == r0) goto L49;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            byte r0 = r7.h
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r2 = 1
            r3 = 2
            nz5 r4 = r7.j
            r5 = 0
            switch(r0) {
                case 0: goto L6a;
                default: goto Lc;
            }
        Lc:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r6 = r7.i
            if (r6 == 0) goto L22
            if (r6 == r2) goto L1e
            if (r6 != r3) goto L1a
            defpackage.hzg.W(r8)
            goto L67
        L1a:
            defpackage.k530.f(r1)
            goto L69
        L1e:
            defpackage.hzg.W(r8)
            goto L34
        L22:
            defpackage.hzg.W(r8)
            x66 r8 = r4.q
            r7.i = r2
            hgc r8 = r8.a
            ggc r1 = defpackage.ggc.GarminOauth2
            java.lang.Object r8 = r8.b(r1, r7)
            if (r8 != r0) goto L34
            goto L65
        L34:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L48
            yde r7 = r4.r
            bz5 r8 = new bz5
            r0 = 0
            r8.<init>(r4, r0)
            r7.b(r8)
            goto L67
        L48:
            r7.i = r3
            zt9 r8 = r4.d
            r0 r1 = new r0
            r2 = 26
            r1.<init>(r4, r2)
            in3 r2 = new in3
            r3 = 18
            r2.<init>(r4, r3)
            java.lang.Object r7 = r8.G(r7, r2, r1)
            if (r7 != r0) goto L61
            goto L63
        L61:
            kotlin.Unit r7 = kotlin.Unit.a
        L63:
            if (r7 != r0) goto L67
        L65:
            r5 = r0
            goto L69
        L67:
            kotlin.Unit r5 = kotlin.Unit.a
        L69:
            return r5
        L6a:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r6 = r7.i
            if (r6 == 0) goto L80
            if (r6 == r2) goto L7c
            if (r6 != r3) goto L78
            defpackage.hzg.W(r8)
            goto Lbc
        L78:
            defpackage.k530.f(r1)
            goto Lbe
        L7c:
            defpackage.hzg.W(r8)
            goto L90
        L80:
            defpackage.hzg.W(r8)
            qlf r8 = r4.o
            r7.i = r2
            java.util.Set r1 = defpackage.qlf.d
            java.lang.Enum r8 = r8.d(r1, r7)
            if (r8 != r0) goto L90
            goto Lba
        L90:
            mlf r8 = (defpackage.mlf) r8
            int[] r1 = defpackage.gz5.a
            int r8 = r8.ordinal()
            r8 = r1[r8]
            if (r8 == r2) goto Lac
            if (r8 == r3) goto La9
            r1 = 3
            if (r8 == r1) goto La9
            r1 = 4
            if (r8 != r1) goto La5
            goto Lae
        La5:
            defpackage.k530.a()
            goto Lbe
        La9:
            uy5 r5 = defpackage.uy5.a
            goto Lae
        Lac:
            wy5 r5 = defpackage.wy5.a
        Lae:
            if (r5 == 0) goto Lbc
            m4w r8 = r4.v
            r7.i = r3
            java.lang.Object r7 = r8.emit(r5, r7)
            if (r7 != r0) goto Lbc
        Lba:
            r5 = r0
            goto Lbe
        Lbc:
            kotlin.Unit r5 = kotlin.Unit.a
        Lbe:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
