package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ll3 {
    public final cil a = new cil(new ml3[16]);

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    /* JADX WARN: Code duplicated, block: B:18:0x0061 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005f -> B:19:0x0062). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(defpackage.zis r9, defpackage.yk6 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.kl3
            if (r0 == 0) goto L13
            r0 = r10
            kl3 r0 = (defpackage.kl3) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            kl3 r0 = new kl3
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.l
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L30
            int r8 = r0.k
            int r9 = r0.j
            java.lang.Object[] r2 = r0.i
            zis r4 = r0.h
            defpackage.hzg.W(r10)
            r10 = r4
            goto L62
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            r8 = 0
            return r8
        L37:
            defpackage.hzg.W(r10)
            cil r8 = r8.a
            java.lang.Object[] r10 = r8.b
            int r8 = r8.d
            r2 = 0
            r7 = r10
            r10 = r9
            r9 = r2
            r2 = r7
        L45:
            if (r9 >= r8) goto L64
            r4 = r2[r9]
            ml3 r4 = (defpackage.ml3) r4
            de1 r5 = new de1
            r6 = 4
            r5.<init>(r10, r6)
            r0.h = r10
            r0.i = r2
            r0.j = r9
            r0.k = r8
            r0.n = r3
            java.lang.Object r4 = defpackage.cb60.v(r4, r5, r0)
            if (r4 != r1) goto L62
            return r1
        L62:
            int r9 = r9 + r3
            goto L45
        L64:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll3.a(zis, yk6):java.lang.Object");
    }
}
