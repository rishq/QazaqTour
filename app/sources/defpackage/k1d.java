package defpackage;

import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k1d {
    public final wbb a;

    public k1d(wbb wbbVar) {
        wbbVar.getClass();
        this.a = wbbVar;
    }

    public final vei a() {
        vei veiVarB = a.b();
        wbb wbbVar = this.a;
        rj9 rj9Var = new rj9(wbbVar.a.e());
        xe xeVar = new xe();
        ye9 ye9Var = new ye9();
        g0r g0rVar = wbbVar.a;
        veiVarB.addAll(iz4.j(rj9Var, xeVar, ye9Var, new w6i(g0rVar.e()), new h0a(g0rVar.e()), new tpx(), new ga2(), new x6u(), new cyr(), new ml00(), new zpf(g0rVar.e()), new aku()));
        return a.a(veiVarB);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0074 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0075  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0075 -> B:21:0x0078). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(com.qazaqtour.model.filter.Filter r7, defpackage.yk6 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.j1d
            if (r0 == 0) goto L13
            r0 = r8
            j1d r0 = (defpackage.j1d) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            j1d r0 = new j1d
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.l
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L33
            java.util.Collection r6 = r0.k
            java.util.Collection r6 = (java.util.Collection) r6
            java.util.Iterator r7 = r0.j
            java.util.Collection r2 = r0.i
            java.util.Collection r2 = (java.util.Collection) r2
            com.qazaqtour.model.filter.Filter r4 = r0.h
            defpackage.hzg.W(r8)
            goto L78
        L33:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L3a:
            defpackage.hzg.W(r8)
            vei r6 = r6.a()
            java.util.ArrayList r8 = new java.util.ArrayList
            r2 = 10
            int r2 = defpackage.jz4.q(r2, r6)
            r8.<init>(r2)
            r2 = 0
            java.util.ListIterator r6 = r6.listIterator(r2)
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
        L55:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L80
            java.lang.Object r2 = r7.next()
            kw2 r2 = (defpackage.kw2) r2
            r0.h = r8
            r4 = r6
            java.util.Collection r4 = (java.util.Collection) r4
            r0.i = r4
            r0.j = r7
            r0.k = r4
            r0.n = r3
            java.lang.Object r2 = r2.c(r8, r0)
            if (r2 != r1) goto L75
            return r1
        L75:
            r4 = r8
            r8 = r2
            r2 = r6
        L78:
            kw2 r8 = (defpackage.kw2) r8
            r6.add(r8)
            r6 = r2
            r8 = r4
            goto L55
        L80:
            java.util.List r6 = (java.util.List) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k1d.b(com.qazaqtour.model.filter.Filter, yk6):java.lang.Object");
    }
}
