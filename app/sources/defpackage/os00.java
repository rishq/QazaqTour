package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class os00 extends lwx implements Function2 {
    public jzn[] h;
    public ps00 i;
    public un00 j;
    public int k;
    public int l;
    public int m;
    public byte n;
    public final /* synthetic */ jzn[] o;
    public final /* synthetic */ ps00 p;
    public final /* synthetic */ un00 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os00(jzn[] jznVarArr, ps00 ps00Var, un00 un00Var, Continuation continuation) {
        super(2, continuation);
        this.o = jznVarArr;
        this.p = ps00Var;
        this.q = un00Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new os00(this.o, this.p, this.q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((os00) create((cqp) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0077 -> B:27:0x0078). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r12.n
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L23
            if (r1 == r4) goto Ld
            if (r1 != r3) goto L1d
        Ld:
            int r1 = r12.m
            int r5 = r12.l
            int r6 = r12.k
            un00 r7 = r12.j
            ps00 r8 = r12.i
            jzn[] r9 = r12.h
            defpackage.hzg.W(r13)
            goto L5c
        L1d:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r12)
            return r2
        L23:
            defpackage.hzg.W(r13)
            jzn[] r13 = r12.o
            int r1 = r13.length
            r5 = 0
            ps00 r6 = r12.p
            un00 r7 = r12.q
            r9 = r13
            r13 = r5
            r8 = r6
        L31:
            if (r5 >= r1) goto L7a
            r6 = r9[r5]
            int r10 = r13 + 1
            int[] r11 = defpackage.ns00.a
            int r6 = r6.ordinal()
            r6 = r11[r6]
            if (r6 == r4) goto L77
            if (r6 == r3) goto L62
            r11 = 3
            if (r6 != r11) goto L5e
            r12.h = r9
            r12.i = r8
            r12.j = r7
            r12.k = r10
            r12.l = r5
            r12.m = r1
            r12.n = r3
            java.lang.Object r13 = r8.w(r7, r13, r12)
            if (r13 != r0) goto L5b
            goto L76
        L5b:
            r6 = r10
        L5c:
            r13 = r6
            goto L78
        L5e:
            defpackage.k530.a()
            return r2
        L62:
            r12.h = r9
            r12.i = r8
            r12.j = r7
            r12.k = r10
            r12.l = r5
            r12.m = r1
            r12.n = r4
            java.lang.Object r13 = r8.v(r7, r13, r12)
            if (r13 != r0) goto L5b
        L76:
            return r0
        L77:
            r13 = r10
        L78:
            int r5 = r5 + r4
            goto L31
        L7a:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.os00.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
