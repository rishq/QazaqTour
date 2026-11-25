package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yfk extends lwx implements Function2 {
    public byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ dm j;
    public final /* synthetic */ zfk k;
    public final /* synthetic */ long l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yfk(dm dmVar, zfk zfkVar, long j, Continuation continuation) {
        super(2, continuation);
        this.j = dmVar;
        this.k = zfkVar;
        this.l = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        yfk yfkVar = new yfk(this.j, this.k, this.l, continuation);
        yfkVar.i = obj;
        return yfkVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((yfk) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0081  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0097, code lost:
    
        if (defpackage.uq50.B(r0, r11.j, r11) == r1) goto L39;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.i
            add r0 = (defpackage.add) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r11.h
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L2a
            if (r2 == r5) goto L24
            if (r2 == r4) goto L1f
            if (r2 != r3) goto L19
            defpackage.hzg.W(r12)
            goto L9a
        L19:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r11)
            return r6
        L1f:
            defpackage.hzg.W(r12)
            goto L8d
        L24:
            defpackage.hzg.W(r12)     // Catch: java.lang.Throwable -> L28
            goto L46
        L28:
            r12 = move-exception
            goto L4b
        L2a:
            defpackage.hzg.W(r12)
            zfk r12 = r11.k
            long r7 = r11.l
            ect r2 = defpackage.gct.c     // Catch: java.lang.Throwable -> L28
            sfk r12 = r12.a     // Catch: java.lang.Throwable -> L28
            vf3 r12 = r12.c0(r7)     // Catch: java.lang.Throwable -> L28
            r11.i = r0     // Catch: java.lang.Throwable -> L28
            r11.h = r5     // Catch: java.lang.Throwable -> L28
            k6l r2 = defpackage.k6l.FIRST     // Catch: java.lang.Throwable -> L28
            java.lang.Object r12 = defpackage.p45.o(r12, r2, r11)     // Catch: java.lang.Throwable -> L28
            if (r12 != r1) goto L46
            goto L99
        L46:
            b40 r12 = (defpackage.b40) r12     // Catch: java.lang.Throwable -> L28
            ect r2 = defpackage.gct.c     // Catch: java.lang.Throwable -> L28
            goto L53
        L4b:
            ect r2 = defpackage.gct.c
            fct r2 = new fct
            r2.<init>(r12)
            r12 = r2
        L53:
            boolean r2 = r12 instanceof defpackage.fct
            if (r2 == 0) goto L59
            r12 = r6
        L59:
            b40 r12 = (defpackage.b40) r12
            if (r12 == 0) goto L81
            long r7 = r12.getRemoteId()
            java.lang.Long r12 = new java.lang.Long
            r12.<init>(r7)
            long r7 = r12.longValue()
            r9 = 0
            int r2 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r2 <= 0) goto L71
            goto L72
        L71:
            r12 = r6
        L72:
            if (r12 == 0) goto L81
            long r7 = r12.longValue()
            long r7 = b40.a.m23constructorimpl(r7)
            b40$a r12 = b40.a.m22boximpl(r7)
            goto L82
        L81:
            r12 = r6
        L82:
            r11.i = r0
            r11.h = r4
            java.lang.Object r12 = r0.emit(r12, r11)
            if (r12 != r1) goto L8d
            goto L99
        L8d:
            r11.i = r6
            r11.h = r3
            dm r12 = r11.j
            java.lang.Object r11 = defpackage.uq50.B(r0, r12, r11)
            if (r11 != r1) goto L9a
        L99:
            return r1
        L9a:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yfk.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
