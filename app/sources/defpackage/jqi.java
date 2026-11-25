package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jqi extends lwx implements Function2 {
    public ov9 h;
    public byte i;
    public /* synthetic */ Object j;
    public final /* synthetic */ ov9 k;
    public final /* synthetic */ long l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ mb20 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jqi(ov9 ov9Var, long j, boolean z, mb20 mb20Var, Continuation continuation) {
        super(2, continuation);
        this.k = ov9Var;
        this.l = j;
        this.m = z;
        this.n = mb20Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        jqi jqiVar = new jqi(this.k, this.l, this.m, this.n, continuation);
        jqiVar.j = obj;
        return jqiVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((jqi) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
    
        if (r11 == r0) goto L29;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.Object r0 = r10.j
            to6 r0 = (defpackage.to6) r0
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r10.i
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L33
            if (r1 == r4) goto L2f
            if (r1 == r3) goto L25
            if (r1 != r2) goto L1f
            ov9 r10 = r10.h
            to6 r10 = (defpackage.to6) r10
            defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L1c
            goto L73
        L1c:
            r0 = move-exception
            r10 = r0
            goto L7c
        L1f:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r5
        L25:
            ov9 r10 = r10.h
            to6 r10 = (defpackage.to6) r10
            defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L1c
            ycd r11 = (defpackage.ycd) r11     // Catch: java.lang.Throwable -> L1c
            goto L79
        L2f:
            defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L1c
            goto L5c
        L33:
            defpackage.hzg.W(r11)
            r11 = r4
            ov9 r4 = r10.k
            r1 = r5
            long r5 = r10.l
            mb20 r7 = r10.n
            ect r8 = defpackage.gct.c     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r8 = r4.c     // Catch: java.lang.Throwable -> L1c
            hm2 r8 = (defpackage.hm2) r8     // Catch: java.lang.Throwable -> L1c
            ws10 r8 = r8.k     // Catch: java.lang.Throwable -> L1c
            boolean r8 = r8.r(r5)     // Catch: java.lang.Throwable -> L1c
            r9 = r8
            boolean r8 = r10.m
            if (r9 == 0) goto L65
            r10.j = r1     // Catch: java.lang.Throwable -> L1c
            r10.h = r4     // Catch: java.lang.Throwable -> L1c
            r10.i = r11     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r11 = r4.p0(r5, r8, r10)     // Catch: java.lang.Throwable -> L1c
            if (r11 != r0) goto L5c
            goto L72
        L5c:
            java.util.List r11 = (java.util.List) r11     // Catch: java.lang.Throwable -> L1c
            gv6 r10 = new gv6     // Catch: java.lang.Throwable -> L1c
            r10.<init>(r11, r3)     // Catch: java.lang.Throwable -> L1c
        L63:
            r11 = r10
            goto L79
        L65:
            r10.j = r1     // Catch: java.lang.Throwable -> L1c
            r10.h = r1     // Catch: java.lang.Throwable -> L1c
            r10.i = r2     // Catch: java.lang.Throwable -> L1c
            r9 = r10
            java.lang.Object r11 = r4.q0(r5, r7, r8, r9)     // Catch: java.lang.Throwable -> L1c
            if (r11 != r0) goto L73
        L72:
            return r0
        L73:
            gv6 r10 = new gv6     // Catch: java.lang.Throwable -> L1c
            r10.<init>(r11, r3)     // Catch: java.lang.Throwable -> L1c
            goto L63
        L79:
            ect r10 = defpackage.gct.c     // Catch: java.lang.Throwable -> L1c
            goto L83
        L7c:
            ect r11 = defpackage.gct.c
            fct r11 = new fct
            r11.<init>(r10)
        L83:
            java.lang.Throwable r10 = defpackage.gct.b(r11)
            if (r10 == 0) goto L8f
            boolean r0 = r10 instanceof java.util.concurrent.CancellationException
            if (r0 != 0) goto L8e
            goto L8f
        L8e:
            throw r10
        L8f:
            java.lang.Throwable r10 = defpackage.gct.b(r11)
            if (r10 != 0) goto L98
            ycd r11 = (defpackage.ycd) r11
            goto La6
        L98:
            java.lang.String r11 = "ListsProvider"
            java.lang.String r0 = "Problem retrieving user lists"
            defpackage.y.i(r11, r0, r10)
            y9a r10 = defpackage.y9a.b
            gv6 r11 = new gv6
            r11.<init>(r10, r3)
        La6:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jqi.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
