package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class obp extends lwx implements a4e {
    public ybp h;
    public Collection i;
    public Iterator j;
    public boolean k;
    public /* synthetic */ List l;
    public /* synthetic */ Map m;
    public /* synthetic */ boolean n;
    public final /* synthetic */ ybp o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public obp(ybp ybpVar, Continuation continuation) {
        super(4, continuation);
        this.o = ybpVar;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        obp obpVar = new obp(this.o, (Continuation) obj4);
        obpVar.l = (List) obj;
        obpVar.m = (Map) obj2;
        obpVar.n = zBooleanValue;
        return obpVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    /* JADX WARN: Code duplicated, block: B:15:0x0057  */
    /* JADX WARN: Code duplicated, block: B:17:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x009c  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x006f -> B:28:0x009a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0096 -> B:27:0x0097). Please report as a decompilation issue!!! */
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
            java.util.List r0 = r14.l
            java.util.List r0 = (java.util.List) r0
            java.util.Map r1 = r14.m
            java.util.Map r1 = (java.util.Map) r1
            boolean r2 = r14.n
            vo6 r3 = defpackage.vo6.COROUTINE_SUSPENDED
            boolean r4 = r14.k
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L27
            if (r4 != r5) goto L21
            java.util.Iterator r0 = r14.j
            java.util.Collection r4 = r14.i
            java.util.Collection r4 = (java.util.Collection) r4
            ybp r7 = r14.h
            defpackage.hzg.W(r15)
            goto L97
        L21:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r14)
            return r6
        L27:
            defpackage.hzg.W(r15)
            if (r2 == 0) goto La3
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.Iterator r0 = r0.iterator()
            ybp r4 = r14.o
            r8 = r4
            r4 = r15
        L3b:
            boolean r15 = r0.hasNext()
            if (r15 == 0) goto La0
            java.lang.Object r15 = r0.next()
            uqa r15 = (defpackage.uqa) r15
            long r9 = r15.b
            q6p r15 = new q6p
            r15.<init>(r9)
            java.lang.Object r15 = r1.get(r15)
            r11 = r15
            nn9 r11 = (defpackage.nn9) r11
            if (r11 == 0) goto L71
            r8.getClass()
            fn9 r15 = defpackage.fn9.a
            boolean r15 = r11.equals(r15)
            if (r15 != 0) goto L71
            boolean r15 = r11 instanceof defpackage.in9
            if (r15 != 0) goto L71
            kn9 r15 = defpackage.kn9.a
            boolean r15 = r11.equals(r15)
            if (r15 == 0) goto L6f
            goto L71
        L6f:
            r15 = r6
            goto L9a
        L71:
            r14.l = r6
            r15 = r1
            java.util.Map r15 = (java.util.Map) r15
            r14.m = r15
            r14.h = r8
            r15 = r4
            java.util.Collection r15 = (java.util.Collection) r15
            r14.i = r15
            r14.j = r0
            r14.n = r2
            r14.k = r5
            io6 r15 = r8.g
            q1 r7 = new q1
            r12 = 0
            r13 = 10
            r7.<init>(r8, r9, r11, r12, r13)
            java.lang.Object r15 = defpackage.ln1.K0(r15, r7, r14)
            if (r15 != r3) goto L96
            return r3
        L96:
            r7 = r8
        L97:
            e60 r15 = (defpackage.e60) r15
            r8 = r7
        L9a:
            if (r15 == 0) goto L3b
            r4.add(r15)
            goto L3b
        La0:
            java.util.List r4 = (java.util.List) r4
            return r4
        La3:
            y9a r14 = defpackage.y9a.b
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.obp.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
