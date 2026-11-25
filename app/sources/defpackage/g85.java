package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g85 extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ l85 i;
    public final /* synthetic */ long j;
    public final /* synthetic */ int k;
    public final /* synthetic */ String l;
    public final /* synthetic */ String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g85(l85 l85Var, long j, int i, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.i = l85Var;
        this.j = j;
        this.k = i;
        this.l = str;
        this.m = str2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new g85(this.i, this.j, this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((g85) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0088  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
    
        if (r15 == r0) goto L17;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r14.h
            java.lang.String r2 = r14.m
            r3 = 2
            l85 r4 = r14.i
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L1f
            if (r1 == r5) goto L1b
            if (r1 != r3) goto L15
            defpackage.hzg.W(r15)
            goto L56
        L15:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r14)
            return r6
        L1b:
            defpackage.hzg.W(r15)
            goto L45
        L1f:
            defpackage.hzg.W(r15)
            xvh r15 = r4.o
            java.lang.Object r15 = r15.getValue()
            r15.getClass()
            r8 = r15
            g2q r8 = (defpackage.g2q) r8
            r14.h = r5
            io6 r15 = r8.b
            f2q r7 = new f2q
            r13 = 0
            long r9 = r14.j
            int r11 = r14.k
            java.lang.String r12 = r14.l
            r7.<init>(r8, r9, r11, r12, r13)
            java.lang.Object r15 = defpackage.ln1.K0(r15, r7, r14)
            if (r15 != r0) goto L45
            goto L55
        L45:
            xjk r15 = (defpackage.xjk) r15
            boolean r15 = r15 instanceof defpackage.wjk
            if (r15 == 0) goto L93
            tnt r15 = r4.i
            r14.h = r3
            java.lang.Object r15 = r15.p(r2, r6, r14)
            if (r15 != r0) goto L56
        L55:
            return r0
        L56:
            yew r15 = (defpackage.yew) r15
            boolean r14 = r15 instanceof defpackage.xew
            if (r14 == 0) goto L88
            xew r15 = (defpackage.xew) r15
            com.alltrails.invalid.localmunity.service.feed.models.a r14 = r15.a
            boolean r15 = r14 instanceof com.alltrails.invalid.localmunity.service.feed.models.a.b
            if (r15 == 0) goto L88
            com.alltrails.invalid.localmunity.service.feed.models.a$b r14 = (com.alltrails.invalid.localmunity.service.feed.models.a.b) r14
            ymg r15 = r4.q
            t9k r0 = new t9k
            r0.<init>(r14)
            r15.getClass()
            java.lang.Object r14 = r15.c
            e6x r14 = (defpackage.e6x) r14
            java.util.List r15 = kotlin.collections.a.c(r0)
            java.util.Collection r15 = (java.util.Collection) r15
            java.lang.Object r0 = r14.getValue()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r15 = kotlin.collections.CollectionsKt.s0(r15, r0)
            r14.m(r6, r15)
            goto L93
        L88:
            java.lang.String r14 = "Unexpected result for review update load for "
            java.lang.String r14 = r14.concat(r2)
            java.lang.String r15 = "CommunityFeedViewModel"
            defpackage.y.c(r15, r14, r5)
        L93:
            kotlin.Unit r14 = kotlin.Unit.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g85.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
