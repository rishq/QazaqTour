package defpackage;

import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class tq9 {
    public static final float a = 0.125f / 18.0f;

    /* JADX WARN: Code duplicated, block: B:25:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b6 A[LOOP:0: B:24:0x00a0->B:28:0x00b6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0 A[EDGE_INSN: B:66:0x00c0->B:30:0x00c0 BREAK  A[LOOP:0: B:24:0x00a0->B:28:0x00b6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0089 -> B:23:0x0094). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(defpackage.swx r17, defpackage.ssq r18, defpackage.nsq r19, defpackage.x23 r20) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq9.a(swx, ssq, nsq, x23):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:27:0x0082 A[LOOP:0: B:23:0x006e->B:27:0x0082, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0086 A[EDGE_INSN: B:54:0x0086->B:29:0x0086 BREAK  A[LOOP:0: B:23:0x006e->B:27:0x0082], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005c -> B:22:0x0061). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(defpackage.swx r17, long r18, defpackage.yk6 r20) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq9.b(swx, long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c9 A[LOOP:0: B:24:0x00b1->B:28:0x00c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d9 A[EDGE_INSN: B:66:0x00d9->B:30:0x00d9 BREAK  A[LOOP:0: B:24:0x00b1->B:28:0x00c9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x016b -> B:60:0x0172). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(defpackage.swx r18, long r19, int r21, defpackage.nq9 r22, defpackage.x23 r23) {
        /*
            Method dump skipped, instruction units count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq9.c(swx, long, int, nq9, x23):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [els] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    public static final Object d(swx swxVar, long j, x23 x23Var) {
        gq9 gq9Var;
        Object obj;
        ssq ssqVar;
        zks zksVar;
        if (x23Var instanceof gq9) {
            gq9Var = (gq9) x23Var;
            int i = gq9Var.l;
            if ((i & Level.ALL_INT) != 0) {
                gq9Var.l = i - Level.ALL_INT;
            } else {
                gq9Var = new gq9(x23Var);
            }
        } else {
            gq9Var = new gq9(x23Var);
        }
        Object obj2 = gq9Var.k;
        Object obj3 = vo6.COROUTINE_SUSPENDED;
        int i2 = gq9Var.l;
        try {
            if (i2 == 0) {
                hzg.W(obj2);
                if (!l(swxVar.g.v, j)) {
                    List list = swxVar.g.v.a;
                    int size = list.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            obj = null;
                            break;
                        }
                        obj = list.get(i3);
                        if (uq50.D(((ssq) obj).a, j)) {
                            break;
                        }
                        i3++;
                    }
                    ssqVar = (ssq) obj;
                    if (ssqVar != null) {
                        els elsVar = new els();
                        els elsVar2 = new els();
                        elsVar2.b = ssqVar;
                        long jB = swxVar.f().b();
                        zks zksVar2 = new zks();
                        Function2 hq9Var = new hq9(zksVar2, elsVar2, elsVar, null);
                        gq9Var.h = ssqVar;
                        gq9Var.i = elsVar;
                        gq9Var.j = zksVar2;
                        gq9Var.l = 1;
                        if (swxVar.g(jB, hq9Var, gq9Var) == obj3) {
                            return obj3;
                        }
                        zksVar = zksVar2;
                        j = elsVar;
                    }
                }
                return null;
            }
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zksVar = gq9Var.j;
            els elsVar3 = gq9Var.i;
            ssqVar = gq9Var.h;
            hzg.W(obj2);
            j = elsVar3;
            if (zksVar.b) {
                ssq ssqVar2 = (ssq) j.b;
                return ssqVar2 == null ? ssqVar : ssqVar2;
            }
            return null;
        } catch (PointerEventTimeoutCancellationException unused) {
            ssq ssqVar3 = (ssq) j.b;
            return ssqVar3 == null ? ssqVar : ssqVar3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c8 A[LOOP:0: B:26:0x00b0->B:30:0x00c8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d8 A[EDGE_INSN: B:68:0x00d8->B:32:0x00d8 BREAK  A[LOOP:0: B:26:0x00b0->B:30:0x00c8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0164 -> B:62:0x016f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object e(defpackage.swx r18, long r19, defpackage.sau r21, defpackage.x23 r22) {
        /*
            Method dump skipped, instruction units count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq9.e(swx, long, sau, x23):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c9 A[LOOP:0: B:24:0x00b1->B:28:0x00c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d9 A[EDGE_INSN: B:66:0x00d9->B:30:0x00d9 BREAK  A[LOOP:0: B:24:0x00b1->B:28:0x00c9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x016f -> B:60:0x0176). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object f(defpackage.swx r18, long r19, int r21, defpackage.nq9 r22, defpackage.x23 r23) {
        /*
            Method dump skipped, instruction units count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq9.f(swx, long, int, nq9, x23):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c7 A[LOOP:0: B:24:0x00af->B:28:0x00c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d7 A[EDGE_INSN: B:66:0x00d7->B:30:0x00d7 BREAK  A[LOOP:0: B:24:0x00af->B:28:0x00c7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x016d -> B:60:0x0174). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object g(defpackage.swx r18, long r19, defpackage.w41 r21, defpackage.x23 r22) {
        /*
            Method dump skipped, instruction units count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq9.g(swx, long, w41, x23):java.lang.Object");
    }

    public static final Object h(wsq wsqVar, Function1 function1, Function0 function0, Function0 function2, Function2 function3, Continuation continuation) {
        Object objJ = bb20.j(wsqVar, new lq9(new ga9((byte) 14), new zt1(function1, (byte) 2), function3, function2, new qk(function0, HttpConstants.CR), (Continuation) null), continuation);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (objJ != vo6Var) {
            objJ = Unit.a;
        }
        return objJ == vo6Var ? objJ : Unit.a;
    }

    public static final Object i(wsq wsqVar, Function1 function1, Function0 function0, Function0 function2, Function2 function3, Continuation continuation) {
        Object objJ = bb20.j(wsqVar, new j99(function1, function0, function2, function3, null, (byte) 1), continuation);
        return objJ == vo6.COROUTINE_SUSPENDED ? objJ : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object j(defpackage.swx r4, long r5, kotlin.jvm.functions.Function1 r7, defpackage.x23 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.pq9
            if (r0 == 0) goto L13
            r0 = r8
            pq9 r0 = (defpackage.pq9) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            pq9 r0 = new pq9
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            kotlin.jvm.functions.Function1 r4 = r0.i
            swx r5 = r0.h
            defpackage.hzg.W(r8)
            r7 = r4
            r4 = r5
            goto L44
        L2d:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r4)
            r4 = 0
            return r4
        L34:
            defpackage.hzg.W(r8)
        L37:
            r0.h = r4
            r0.i = r7
            r0.k = r3
            java.lang.Object r8 = b(r4, r5, r0)
            if (r8 != r1) goto L44
            return r1
        L44:
            ssq r8 = (defpackage.ssq) r8
            if (r8 != 0) goto L4b
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4b:
            boolean r5 = defpackage.a930.u(r8)
            if (r5 == 0) goto L54
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L54:
            r7.invoke(r8)
            long r5 = r8.a
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq9.j(swx, long, kotlin.jvm.functions.Function1, x23):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX WARN: Code duplicated, block: B:28:0x009e A[LOOP:0: B:24:0x0088->B:28:0x009e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x00a8 A[EDGE_INSN: B:73:0x00a8->B:30:0x00a8 BREAK  A[LOOP:0: B:24:0x0088->B:28:0x009e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0076 -> B:23:0x007c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object k(defpackage.swx r17, long r18, kotlin.jvm.functions.Function1 r20, defpackage.x23 r21) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq9.k(swx, long, kotlin.jvm.functions.Function1, x23):java.lang.Object");
    }

    public static final boolean l(msq msqVar, long j) {
        Object obj;
        List list = msqVar.a;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (uq50.D(((ssq) obj).a, j)) {
                break;
            }
            i++;
        }
        ssq ssqVar = (ssq) obj;
        if (ssqVar != null && ssqVar.d) {
            z = true;
        }
        return true ^ z;
    }

    public static final float m(zj20 zj20Var, int i) {
        return i == 2 ? zj20Var.g() * a : zj20Var.g();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x041a -> B:92:0x03c8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:160:0x05a9 -> B:161:0x05b1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:167:0x05ca -> B:86:0x03a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:175:0x062c -> B:177:0x062f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0239 -> B:31:0x023a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x02cf -> B:31:0x023a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0329 -> B:78:0x0390). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x037c -> B:75:0x0385). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 17921. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final java.lang.Object n(defpackage.swx r26, defpackage.ssq r27, defpackage.ga9 r28, defpackage.zt1 r29, kotlin.jvm.functions.Function2 r30, kotlin.jvm.functions.Function0 r31, defpackage.qk r32, defpackage.x23 r33) {
        /*
            Method dump skipped, instruction units count: 1792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq9.n(swx, ssq, ga9, zt1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, qk, x23):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX WARN: Code duplicated, block: B:28:0x009e A[LOOP:0: B:24:0x0088->B:28:0x009e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x00a8 A[EDGE_INSN: B:73:0x00a8->B:30:0x00a8 BREAK  A[LOOP:0: B:24:0x0088->B:28:0x009e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0076 -> B:23:0x007c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object o(defpackage.swx r17, long r18, kotlin.jvm.functions.Function1 r20, defpackage.x23 r21) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq9.o(swx, long, kotlin.jvm.functions.Function1, x23):java.lang.Object");
    }
}
