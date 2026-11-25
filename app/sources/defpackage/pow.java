package defpackage;

import androidx.compose.runtime.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pow {
    public final oil a = uq50.f();
    public final uhl b = b.d(null, vlf.t);

    public static /* synthetic */ Object b(pow powVar, String str, iow iowVar, lwx lwxVar, int i) {
        if ((i & 4) != 0) {
            iowVar = iow.Short;
        }
        return powVar.a(str, iowVar, lwxVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0083, code lost:
    
        if (r10 == r1) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [pow] */
    /* JADX WARN: Type inference failed for: r7v1, types: [mil] */
    /* JADX WARN: Type inference failed for: r7v4, types: [mil] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r8, defpackage.iow r9, defpackage.yk6 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.oow
            if (r0 == 0) goto L13
            r0 = r10
            oow r0 = (defpackage.oow) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            oow r0 = new oow
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.l
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.n
            uhl r3 = r7.b
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L46
            if (r2 == r6) goto L37
            if (r2 != r5) goto L31
            mil r7 = r0.k
            defpackage.hzg.W(r10)     // Catch: java.lang.Throwable -> L2f
            goto L86
        L2f:
            r8 = move-exception
            goto L8f
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r4
        L37:
            mil r7 = r0.k
            iow r9 = r0.j
            java.lang.String r8 = r0.i
            java.lang.String r2 = r0.h
            defpackage.hzg.W(r10)
            r10 = r9
            r9 = r8
            r8 = r2
            goto L5e
        L46:
            defpackage.hzg.W(r10)
            r0.h = r8
            r0.i = r4
            r0.j = r9
            oil r7 = r7.a
            r0.k = r7
            r0.n = r6
            java.lang.Object r10 = r7.a(r0)
            if (r10 != r1) goto L5c
            goto L85
        L5c:
            r10 = r9
            r9 = r4
        L5e:
            r0.h = r8     // Catch: java.lang.Throwable -> L2f
            r0.i = r9     // Catch: java.lang.Throwable -> L2f
            r0.j = r10     // Catch: java.lang.Throwable -> L2f
            r0.k = r7     // Catch: java.lang.Throwable -> L2f
            r0.n = r5     // Catch: java.lang.Throwable -> L2f
            d74 r2 = new d74     // Catch: java.lang.Throwable -> L2f
            kotlin.coroutines.Continuation r0 = defpackage.ozg.b(r0)     // Catch: java.lang.Throwable -> L2f
            r2.<init>(r6, r0)     // Catch: java.lang.Throwable -> L2f
            r2.q()     // Catch: java.lang.Throwable -> L2f
            now r0 = new now     // Catch: java.lang.Throwable -> L2f
            r0.<init>(r8, r9, r10, r2)     // Catch: java.lang.Throwable -> L2f
            r8 = r3
            nqw r8 = (defpackage.nqw) r8     // Catch: java.lang.Throwable -> L2f
            r8.setValue(r0)     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r10 = r2.o()     // Catch: java.lang.Throwable -> L2f
            if (r10 != r1) goto L86
        L85:
            return r1
        L86:
            nqw r3 = (defpackage.nqw) r3     // Catch: java.lang.Throwable -> L95
            r3.setValue(r4)     // Catch: java.lang.Throwable -> L95
            r7.c(r4)
            return r10
        L8f:
            nqw r3 = (defpackage.nqw) r3     // Catch: java.lang.Throwable -> L95
            r3.setValue(r4)     // Catch: java.lang.Throwable -> L95
            throw r8     // Catch: java.lang.Throwable -> L95
        L95:
            r8 = move-exception
            r7.c(r4)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pow.a(java.lang.String, iow, yk6):java.lang.Object");
    }
}
