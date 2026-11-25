package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vbe extends act implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vbe(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                vbe vbeVar = new vbe((uhl) obj2, continuation, (byte) 0);
                vbeVar.j = obj;
                return vbeVar;
            default:
                vbe vbeVar2 = new vbe((Function0) obj2, continuation, (byte) 1);
                vbeVar2.j = obj;
                return vbeVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        swx swxVar = (swx) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((vbe) create(swxVar, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002d -> B:14:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:4:0x000b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            byte r0 = r7.h
            java.lang.Object r1 = r7.k
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r3 = 1
            r4 = 0
            switch(r0) {
                case 0: goto L38;
                default: goto Lb;
            }
        Lb:
            java.lang.Object r0 = r7.j
            swx r0 = (defpackage.swx) r0
            vo6 r5 = defpackage.vo6.COROUTINE_SUSPENDED
            boolean r6 = r7.i
            if (r6 == 0) goto L1f
            if (r6 != r3) goto L1b
            defpackage.hzg.W(r8)
            goto L31
        L1b:
            defpackage.k530.f(r2)
            goto L30
        L1f:
            defpackage.hzg.W(r8)
        L22:
            nsq r8 = defpackage.nsq.Initial
            r7.j = r0
            r7.i = r3
            r2 = 0
            java.lang.Object r8 = defpackage.sdy.a(r0, r2, r8, r7)
            if (r8 != r5) goto L31
            r4 = r5
        L30:
            return r4
        L31:
            r8 = r1
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            r8.invoke()
            goto L22
        L38:
            java.lang.Object r0 = r7.j
            swx r0 = (defpackage.swx) r0
            vo6 r5 = defpackage.vo6.COROUTINE_SUSPENDED
            boolean r6 = r7.i
            if (r6 == 0) goto L4c
            if (r6 != r3) goto L48
            defpackage.hzg.W(r8)
            goto L5c
        L48:
            defpackage.k530.f(r2)
            goto L65
        L4c:
            defpackage.hzg.W(r8)
            r7.j = r4
            r7.i = r3
            r8 = 2
            java.lang.Object r7 = defpackage.sdy.b(r0, r7, r8)
            if (r7 != r5) goto L5c
            r4 = r5
            goto L65
        L5c:
            uhl r1 = (defpackage.uhl) r1
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            r1.setValue(r7)
            kotlin.Unit r4 = kotlin.Unit.a
        L65:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vbe.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
