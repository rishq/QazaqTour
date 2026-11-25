package defpackage;

import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class dek {
    public static final long a;
    public static final Sequence b;

    static {
        vu9 vu9Var = wu9.c;
        cv9 cv9Var = cv9.SECONDS;
        a = bb20.G0(30, cv9Var);
        b = vlv.e(new wu9(bb20.G0(2, cv9Var)), new bek((byte) 0));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x007d  */
    /* JADX WARN: Code duplicated, block: B:28:0x009d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009d -> B:17:0x0058). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(defpackage.y1c r13, defpackage.yk6 r14) {
        /*
            boolean r0 = r14 instanceof defpackage.cek
            if (r0 == 0) goto L13
            r0 = r14
            cek r0 = (defpackage.cek) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            cek r0 = new cek
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.m
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.n
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L49
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L35
            int r13 = r0.j
            java.util.Iterator r2 = r0.i
            kotlin.jvm.functions.Function2 r6 = r0.h
            defpackage.hzg.W(r14)
            r14 = r2
            r2 = r0
            r0 = r14
            r14 = r6
            goto L58
        L35:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r13)
            return r3
        L3b:
            int r13 = r0.k
            long r6 = r0.l
            int r2 = r0.j
            java.util.Iterator r8 = r0.i
            kotlin.jvm.functions.Function2 r9 = r0.h
            defpackage.hzg.W(r14)
            goto L83
        L49:
            defpackage.hzg.W(r14)
            kotlin.sequences.Sequence r14 = defpackage.dek.b
            java.util.Iterator r14 = r14.iterator()
            r2 = 0
            r11 = r14
            r14 = r13
            r13 = r2
            r2 = r0
            r0 = r11
        L58:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto La6
            java.lang.Object r6 = r0.next()
            int r7 = r13 + 1
            if (r13 < 0) goto La2
            wu9 r6 = (defpackage.wu9) r6
            long r8 = r6.b
            r2.h = r14
            r2.i = r0
            r2.j = r7
            r2.l = r8
            r2.k = r13
            r2.n = r5
            java.lang.Object r6 = defpackage.cn1.J(r8, r2)
            if (r6 != r1) goto L7d
            goto L9c
        L7d:
            r11 = r8
            r8 = r0
            r0 = r2
            r2 = r7
            r6 = r11
            r9 = r14
        L83:
            int r14 = r13 + 1
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r14)
            r0.h = r9
            r0.i = r8
            r0.j = r2
            r0.l = r6
            r0.k = r13
            r0.n = r4
            java.lang.Object r13 = r9.invoke(r10, r0)
            if (r13 != r1) goto L9d
        L9c:
            return r1
        L9d:
            r13 = r2
            r14 = r9
            r2 = r0
            r0 = r8
            goto L58
        La2:
            defpackage.iz4.p()
            throw r3
        La6:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dek.a(y1c, yk6):java.lang.Object");
    }
}
