package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class amn extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public final /* synthetic */ emn j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ amn(emn emnVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = emnVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        emn emnVar = this.j;
        switch (b) {
            case 0:
                return new amn(emnVar, continuation, (byte) 0);
            default:
                return new amn(emnVar, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((amn) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        if (defpackage.uq50.r((defpackage.ycd) r9, r1, r8) == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009f, code lost:
    
        if (r9.emit(defpackage.rln.a, r8) == r0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ac, code lost:
    
        if (r9.emit(defpackage.pln.a, r8) == r0) goto L38;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            byte r0 = r8.h
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r2 = 1
            r3 = 2
            emn r4 = r8.j
            r5 = 0
            switch(r0) {
                case 0: goto L48;
                default: goto Lc;
            }
        Lc:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r6 = r8.i
            if (r6 == 0) goto L22
            if (r6 == r2) goto L1e
            if (r6 != r3) goto L1a
            defpackage.hzg.W(r9)
            goto L45
        L1a:
            defpackage.k530.f(r1)
            goto L47
        L1e:
            defpackage.hzg.W(r9)
            goto L32
        L22:
            defpackage.hzg.W(r9)
            dsn r9 = r4.g
            r8.i = r2
            jnn r9 = (defpackage.jnn) r9
            dbe r9 = r9.f()
            if (r9 != r0) goto L32
            goto L43
        L32:
            ycd r9 = (defpackage.ycd) r9
            tim r1 = new tim
            r2 = 14
            r1.<init>(r4, r5, r2)
            r8.i = r3
            java.lang.Object r8 = defpackage.uq50.r(r9, r1, r8)
            if (r8 != r0) goto L45
        L43:
            r5 = r0
            goto L47
        L45:
            kotlin.Unit r5 = kotlin.Unit.a
        L47:
            return r5
        L48:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r6 = r8.i
            r7 = 3
            if (r6 == 0) goto L62
            if (r6 == r2) goto L5e
            if (r6 == r3) goto L5a
            if (r6 != r7) goto L56
            goto L5a
        L56:
            defpackage.k530.f(r1)
            goto Lb2
        L5a:
            defpackage.hzg.W(r9)
            goto Lb0
        L5e:
            defpackage.hzg.W(r9)
            goto L8d
        L62:
            defpackage.hzg.W(r9)
            r8.i = r2
            g830 r9 = r4.j
            ife r1 = defpackage.ife.b
            r9.getClass()
            yif r9 = r9.a
            zif r9 = (defpackage.zif) r9
            oh4 r9 = r9.a(r1)
            fvn r1 = r4.h
            ycd r1 = r1.b
            x00 r2 = new x00
            r6 = 13
            r2.<init>(r7, r5, r6)
            nfd r5 = new nfd
            r5.<init>(r9, r1, r2)
            java.lang.Object r9 = defpackage.cn3.M(r5, r8)
            if (r9 != r0) goto L8d
            goto Lae
        L8d:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto La2
            m4w r9 = r4.F
            r8.i = r3
            rln r1 = defpackage.rln.a
            java.lang.Object r8 = r9.emit(r1, r8)
            if (r8 != r0) goto Lb0
            goto Lae
        La2:
            m4w r9 = r4.F
            r8.i = r7
            pln r1 = defpackage.pln.a
            java.lang.Object r8 = r9.emit(r1, r8)
            if (r8 != r0) goto Lb0
        Lae:
            r5 = r0
            goto Lb2
        Lb0:
            kotlin.Unit r5 = kotlin.Unit.a
        Lb2:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.amn.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
