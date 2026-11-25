package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class agv extends act implements Function2 {
    public boolean h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Function1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public agv(Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.j = function1;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        agv agvVar = new agv(this.j, continuation);
        agvVar.i = obj;
        return agvVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((agv) create((swx) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:12:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x002c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            boolean r1 = r4.h
            r2 = 1
            if (r1 == 0) goto L18
            if (r1 != r2) goto L11
            java.lang.Object r1 = r4.i
            swx r1 = (defpackage.swx) r1
            defpackage.hzg.W(r5)
            goto L2d
        L11:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r4)
            r4 = 0
            return r4
        L18:
            defpackage.hzg.W(r5)
            java.lang.Object r5 = r4.i
            swx r5 = (defpackage.swx) r5
            r1 = r5
        L20:
            nsq r5 = defpackage.nsq.Initial
            r4.i = r1
            r4.h = r2
            java.lang.Object r5 = r1.a(r5, r4)
            if (r5 != r0) goto L2d
            return r0
        L2d:
            msq r5 = (defpackage.msq) r5
            boolean r5 = defpackage.bgv.b(r5)
            r5 = r5 ^ r2
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            kotlin.jvm.functions.Function1 r3 = r4.j
            r3.invoke(r5)
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.agv.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
