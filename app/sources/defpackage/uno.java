package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uno extends lwx implements Function2 {
    public int h;
    public byte i;
    public /* synthetic */ fa00 j;
    public final /* synthetic */ List k;
    public final /* synthetic */ ipo l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uno(List list, ipo ipoVar, Continuation continuation) {
        super(2, continuation);
        this.k = list;
        this.l = ipoVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        uno unoVar = new uno(this.k, this.l, continuation);
        unoVar.j = (fa00) obj;
        return unoVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((uno) create((fa00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b9, code lost:
    
        if (r6.C6(r0, r13) == r1) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            fa00 r0 = r13.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r13.i
            r3 = 2
            r4 = 1
            r5 = 0
            ipo r6 = r13.l
            if (r2 == 0) goto L23
            if (r2 == r4) goto L1c
            if (r2 != r3) goto L16
            defpackage.hzg.W(r14)
            goto Lbc
        L16:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r13)
            return r5
        L1c:
            int r2 = r13.h
            defpackage.hzg.W(r14)
            goto Laf
        L23:
            defpackage.hzg.W(r14)
            java.util.List r14 = r13.k
            r2 = r14
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r8 = r2.iterator()
        L34:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L4b
            java.lang.Object r9 = r8.next()
            r10 = r9
            qlo r10 = (defpackage.qlo) r10
            qlo r11 = defpackage.qlo.PoiOverlay
            if (r10 != r11) goto L47
            if (r0 == 0) goto L34
        L47:
            r7.add(r9)
            goto L34
        L4b:
            e6x r8 = r6.I
            int r7 = defpackage.gfj.U(r7)
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r7)
            r8.getClass()
            r8.m(r5, r9)
            boolean r7 = r2 instanceof java.util.Collection
            r8 = 0
            if (r7 == 0) goto L6c
            r7 = r2
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L6c
        L6a:
            r2 = r8
            goto L8c
        L6c:
            java.util.Iterator r2 = r2.iterator()
        L70:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L6a
            java.lang.Object r7 = r2.next()
            qlo r7 = (defpackage.qlo) r7
            plo r9 = defpackage.qlo.Companion
            r9.getClass()
            java.util.List r9 = defpackage.qlo.access$getHourlyOverlays$cp()
            boolean r7 = r9.contains(r7)
            if (r7 == 0) goto L70
            r2 = r4
        L8c:
            e6x r7 = r6.K
        L8e:
            java.lang.Object r9 = r7.getValue()
            r10 = r9
            jpo r10 = (defpackage.jpo) r10
            xjo r11 = defpackage.xjo.a
            r12 = 4
            jpo r10 = defpackage.jpo.a(r10, r11, r2, r8, r12)
            boolean r9 = r7.k(r9, r10)
            if (r9 == 0) goto L8e
            r13.j = r0
            r13.h = r2
            r13.i = r4
            java.lang.Object r14 = r6.F6(r14, r0, r13)
            if (r14 != r1) goto Laf
            goto Lbb
        Laf:
            r13.j = r5
            r13.h = r2
            r13.i = r3
            java.lang.Object r13 = r6.C6(r0, r13)
            if (r13 != r1) goto Lbc
        Lbb:
            return r1
        Lbc:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uno.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
