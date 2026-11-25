package defpackage;

import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ljo {
    public static final /* synthetic */ dgh[] f = {new khl(ljo.class, "_isHeatmapActiveSession", "get_isHeatmapActiveSession()Z", 0)};
    public static final Map g = sjk.e(new Pair(qlo.HeatmapOverlay, new ijo(fjo.d, ree.b)), new Pair(qlo.SlopeAngleOverlay, new ijo(hjo.d, qfe.b)), new Pair(qlo.HillshadeOverlay, new ijo(gjo.d, yee.b)));
    public final ozq a;
    public final grf b;
    public final yif c;
    public final s0o d;
    public final v0s e;

    public ljo(ozq ozqVar, grf grfVar, yif yifVar, s0o s0oVar) {
        ozqVar.getClass();
        yifVar.getClass();
        s0oVar.getClass();
        this.a = ozqVar;
        this.b = grfVar;
        this.c = yifVar;
        this.d = s0oVar;
        this.e = ozqVar.c(fjo.d, Boolean.FALSE, kzq.Apply);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    /* JADX WARN: Code duplicated, block: B:27:0x008f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0083 -> B:25:0x0087). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(java.util.Collection r9, defpackage.yk6 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.jjo
            if (r0 == 0) goto L13
            r0 = r10
            jjo r0 = (defpackage.jjo) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            jjo r0 = new jjo
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.l
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L31
            ijo r9 = r0.k
            qlo r2 = r0.j
            java.util.Iterator r4 = r0.i
            java.util.Collection r5 = r0.h
            java.util.Collection r5 = (java.util.Collection) r5
            defpackage.hzg.W(r10)
            goto L87
        L31:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            r8 = 0
            return r8
        L38:
            defpackage.hzg.W(r10)
            s0o r10 = r8.d
            boolean r10 = r10.isConnected()
            if (r10 != 0) goto L46
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L46:
            java.util.Map r10 = defpackage.ljo.g
            java.util.Set r10 = r10.entrySet()
            java.util.Iterator r10 = r10.iterator()
            r4 = r10
        L51:
            boolean r10 = r4.hasNext()
            if (r10 == 0) goto La0
            java.lang.Object r10 = r4.next()
            java.util.Map$Entry r10 = (java.util.Map.Entry) r10
            java.lang.Object r2 = r10.getKey()
            qlo r2 = (defpackage.qlo) r2
            java.lang.Object r10 = r10.getValue()
            ijo r10 = (defpackage.ijo) r10
            bge r5 = r10.b
            r6 = r9
            java.util.Collection r6 = (java.util.Collection) r6
            r0.h = r6
            r0.i = r4
            r0.j = r2
            r0.k = r10
            r0.n = r3
            yif r6 = r8.c
            zif r6 = (defpackage.zif) r6
            java.lang.Object r5 = r6.b(r5, r0)
            if (r5 != r1) goto L83
            return r1
        L83:
            r7 = r5
            r5 = r9
            r9 = r10
            r10 = r7
        L87:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L9e
            bg8 r9 = r9.a
            boolean r10 = r5.contains(r2)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            ozq r2 = r8.a
            defpackage.ozq.g(r2, r9, r10)
        L9e:
            r9 = r5
            goto L51
        La0:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ljo.a(java.util.Collection, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00e0 -> B:34:0x00e5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable b(java.util.List r19, defpackage.yk6 r20) {
        /*
            Method dump skipped, instruction units count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ljo.b(java.util.List, yk6):java.io.Serializable");
    }
}
