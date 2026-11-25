package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f2q extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ g2q i;
    public final /* synthetic */ long j;
    public final /* synthetic */ int k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2q(g2q g2qVar, long j, int i, String str, Continuation continuation) {
        super(2, continuation);
        this.i = g2qVar;
        this.j = j;
        this.k = i;
        this.l = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new f2q(this.i, this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((f2q) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
    
        if (r9 == r1) goto L17;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            g2q r0 = r8.i
            zfk r0 = r0.a
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r8.h
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L1f
            if (r2 == r4) goto L1b
            if (r2 != r3) goto L15
            defpackage.hzg.W(r9)
            goto L51
        L15:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r5
        L1b:
            defpackage.hzg.W(r9)
            goto L2d
        L1f:
            defpackage.hzg.W(r9)
            r8.h = r4
            long r6 = r8.j
            java.lang.Object r9 = r0.c(r6, r8)
            if (r9 != r1) goto L2d
            goto L50
        L2d:
            akk r9 = (defpackage.akk) r9
            boolean r2 = r9 instanceof defpackage.zjk
            if (r2 == 0) goto L54
            zjk r9 = (defpackage.zjk) r9
            b40 r9 = r9.a
            int r2 = r8.k
            java.lang.String r4 = r8.l
            b40 r9 = defpackage.szj.applyMapReview(r9, r2, r4)
            r8.h = r3
            io6 r2 = r0.b
            snc r3 = new snc
            r4 = 26
            r3.<init>(r0, r9, r5, r4)
            java.lang.Object r9 = defpackage.ln1.K0(r2, r3, r8)
            if (r9 != r1) goto L51
        L50:
            return r1
        L51:
            xjk r9 = (defpackage.xjk) r9
            return r9
        L54:
            vjk r8 = defpackage.vjk.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
