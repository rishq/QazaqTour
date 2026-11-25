package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uhx implements add {
    public final add b;
    public final Function2 c;

    public uhx(add addVar, Function2 function2) {
        this.b = addVar;
        this.c = function2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        if (((defpackage.uhx) r4).b(r0) == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.yk6 r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.thx
            if (r0 == 0) goto L13
            r0 = r9
            thx r0 = (defpackage.thx) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            thx r0 = new thx
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 0
            add r4 = r8.b
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L3b
            if (r2 == r6) goto L33
            if (r2 != r5) goto L2d
            defpackage.hzg.W(r9)
            goto L69
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r3
        L33:
            xfu r8 = r0.h
            defpackage.hzg.W(r9)     // Catch: java.lang.Throwable -> L39
            goto L55
        L39:
            r9 = move-exception
            goto L73
        L3b:
            defpackage.hzg.W(r9)
            xfu r9 = new xfu
            kotlin.coroutines.CoroutineContext r2 = r0.getContext()
            r9.<init>(r4, r2)
            kotlin.jvm.functions.Function2 r8 = r8.c     // Catch: java.lang.Throwable -> L6f
            r0.h = r9     // Catch: java.lang.Throwable -> L6f
            r0.k = r6     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r8 = r8.invoke(r9, r0)     // Catch: java.lang.Throwable -> L6f
            if (r8 != r1) goto L54
            goto L68
        L54:
            r8 = r9
        L55:
            r8.releaseIntercepted()
            boolean r8 = r4 instanceof defpackage.uhx
            if (r8 == 0) goto L6c
            uhx r4 = (defpackage.uhx) r4
            r0.h = r3
            r0.k = r5
            java.lang.Object r8 = r4.b(r0)
            if (r8 != r1) goto L69
        L68:
            return r1
        L69:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L6c:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L6f:
            r8 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
        L73:
            r8.releaseIntercepted()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uhx.b(yk6):java.lang.Object");
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        return this.b.emit(obj, continuation);
    }
}
