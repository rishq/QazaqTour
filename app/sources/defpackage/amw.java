package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class amw extends lwx implements y3e {
    public add h;
    public byte i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ cmw l;
    public final /* synthetic */ long m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public amw(long j, cmw cmwVar, Continuation continuation) {
        super(3, continuation);
        this.l = cmwVar;
        this.m = j;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        cmw cmwVar = this.l;
        amw amwVar = new amw(this.m, cmwVar, (Continuation) obj3);
        amwVar.j = (add) obj;
        amwVar.k = obj2;
        return amwVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        if (r11 == r2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0078, code lost:
    
        if (defpackage.uq50.B(r0, r1, r10) == r2) goto L22;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            add r0 = r10.j
            java.lang.Object r1 = r10.k
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r3 = r10.i
            cmw r4 = r10.l
            r5 = 2
            r6 = 1
            r7 = 0
            if (r3 == 0) goto L23
            if (r3 == r6) goto L1d
            if (r3 != r5) goto L17
            defpackage.hzg.W(r11)
            goto L7b
        L17:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r7
        L1d:
            add r0 = r10.h
            defpackage.hzg.W(r11)
            goto L49
        L23:
            defpackage.hzg.W(r11)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r11 = r1.booleanValue()
            if (r11 != 0) goto L36
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            gv6 r1 = new gv6
            r1.<init>(r11, r5)
            goto L6c
        L36:
            qxe r11 = r4.g
            r10.j = r7
            r10.k = r7
            r10.h = r0
            r10.i = r6
            long r8 = r10.m
            java.lang.Object r11 = r11.a(r8, r10)
            if (r11 != r2) goto L49
            goto L7a
        L49:
            v30 r11 = (defpackage.v30) r11
            if (r11 == 0) goto L65
            long r8 = r11.a
            lc8 r11 = r4.a
            bvt r11 = r11.a
            java.lang.String r1 = "table_smart_download"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            jc8 r3 = new jc8
            r4 = 3
            r3.<init>(r8, r4)
            r4 = 0
            dgd r1 = defpackage.mwr.F(r11, r4, r1, r3)
            goto L6c
        L65:
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            gv6 r1 = new gv6
            r1.<init>(r11, r5)
        L6c:
            r10.j = r7
            r10.k = r7
            r10.h = r7
            r10.i = r5
            java.lang.Object r10 = defpackage.uq50.B(r0, r1, r10)
            if (r10 != r2) goto L7b
        L7a:
            return r2
        L7b:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.amw.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
