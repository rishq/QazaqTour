package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jrt extends lwx implements Function2 {
    public Object h;
    public byte i;
    public final /* synthetic */ nrt j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jrt(nrt nrtVar, Continuation continuation) {
        super(2, continuation);
        this.j = nrtVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new jrt(this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((jrt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x01d1 A[PHI: r3 r7 r16
  0x01d1: PHI (r3v3 java.lang.Object) = (r3v2 java.lang.Object), (r3v18 java.lang.Object) binds: [B:29:0x01cd, B:11:0x0032] A[DONT_GENERATE, DONT_INLINE]
  0x01d1: PHI (r7v17 java.util.List) = (r7v16 java.util.List), (r7v33 java.util.List) binds: [B:29:0x01cd, B:11:0x0032] A[DONT_GENERATE, DONT_INLINE]
  0x01d1: PHI (r16v3 byte) = (r16v2 byte), (r16v6 byte) binds: [B:29:0x01cd, B:11:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:39:0x0218  */
    /* JADX WARN: Code duplicated, block: B:42:0x021f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0222  */
    /* JADX WARN: Code duplicated, block: B:49:0x0267  */
    /* JADX WARN: Code duplicated, block: B:50:0x0269  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x01dc A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x02df, code lost:
    
        if (r1.D6(r33) == r6) goto L56;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r34) {
        /*
            Method dump skipped, instruction units count: 741
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jrt.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
