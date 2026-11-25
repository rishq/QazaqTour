package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class i5v extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ hb1 i;
    public final /* synthetic */ hqw j;
    public final /* synthetic */ tfg k;
    public final /* synthetic */ fqw l;
    public final /* synthetic */ float m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5v(hb1 hb1Var, hqw hqwVar, tfg tfgVar, fqw fqwVar, float f, Continuation continuation) {
        super(2, continuation);
        this.i = hb1Var;
        this.j = hqwVar;
        this.k = tfgVar;
        this.l = fqwVar;
        this.m = f;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new i5v(this.i, this.j, this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((i5v) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0081 -> B:13:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            vo6 r6 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r0 = r14.h
            float r7 = r14.m
            fqw r8 = r14.l
            r9 = 0
            r10 = 250(0xfa, float:3.5E-43)
            r11 = 3
            r12 = 1
            r13 = 2
            if (r0 == 0) goto L26
            if (r0 == r12) goto L22
            if (r0 == r13) goto L1e
            if (r0 != r11) goto L17
            goto L26
        L17:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            r0 = 0
            return r0
        L1e:
            defpackage.hzg.W(r15)
            goto L53
        L22:
            defpackage.hzg.W(r15)
            goto L34
        L26:
            defpackage.hzg.W(r15)
        L29:
            r14.h = r12
            r0 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r0 = defpackage.cn1.I(r0, r14)
            if (r0 != r6) goto L34
            goto L83
        L34:
            java.lang.Float r1 = new java.lang.Float
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.<init>(r0)
            lr6 r0 = defpackage.wx9.d
            j210 r2 = defpackage.uq50.o0(r10, r9, r0, r13)
            g5v r3 = new g5v
            r3.<init>(r8, r7, r12)
            r14.h = r13
            hb1 r0 = r14.i
            r5 = 4
            r4 = r14
            java.lang.Object r0 = defpackage.hb1.b(r0, r1, r2, r3, r4, r5)
            if (r0 != r6) goto L53
            goto L83
        L53:
            hqw r0 = r14.j
            int r1 = r0.g()
            int r1 = r1 + r12
            tfg r2 = r14.k
            java.util.List r2 = r2.b
            int r2 = r2.size()
            int r1 = r1 % r2
            r0.h(r1)
            java.lang.Float r1 = new java.lang.Float
            r0 = 0
            r1.<init>(r0)
            lr6 r0 = defpackage.wx9.d
            j210 r2 = defpackage.uq50.o0(r10, r9, r0, r13)
            g5v r3 = new g5v
            r3.<init>(r8, r7, r11)
            r14.h = r11
            hb1 r0 = r14.i
            r5 = 4
            r4 = r14
            java.lang.Object r0 = defpackage.hb1.b(r0, r1, r2, r3, r4, r5)
            if (r0 != r6) goto L29
        L83:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
