package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rso extends sso {
    public final List a;

    public rso(List list) {
        list.getClass();
        this.a = list;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:19:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x006c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x006c -> B:21:0x0070). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.sso
    public final java.lang.Object a(kotlin.jvm.functions.Function2 r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.pso
            if (r0 == 0) goto L13
            r0 = r8
            pso r0 = (defpackage.pso) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L1a
        L13:
            pso r0 = new pso
            yk6 r8 = (defpackage.yk6) r8
            r0.<init>(r6, r8)
        L1a:
            java.lang.Object r8 = r0.l
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.k
            java.util.Iterator r7 = r0.j
            java.util.Collection r2 = r0.i
            java.util.Collection r2 = (java.util.Collection) r2
            kotlin.jvm.functions.Function2 r4 = r0.h
            defpackage.hzg.W(r8)
            goto L70
        L33:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L3a:
            defpackage.hzg.W(r8)
            java.util.List r6 = r6.a
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r6 = r6.iterator()
            r2 = r7
            r7 = r6
            r6 = r2
            r2 = r8
        L4e:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L7d
            java.lang.Object r8 = r7.next()
            r0.h = r6
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            r0.i = r4
            r0.j = r7
            r0.k = r8
            r0.n = r3
            java.lang.Object r4 = r6.invoke(r8, r0)
            if (r4 != r1) goto L6c
            return r1
        L6c:
            r5 = r4
            r4 = r6
            r6 = r8
            r8 = r5
        L70:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L7b
            r2.add(r6)
        L7b:
            r6 = r4
            goto L4e
        L7d:
            java.util.List r2 = (java.util.List) r2
            rso r6 = new rso
            r6.<init>(r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rso.a(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0073 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0074  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0074 -> B:21:0x0077). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.sso
    public final java.lang.Object b(kotlin.jvm.functions.Function2 r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.qso
            if (r0 == 0) goto L13
            r0 = r8
            qso r0 = (defpackage.qso) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L1a
        L13:
            qso r0 = new qso
            yk6 r8 = (defpackage.yk6) r8
            r0.<init>(r6, r8)
        L1a:
            java.lang.Object r8 = r0.l
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L35
            java.util.Collection r6 = r0.k
            java.util.Collection r6 = (java.util.Collection) r6
            java.util.Iterator r7 = r0.j
            java.util.Collection r2 = r0.i
            java.util.Collection r2 = (java.util.Collection) r2
            kotlin.jvm.functions.Function2 r4 = r0.h
            defpackage.hzg.W(r8)
            goto L77
        L35:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L3c:
            defpackage.hzg.W(r8)
            java.util.List r6 = r6.a
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r8 = new java.util.ArrayList
            r2 = 10
            int r2 = defpackage.jz4.q(r2, r6)
            r8.<init>(r2)
            java.util.Iterator r6 = r6.iterator()
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
        L56:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L7d
            java.lang.Object r2 = r7.next()
            r0.h = r8
            r4 = r6
            java.util.Collection r4 = (java.util.Collection) r4
            r0.i = r4
            r0.j = r7
            r0.k = r4
            r0.n = r3
            java.lang.Object r2 = r8.invoke(r2, r0)
            if (r2 != r1) goto L74
            return r1
        L74:
            r4 = r8
            r8 = r2
            r2 = r6
        L77:
            r6.add(r8)
            r6 = r2
            r8 = r4
            goto L56
        L7d:
            java.util.List r6 = (java.util.List) r6
            rso r7 = new rso
            r7.<init>(r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rso.b(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rso) && Intrinsics.f(this.a, ((rso) obj).a);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + d6e.a(0, this.a.hashCode() * 29791, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PageEvent.StaticList with ");
        List list = this.a;
        sb.append(list.size());
        sb.append(" items (\n                    |   first item: ");
        sb.append(CollectionsKt.firstOrNull(list));
        sb.append("\n                    |   last item: ");
        sb.append(CollectionsKt.f0(list));
        sb.append("\n                    |   sourceLoadStates: null,\n                    |   placeholdersBefore: 0,\n                    |   placeholdersAfter: 0,\n                    ");
        return ndx.d(sb.toString().concat("|)"));
    }
}
