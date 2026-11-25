package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y2f extends lwx implements y3e {
    public byte h;
    public /* synthetic */ add i;
    public /* synthetic */ f2f j;

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        y2f y2fVar = new y2f(3, (Continuation) obj3);
        y2fVar.i = (add) obj;
        y2fVar.j = (f2f) obj2;
        return y2fVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        if (r0.emit(r3, r10) == r2) goto L20;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            add r0 = r10.i
            f2f r1 = r10.j
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r3 = r10.h
            r4 = 0
            r5 = 3
            r6 = 2
            r7 = 1
            if (r3 == 0) goto L26
            if (r3 == r7) goto L22
            if (r3 == r6) goto L1e
            if (r3 != r5) goto L18
            defpackage.hzg.W(r11)
            goto L66
        L18:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r4
        L1e:
            defpackage.hzg.W(r11)
            goto L45
        L22:
            defpackage.hzg.W(r11)
            goto L36
        L26:
            defpackage.hzg.W(r11)
            r10.i = r0
            r10.j = r1
            r10.h = r7
            java.lang.Object r11 = r0.emit(r1, r10)
            if (r11 != r2) goto L36
            goto L65
        L36:
            r10.i = r0
            r10.j = r1
            r10.h = r6
            r6 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r11 = defpackage.cn1.I(r6, r10)
            if (r11 != r2) goto L45
            goto L65
        L45:
            long r6 = r1.c
            r8 = 10000000000(0x2540be400, double:4.9406564584E-314)
            long r6 = r6 + r8
            m2f r11 = r1.a
            java.lang.Double r1 = r1.b
            r11.getClass()
            f2f r3 = new f2f
            r3.<init>(r11, r1, r6)
            r10.i = r4
            r10.j = r4
            r10.h = r5
            java.lang.Object r10 = r0.emit(r3, r10)
            if (r10 != r2) goto L66
        L65:
            return r2
        L66:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y2f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
