package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b7k extends lwx implements a4e {
    public byte h;
    public /* synthetic */ lhc i;
    public /* synthetic */ sd j;
    public /* synthetic */ boolean k;
    public final /* synthetic */ sd l;
    public final /* synthetic */ f7k m;
    public final /* synthetic */ zgo n;
    public final /* synthetic */ to6 o;
    public final /* synthetic */ qlo p;
    public final /* synthetic */ v6k q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7k(sd sdVar, f7k f7kVar, zgo zgoVar, to6 to6Var, qlo qloVar, v6k v6kVar, Continuation continuation) {
        super(4, continuation);
        this.l = sdVar;
        this.m = f7kVar;
        this.n = zgoVar;
        this.o = to6Var;
        this.p = qloVar;
        this.q = v6kVar;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        qlo qloVar = this.p;
        v6k v6kVar = this.q;
        b7k b7kVar = new b7k(this.l, this.m, this.n, this.o, qloVar, v6kVar, (Continuation) obj4);
        b7kVar.i = (lhc) obj;
        b7kVar.j = (sd) obj2;
        b7kVar.k = zBooleanValue;
        return b7kVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX WARN: Code duplicated, block: B:24:0x007e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        if (r12.k(r1, r11) == r3) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0092, code lost:
    
        if (r7.F6(r11.p, r11.q, r11) == r3) goto L28;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            lhc r0 = r11.i
            sd r1 = r11.j
            boolean r2 = r11.k
            vo6 r3 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r4 = r11.h
            to6 r5 = r11.o
            sd r6 = r11.l
            f7k r7 = r11.m
            r8 = 2
            r9 = 1
            r10 = 0
            if (r4 == 0) goto L28
            if (r4 == r9) goto L24
            if (r4 != r8) goto L1e
            defpackage.hzg.W(r12)
            goto L95
        L1e:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r11)
            return r10
        L24:
            defpackage.hzg.W(r12)
            goto L4a
        L28:
            defpackage.hzg.W(r12)
            boolean r12 = kotlin.jvm.internal.Intrinsics.f(r1, r6)
            if (r12 == 0) goto L33
            if (r2 == 0) goto L4d
        L33:
            g830 r12 = r7.c
            zgo r1 = r11.n
            pee r1 = r1.getFeature()
            r11.i = r0
            r11.j = r10
            r11.k = r2
            r11.h = r9
            java.lang.Object r12 = r12.k(r1, r11)
            if (r12 != r3) goto L4a
            goto L94
        L4a:
            defpackage.al6.Z(r5, r10)
        L4d:
            int[] r12 = defpackage.a7k.a
            int r0 = r0.ordinal()
            r12 = r12[r0]
            if (r12 == r9) goto L82
            if (r12 != r8) goto L7e
            qlo r11 = r6.a
            zgo r12 = r6.b
            com.alltrails.infra.plus.upsell.domain.UpsellTrigger$Feature$Paywall r12 = r12.getPreviewEndedTrigger()
            cl20 r0 = r7.f
            gho r1 = new gho
            r1.<init>(r12, r11)
            r0.b(r1)
            e6x r11 = r7.j
        L6d:
            java.lang.Object r12 = r11.getValue()
            r0 = r12
            sd r0 = (defpackage.sd) r0
            boolean r12 = r11.k(r12, r10)
            if (r12 == 0) goto L6d
            defpackage.al6.Z(r5, r10)
            goto L95
        L7e:
            defpackage.k530.a()
            return r10
        L82:
            r11.i = r10
            r11.j = r10
            r11.k = r2
            r11.h = r8
            qlo r12 = r11.p
            v6k r0 = r11.q
            java.lang.Object r11 = r7.F6(r12, r0, r11)
            if (r11 != r3) goto L95
        L94:
            return r3
        L95:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b7k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
