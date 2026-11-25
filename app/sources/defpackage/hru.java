package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hru extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public byte i;
    public final /* synthetic */ jru j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hru(jru jruVar, long j, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = jruVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        switch (this.h) {
            case 0:
                return new hru(this.j, this.k, continuation, (byte) 0);
            default:
                return new hru(this.j, this.k, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((hru) create(continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        if (r2.j(r5, r13) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009c, code lost:
    
        if (r14.a(r9, r13) == r0) goto L37;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            byte r0 = r13.h
            r1 = 0
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r3 = 1
            r4 = 2
            jru r5 = r13.j
            switch(r0) {
                case 0: goto L5e;
                default: goto Lc;
            }
        Lc:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r6 = r13.i
            if (r6 == 0) goto L22
            if (r6 == r3) goto L1e
            if (r6 != r4) goto L1a
            defpackage.hzg.W(r14)
            goto L5b
        L1a:
            defpackage.k530.f(r2)
            goto L5d
        L1e:
            defpackage.hzg.W(r14)
            goto L32
        L22:
            defpackage.hzg.W(r14)
            ybp r14 = r5.d
            r13.i = r3
            long r1 = r13.k
            java.lang.Object r14 = r14.d(r1, r13)
            if (r14 != r0) goto L32
            goto L59
        L32:
            e60 r14 = (defpackage.e60) r14
            if (r14 != 0) goto L39
            kotlin.Unit r1 = kotlin.Unit.a
            goto L5d
        L39:
            d00 r1 = r14.a
            ybp r2 = r5.d
            php r5 = new php
            java.lang.String r8 = r1.b
            i9p r14 = r14.b
            ntk r14 = r14.c
            es3 r9 = r14.a()
            int r14 = r1.c
            long r10 = (long) r14
            long r6 = r13.k
            r5.<init>(r6, r8, r9, r10)
            r13.i = r4
            java.lang.Object r13 = r2.j(r5, r13)
            if (r13 != r0) goto L5b
        L59:
            r1 = r0
            goto L5d
        L5b:
            kotlin.Unit r1 = kotlin.Unit.a
        L5d:
            return r1
        L5e:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r6 = r13.i
            long r9 = r13.k
            if (r6 == 0) goto L76
            if (r6 == r3) goto L72
            if (r6 != r4) goto L6e
            defpackage.hzg.W(r14)
            goto La0
        L6e:
            defpackage.k530.f(r2)
            goto La2
        L72:
            defpackage.hzg.W(r14)
            goto L94
        L76:
            defpackage.hzg.W(r14)
            vhi r8 = r5.f
            r13.i = r3
            java.lang.Object r14 = r8.f
            io6 r14 = (defpackage.io6) r14
            a22 r7 = new a22
            r11 = 0
            r12 = 0
            r7.<init>(r8, r9, r11, r12)
            java.lang.Object r14 = defpackage.ln1.K0(r14, r7, r13)
            if (r14 != r0) goto L8f
            goto L91
        L8f:
            kotlin.Unit r14 = kotlin.Unit.a
        L91:
            if (r14 != r0) goto L94
            goto L9e
        L94:
            vhi r14 = r5.f
            r13.i = r4
            java.lang.Object r13 = r14.a(r9, r13)
            if (r13 != r0) goto La0
        L9e:
            r1 = r0
            goto La2
        La0:
            kotlin.Unit r1 = kotlin.Unit.a
        La2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hru.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
