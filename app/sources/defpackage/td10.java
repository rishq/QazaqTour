package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class td10 extends lwx implements y3e {
    public /* synthetic */ ymq h;
    public /* synthetic */ pd10 i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td10(long j, Continuation continuation) {
        super(3, continuation);
        this.j = j;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        td10 td10Var = new td10(this.j, (Continuation) obj3);
        td10Var.h = (ymq) obj;
        td10Var.i = (pd10) obj2;
        return td10Var.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        if ((r0 instanceof defpackage.vmq) != false) goto L16;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            ymq r0 = r4.h
            pd10 r1 = r4.i
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            defpackage.hzg.W(r5)
            if (r0 == 0) goto L27
            boolean r5 = r0 instanceof defpackage.wmq
            if (r5 == 0) goto L19
            if (r1 == 0) goto L26
            xmq r5 = new xmq
            long r2 = r4.j
            r5.<init>(r1, r2)
            return r5
        L19:
            boolean r4 = r0 instanceof defpackage.xmq
            if (r4 == 0) goto L22
            if (r1 != 0) goto L26
            vmq r4 = defpackage.vmq.a
            return r4
        L22:
            boolean r4 = r0 instanceof defpackage.vmq
            if (r4 == 0) goto L27
        L26:
            return r0
        L27:
            defpackage.k530.a()
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td10.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
