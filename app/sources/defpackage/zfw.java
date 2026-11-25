package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zfw extends lwx implements Function2 {
    public byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ j3h j;
    public final /* synthetic */ byte k;
    public final /* synthetic */ Function1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public zfw(j3h j3hVar, int i, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.j = j3hVar;
        this.k = i;
        this.l = function1;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        zfw zfwVar = new zfw(this.j, this.k, this.l, continuation);
        zfwVar.i = obj;
        return zfwVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((zfw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
    
        if (r9 == r1) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [xfw] */
    /* JADX WARN: Type inference failed for: r2v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v1, types: [m7h] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v7, types: [m7h] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, yk6, zfw] */
    /* JADX WARN: Type inference failed for: r9v1, types: [yk6, zfw] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            j3h r0 = r9.j
            java.lang.Object r0 = r0.c
            xfw r0 = (defpackage.xfw) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r9.h
            r3 = 0
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L3f
            if (r2 == r7) goto L37
            if (r2 == r6) goto L2d
            if (r2 == r5) goto L28
            if (r2 == r4) goto L1f
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r3
        L1f:
            java.lang.Object r9 = r9.i
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            defpackage.hzg.W(r10)
            goto L90
        L28:
            defpackage.hzg.W(r10)
            goto L91
        L2d:
            java.lang.Object r2 = r9.i
            m7h r2 = (defpackage.m7h) r2
            defpackage.hzg.W(r10)     // Catch: java.lang.Throwable -> L35
            goto L79
        L35:
            r10 = move-exception
            goto L84
        L37:
            java.lang.Object r2 = r9.i
            m7h r2 = (defpackage.m7h) r2
            defpackage.hzg.W(r10)
            goto L64
        L3f:
            defpackage.hzg.W(r10)
            java.lang.Object r10 = r9.i
            to6 r10 = (defpackage.to6) r10
            kotlin.coroutines.CoroutineContext r10 = r10.getCoroutineContext()
            hct r2 = defpackage.hct.j
            kotlin.coroutines.CoroutineContext$Element r10 = r10.get(r2)
            if (r10 == 0) goto L94
            m7h r10 = (defpackage.m7h) r10
            r9.i = r10
            r9.h = r7
            byte r2 = r9.k
            java.lang.Object r2 = r0.b(r2, r10, r9)
            if (r2 != r1) goto L61
            goto L8e
        L61:
            r8 = r2
            r2 = r10
            r10 = r8
        L64:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L91
            kotlin.jvm.functions.Function1 r10 = r9.l     // Catch: java.lang.Throwable -> L35
            r9.i = r2     // Catch: java.lang.Throwable -> L35
            r9.h = r6     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r10.invoke(r9)     // Catch: java.lang.Throwable -> L35
            if (r10 != r1) goto L79
            goto L8e
        L79:
            r9.i = r3
            r9.h = r5
            java.lang.Object r9 = r0.a(r2, r9)
            if (r9 != r1) goto L91
            goto L8e
        L84:
            r9.i = r10
            r9.h = r4
            java.lang.Object r9 = r0.a(r2, r9)
            if (r9 != r1) goto L8f
        L8e:
            return r1
        L8f:
            r9 = r10
        L90:
            throw r9
        L91:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        L94:
            java.lang.String r9 = "Internal error. coroutineScope should've created a job."
            defpackage.k530.f(r9)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zfw.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
