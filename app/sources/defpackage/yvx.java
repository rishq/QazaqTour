package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yvx {
    public final jzw a;
    public final tfj b;
    public final oil c;
    public boolean d;
    public final PriorityQueue e;

    public yvx(jzw jzwVar, tfj tfjVar) {
        tfjVar.getClass();
        this.a = jzwVar;
        this.b = tfjVar;
        this.c = uq50.f();
        this.e = new PriorityQueue(new f6o((byte) 5));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007f, code lost:
    
        if (c(r0) == r1) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.yk6 r12) throws java.lang.Throwable {
        /*
            r11 = this;
            boolean r0 = r12 instanceof defpackage.svx
            if (r0 == 0) goto L13
            r0 = r12
            svx r0 = (defpackage.svx) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            svx r0 = new svx
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L49
            if (r2 == r5) goto L42
            if (r2 == r4) goto L38
            if (r2 != r3) goto L32
            mil r11 = r0.h
            defpackage.hzg.W(r12)     // Catch: java.lang.Throwable -> L30
            goto L88
        L30:
            r12 = move-exception
            goto L8e
        L32:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r11)
            return r6
        L38:
            mil r2 = r0.h
            defpackage.hzg.W(r12)     // Catch: java.lang.Throwable -> L3f
            r12 = r2
            goto L75
        L3f:
            r12 = move-exception
            r11 = r2
            goto L8e
        L42:
            mil r2 = r0.h
            defpackage.hzg.W(r12)
            r12 = r2
            goto L59
        L49:
            defpackage.hzg.W(r12)
            oil r12 = r11.c
            r0.h = r12
            r0.k = r5
            java.lang.Object r2 = r12.a(r0)
            if (r2 != r1) goto L59
            goto L81
        L59:
            boolean r2 = r11.d     // Catch: java.lang.Throwable -> L82
            if (r2 != 0) goto L87
            tfj r2 = r11.b     // Catch: java.lang.Throwable -> L82
            java.lang.String r7 = "SurveyPlatform"
            java.lang.String r8 = "Initializing Sprig"
            r9 = 12
            defpackage.tfj.i(r2, r7, r8, r6, r9)     // Catch: java.lang.Throwable -> L82
            jzw r2 = r11.a     // Catch: java.lang.Throwable -> L82
            r0.h = r12     // Catch: java.lang.Throwable -> L82
            r0.k = r4     // Catch: java.lang.Throwable -> L82
            kotlin.Unit r2 = r2.a()     // Catch: java.lang.Throwable -> L82
            if (r2 != r1) goto L75
            goto L81
        L75:
            r11.d = r5     // Catch: java.lang.Throwable -> L82
            r0.h = r12     // Catch: java.lang.Throwable -> L82
            r0.k = r3     // Catch: java.lang.Throwable -> L82
            java.lang.Object r11 = r11.c(r0)     // Catch: java.lang.Throwable -> L82
            if (r11 != r1) goto L87
        L81:
            return r1
        L82:
            r11 = move-exception
            r10 = r12
            r12 = r11
            r11 = r10
            goto L8e
        L87:
            r11 = r12
        L88:
            kotlin.Unit r12 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L30
            r11.c(r6)
            return r12
        L8e:
            r11.c(r6)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yvx.a(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) throws Throwable {
        tvx tvxVar;
        mil milVar;
        yvx yvxVar;
        Throwable th;
        mil milVar2;
        Object objValueOf;
        if (yk6Var instanceof tvx) {
            tvxVar = (tvx) yk6Var;
            int i = tvxVar.l;
            if ((i & Level.ALL_INT) != 0) {
                tvxVar.l = i - Level.ALL_INT;
            } else {
                tvxVar = new tvx(this, yk6Var);
            }
        } else {
            tvxVar = new tvx(this, yk6Var);
        }
        Object obj = tvxVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tvxVar.l;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                tvxVar.h = this;
                milVar = this.c;
                tvxVar.i = milVar;
                tvxVar.l = 1;
                if (milVar.a(tvxVar) != vo6Var) {
                    yvxVar = this;
                }
                return vo6Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                milVar2 = tvxVar.i;
                try {
                    hzg.W(obj);
                    milVar = milVar2;
                    objValueOf = Unit.a;
                    milVar.c(null);
                    return objValueOf;
                } catch (Throwable th2) {
                    th = th2;
                    milVar2.c(null);
                    throw th;
                }
            }
            mil milVar3 = tvxVar.i;
            yvxVar = tvxVar.h;
            hzg.W(obj);
            milVar = milVar3;
            boolean z = yvxVar.d;
            tfj tfjVar = this.b;
            if (z) {
                tfj.i(tfjVar, "SurveyPlatform", "Running user info reset for Sprig", null, 12);
                jzw jzwVar = this.a;
                tvxVar.h = null;
                tvxVar.i = milVar;
                tvxVar.l = 2;
                if (jzwVar.b() != vo6Var) {
                    milVar2 = milVar;
                    milVar = milVar2;
                    objValueOf = Unit.a;
                }
                return vo6Var;
            }
            PriorityQueue priorityQueue = yvxVar.e;
            tfj.i(tfjVar, "SurveyPlatform", "Deferring user info reset action for Sprig", null, 12);
            objValueOf = Boolean.valueOf(priorityQueue.add(zvx.a));
            milVar.c(null);
            return objValueOf;
        } catch (Throwable th3) {
            mil milVar4 = milVar;
            th = th3;
            milVar2 = milVar4;
            milVar2.c(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003c  */
    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:35:0x009f  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003a -> B:38:0x00a4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00a1 -> B:38:0x00a4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:28:0x007a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(defpackage.yk6 r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof defpackage.uvx
            if (r0 == 0) goto L13
            r0 = r12
            uvx r0 = (defpackage.uvx) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            uvx r0 = new uvx
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            java.util.PriorityQueue r4 = r11.e
            r5 = 1
            if (r2 == 0) goto L31
            if (r2 != r5) goto L2b
            defpackage.hzg.W(r12)
            goto La4
        L2b:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r11)
            return r3
        L31:
            defpackage.hzg.W(r12)
        L34:
            java.lang.Object r12 = r4.poll()
            cwx r12 = (defpackage.cwx) r12
            if (r12 == 0) goto La4
            r0.j = r5
            int r2 = defpackage.yjx.A(r12)
            r6 = 12
            java.lang.String r7 = "SurveyPlatform"
            tfj r8 = r11.b
            jzw r9 = r11.a
            if (r2 == 0) goto L8b
            if (r2 == r5) goto L7a
            r9 = 2
            if (r2 != r9) goto L76
            awx r12 = (defpackage.awx) r12
            java.lang.String r2 = r12.b()
            java.lang.String r9 = "Running deferred track event "
            java.lang.String r10 = " action for Sprig"
            java.lang.String r2 = defpackage.d6e.B(r9, r2, r10)
            defpackage.tfj.i(r8, r7, r2, r3, r6)
            java.lang.String r2 = r12.b()
            java.util.Map r12 = r12.c()
            java.lang.Object r12 = r11.d(r2, r12, r0)
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            if (r12 != r2) goto L73
            goto La1
        L73:
            kotlin.Unit r12 = kotlin.Unit.a
            goto La1
        L76:
            defpackage.k530.a()
            return r3
        L7a:
            java.lang.String r12 = "Running deferred user info reset action for Sprig"
            defpackage.tfj.i(r8, r7, r12, r3, r6)
            kotlin.Unit r12 = r9.b()
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            if (r12 != r2) goto L88
            goto La1
        L88:
            kotlin.Unit r12 = kotlin.Unit.a
            goto La1
        L8b:
            java.lang.String r2 = "Running deferred user info update action for Sprig"
            defpackage.tfj.i(r8, r7, r2, r3, r6)
            bwx r12 = (defpackage.bwx) r12
            fwx r12 = r12.b()
            kotlin.Unit r12 = r9.c(r12)
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            if (r12 != r2) goto L9f
            goto La1
        L9f:
            kotlin.Unit r12 = kotlin.Unit.a
        La1:
            if (r12 != r1) goto La4
            return r1
        La4:
            java.lang.Object r12 = r4.peek()
            if (r12 != 0) goto L34
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yvx.c(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, Map map, yk6 yk6Var) {
        vvx vvxVar;
        Object fctVar;
        if (yk6Var instanceof vvx) {
            vvxVar = (vvx) yk6Var;
            int i = vvxVar.k;
            if ((i & Level.ALL_INT) != 0) {
                vvxVar.k = i - Level.ALL_INT;
            } else {
                vvxVar = new vvx(this, yk6Var);
            }
        } else {
            vvxVar = new vvx(this, yk6Var);
        }
        Object obj = vvxVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vvxVar.k;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                ect ectVar = gct.c;
                jzw jzwVar = this.a;
                vvxVar.h = str;
                vvxVar.k = 1;
                if (jzwVar.d(str, map) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = vvxVar.h;
                hzg.W(obj);
            }
            fctVar = Unit.a;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            tfj.i(this.b, "SurveyPlatform", d6e.B("Tracked event ", str, " for Sprig"), null, 12);
        } else {
            tfj.k(this.b, "SurveyPlatform", d6e.B("Failed to track event ", str, " for Sprig"), thB, null, null, 24);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(fwx fwxVar, yk6 yk6Var) throws Throwable {
        wvx wvxVar;
        yvx yvxVar;
        fwx fwxVar2;
        mil milVar;
        Throwable th;
        mil milVar2;
        Object objValueOf;
        if (yk6Var instanceof wvx) {
            wvxVar = (wvx) yk6Var;
            int i = wvxVar.m;
            if ((i & Level.ALL_INT) != 0) {
                wvxVar.m = i - Level.ALL_INT;
            } else {
                wvxVar = new wvx(this, yk6Var);
            }
        } else {
            wvxVar = new wvx(this, yk6Var);
        }
        Object obj = wvxVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wvxVar.m;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                wvxVar.h = fwxVar;
                wvxVar.i = this;
                oil oilVar = this.c;
                wvxVar.j = oilVar;
                wvxVar.m = 1;
                if (oilVar.a(wvxVar) != vo6Var) {
                    yvxVar = this;
                    fwxVar2 = fwxVar;
                    milVar = oilVar;
                }
                return vo6Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                milVar2 = wvxVar.j;
                try {
                    hzg.W(obj);
                    milVar = milVar2;
                    objValueOf = Unit.a;
                    milVar.c(null);
                    return objValueOf;
                } catch (Throwable th2) {
                    th = th2;
                    milVar2.c(null);
                    throw th;
                }
            }
            milVar = wvxVar.j;
            yvxVar = wvxVar.i;
            fwxVar2 = wvxVar.h;
            hzg.W(obj);
            boolean z = yvxVar.d;
            tfj tfjVar = this.b;
            if (z) {
                tfj.i(tfjVar, "SurveyPlatform", "Running user info update for Sprig", null, 12);
                jzw jzwVar = this.a;
                wvxVar.h = null;
                wvxVar.i = null;
                wvxVar.j = milVar;
                wvxVar.m = 2;
                if (jzwVar.c(fwxVar2) != vo6Var) {
                    milVar2 = milVar;
                    milVar = milVar2;
                    objValueOf = Unit.a;
                }
                return vo6Var;
            }
            PriorityQueue priorityQueue = yvxVar.e;
            tfj.i(tfjVar, "SurveyPlatform", "Deferring user info update action for Sprig", null, 12);
            objValueOf = Boolean.valueOf(priorityQueue.add(new bwx(fwxVar2)));
            milVar.c(null);
            return objValueOf;
        } catch (Throwable th3) {
            mil milVar3 = milVar;
            th = th3;
            milVar2 = milVar3;
            milVar2.c(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object f(String str, Map map, yk6 yk6Var) throws Throwable {
        xvx xvxVar;
        String str2;
        Map map2;
        mil milVar;
        yvx yvxVar;
        Throwable th;
        mil milVar2;
        Object objValueOf;
        if (yk6Var instanceof xvx) {
            xvxVar = (xvx) yk6Var;
            int i = xvxVar.n;
            if ((i & Level.ALL_INT) != 0) {
                xvxVar.n = i - Level.ALL_INT;
            } else {
                xvxVar = new xvx(this, yk6Var);
            }
        } else {
            xvxVar = new xvx(this, yk6Var);
        }
        Object obj = xvxVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xvxVar.n;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                xvxVar.h = str;
                xvxVar.i = map;
                xvxVar.j = this;
                oil oilVar = this.c;
                xvxVar.k = oilVar;
                xvxVar.n = 1;
                if (oilVar.a(xvxVar) != vo6Var) {
                    str2 = str;
                    map2 = map;
                    milVar = oilVar;
                    yvxVar = this;
                }
                return vo6Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                milVar2 = xvxVar.k;
                Map map3 = xvxVar.i;
                try {
                    hzg.W(obj);
                    milVar = milVar2;
                    objValueOf = Unit.a;
                    milVar.c(null);
                    return objValueOf;
                } catch (Throwable th2) {
                    th = th2;
                    milVar2.c(null);
                    throw th;
                }
            }
            milVar = xvxVar.k;
            yvxVar = xvxVar.j;
            map2 = xvxVar.i;
            str2 = xvxVar.h;
            hzg.W(obj);
            if (yvxVar.d) {
                xvxVar.h = null;
                xvxVar.i = null;
                xvxVar.j = null;
                xvxVar.k = milVar;
                xvxVar.n = 2;
                if (d(str2, map2, xvxVar) != vo6Var) {
                    milVar2 = milVar;
                    milVar = milVar2;
                    objValueOf = Unit.a;
                }
                return vo6Var;
            }
            PriorityQueue priorityQueue = yvxVar.e;
            tfj.i(this.b, "SurveyPlatform", "Deferring track event " + str2 + " action for Sprig", null, 12);
            objValueOf = Boolean.valueOf(priorityQueue.add(new awx(str2, map2)));
            milVar.c(null);
            return objValueOf;
        } catch (Throwable th3) {
            mil milVar3 = milVar;
            th = th3;
            milVar2 = milVar3;
            milVar2.c(null);
            throw th;
        }
    }
}
