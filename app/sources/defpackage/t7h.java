package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t7h extends act implements Function2 {
    public z4n h;
    public tk4 i;
    public int j;
    public int k;
    public byte l;
    public /* synthetic */ Object m;
    public final /* synthetic */ u7h n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7h(u7h u7hVar, Continuation continuation) {
        super(2, continuation);
        this.n = u7hVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        t7h t7hVar = new t7h(this.n, continuation);
        t7hVar.m = obj;
        return t7hVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((t7h) create((plv) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0064 -> B:27:0x007e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007b -> B:27:0x007e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.m
            plv r0 = (defpackage.plv) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r8.l
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L27
            if (r2 == r4) goto L23
            if (r2 != r3) goto L1d
            int r2 = r8.k
            int r4 = r8.j
            tk4 r5 = r8.i
            z4n r6 = r8.h
            defpackage.hzg.W(r9)
            goto L7e
        L1d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r5
        L23:
            defpackage.hzg.W(r9)
            goto L83
        L27:
            defpackage.hzg.W(r9)
            u7h r9 = r8.n
            java.lang.Object r9 = r9.M()
            boolean r2 = r9 instanceof defpackage.tk4
            if (r2 == 0) goto L43
            tk4 r9 = (defpackage.tk4) r9
            u7h r9 = r9.h
            r8.m = r5
            r8.l = r4
            vo6 r8 = r0.a(r9, r8)
            if (r8 != r1) goto L83
            goto L7d
        L43:
            boolean r2 = r9 instanceof defpackage.cig
            if (r2 == 0) goto L83
            cig r9 = (defpackage.cig) r9
            z4n r9 = r9.getList()
            if (r9 == 0) goto L83
            java.lang.Object r2 = r9.e()
            r2.getClass()
            gcj r2 = (defpackage.gcj) r2
            r4 = 0
            r6 = r9
            r5 = r2
            r2 = r4
        L5c:
            boolean r9 = r5.equals(r6)
            if (r9 != 0) goto L83
            boolean r9 = r5 instanceof defpackage.tk4
            if (r9 == 0) goto L7e
            r9 = r5
            tk4 r9 = (defpackage.tk4) r9
            u7h r7 = r9.h
            r8.m = r0
            r8.h = r6
            r8.i = r9
            r8.j = r4
            r8.k = r2
            r8.l = r3
            vo6 r9 = r0.a(r7, r8)
            if (r9 != r1) goto L7e
        L7d:
            return r1
        L7e:
            gcj r5 = r5.f()
            goto L5c
        L83:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t7h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
