package defpackage;

import com.alltrails.alltrails.ui.navigator.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hdm extends lwx implements Function2 {
    public a h;
    public byte i;
    public final /* synthetic */ a j;
    public final /* synthetic */ vie k;
    public final /* synthetic */ my0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hdm(a aVar, vie vieVar, my0 my0Var, Continuation continuation) {
        super(2, continuation);
        this.j = aVar;
        this.k = vieVar;
        this.l = my0Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new hdm(this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((hdm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
    
        if (r10 == r0) goto L17;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r9.i
            com.alltrails.alltrails.ui.navigator.a r3 = r9.j
            r2 = 2
            r4 = 1
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r2) goto L14
            com.alltrails.alltrails.ui.navigator.a r3 = r9.h
            defpackage.hzg.W(r10)
            goto L48
        L14:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            r9 = 0
            return r9
        L1b:
            defpackage.hzg.W(r10)
            goto L2d
        L1f:
            defpackage.hzg.W(r10)
            r9.i = r4
            dgh[] r10 = com.alltrails.alltrails.ui.navigator.a.q2
            java.lang.Object r10 = r3.Y6(r9)
            if (r10 != r0) goto L2d
            goto L47
        L2d:
            b40$c r10 = (b40.c) r10
            if (r10 == 0) goto L54
            long r4 = r10.m35unboximpl()
            r10 = r2
            lu r2 = r3.D1
            r9.h = r3
            r9.i = r10
            vie r6 = r9.k
            my0 r7 = r9.l
            r8 = r9
            java.lang.Object r10 = r2.a(r3, r4, r6, r7, r8)
            if (r10 != r0) goto L48
        L47:
            return r0
        L48:
            h50 r10 = (defpackage.h50) r10
            hxl r9 = new hxl
            or20 r0 = defpackage.or20.Adding
            r9.<init>(r10, r0)
            r3.B6(r9)
        L54:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hdm.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
