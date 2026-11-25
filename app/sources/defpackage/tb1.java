package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tb1 extends lwx implements Function2 {
    public lm3 h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ ch4 k;
    public final /* synthetic */ hb1 l;
    public final /* synthetic */ uhl m;
    public final /* synthetic */ uhl n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb1(ch4 ch4Var, hb1 hb1Var, uhl uhlVar, uhl uhlVar2, Continuation continuation) {
        super(2, continuation);
        this.k = ch4Var;
        this.l = hb1Var;
        this.m = uhlVar;
        this.n = uhlVar2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        tb1 tb1Var = new tb1(this.k, this.l, this.m, this.n, continuation);
        tb1Var.j = obj;
        return tb1Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((tb1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0034 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0032 -> B:12:0x0035). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0034
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            boolean r1 = r14.i
            r2 = 0
            ch4 r3 = r14.k
            r4 = 1
            if (r1 == 0) goto L1c
            if (r1 != r4) goto L16
            lm3 r1 = r14.h
            java.lang.Object r5 = r14.j
            to6 r5 = (defpackage.to6) r5
            defpackage.hzg.W(r15)
            goto L35
        L16:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r14)
            return r2
        L1c:
            defpackage.hzg.W(r15)
            java.lang.Object r15 = r14.j
            to6 r15 = (defpackage.to6) r15
            lm3 r1 = r3.iterator()
            r5 = r15
        L28:
            r14.j = r5
            r14.h = r1
            r14.i = r4
            java.lang.Object r15 = r1.a(r14)
            if (r15 != r0) goto L35
            return r0
        L35:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L60
            java.lang.Object r15 = r1.c()
            java.lang.Object r6 = r3.n()
            java.lang.Object r6 = defpackage.sh4.b(r6)
            if (r6 != 0) goto L4d
            r8 = r15
            goto L4e
        L4d:
            r8 = r6
        L4e:
            gl r7 = new gl
            r12 = 0
            r13 = 4
            hb1 r9 = r14.l
            uhl r10 = r14.m
            uhl r11 = r14.n
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r15 = 3
            defpackage.ln1.f0(r5, r2, r2, r7, r15)
            goto L28
        L60:
            kotlin.Unit r14 = kotlin.Unit.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tb1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
