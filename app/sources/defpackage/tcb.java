package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tcb implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tcb(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
    /* JADX WARN: Code duplicated, block: B:22:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x008a -> B:23:0x008b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object d(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof defpackage.qki
            if (r0 == 0) goto L13
            r0 = r12
            qki r0 = (defpackage.qki) r0
            int r1 = r0.i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.i = r1
            goto L18
        L13:
            qki r0 = new qki
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.i
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L42
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2c
            defpackage.hzg.W(r12)
            goto Lab
        L2c:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r5
        L32:
            java.util.Collection r11 = r0.n
            java.util.Collection r11 = (java.util.Collection) r11
            java.util.Iterator r2 = r0.m
            java.util.Collection r6 = r0.l
            java.util.Collection r6 = (java.util.Collection) r6
            add r7 = r0.j
            defpackage.hzg.W(r12)
            goto L8b
        L42:
            defpackage.hzg.W(r12)
            java.lang.Object r12 = r10.c
            add r12 = (defpackage.add) r12
            java.util.List r11 = (java.util.List) r11
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r2 = new java.util.ArrayList
            r6 = 10
            int r6 = defpackage.jz4.q(r6, r11)
            r2.<init>(r6)
            java.util.Iterator r11 = r11.iterator()
            r7 = r2
            r2 = r11
            r11 = r7
            r7 = r12
        L60:
            boolean r12 = r2.hasNext()
            if (r12 == 0) goto L92
            java.lang.Object r12 = r2.next()
            t60 r12 = (defpackage.t60) r12
            java.lang.Object r6 = r10.d
            tki r6 = (defpackage.tki) r6
            skd r6 = r6.d
            y60 r12 = r12.f
            long r8 = r12.b
            r0.j = r7
            r12 = r11
            java.util.Collection r12 = (java.util.Collection) r12
            r0.l = r12
            r0.m = r2
            r0.n = r12
            r0.i = r4
            java.lang.Object r12 = r6.q(r8, r0)
            if (r12 != r1) goto L8a
            goto Laa
        L8a:
            r6 = r11
        L8b:
            b40 r12 = (defpackage.b40) r12
            r11.add(r12)
            r11 = r6
            goto L60
        L92:
            java.util.List r11 = (java.util.List) r11
            java.util.Collection r11 = (java.util.Collection) r11
            tfg r10 = defpackage.isg.c0(r11)
            r0.j = r5
            r0.l = r5
            r0.m = r5
            r0.n = r5
            r0.i = r3
            java.lang.Object r10 = r7.emit(r10, r0)
            if (r10 != r1) goto Lab
        Laa:
            return r1
        Lab:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tcb.d(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object e(Object obj, Continuation continuation) {
        hxi hxiVar;
        if (continuation instanceof hxi) {
            hxiVar = (hxi) continuation;
            int i = hxiVar.i;
            if ((i & Level.ALL_INT) != 0) {
                hxiVar.i = i - Level.ALL_INT;
            } else {
                hxiVar = new hxi(this, continuation);
            }
        } else {
            hxiVar = new hxi(this, continuation);
        }
        Object obj2 = hxiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hxiVar.i;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            jri jriVar = (jri) obj;
            kxi kxiVar = (kxi) this.d;
            if (jriVar != null) {
                tfj.b(kxiVar.k, "LiveShareUpdater", "setCurrentLiveShare -  " + jriVar, null, 12);
                kxiVar.l = jriVar;
            } else {
                kxiVar.l = null;
                kxiVar.h.a();
                fxi fxiVar = kxiVar.m;
                fxiVar.d = 0;
                fxiVar.a = 0L;
                fxiVar.b = 0;
            }
            hxiVar.i = 1;
            if (addVar.emit(jriVar, hxiVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        if (r8.emit(r10, r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object f(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.j1j
            if (r0 == 0) goto L13
            r0 = r10
            j1j r0 = (defpackage.j1j) r0
            int r1 = r0.i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.i = r1
            goto L18
        L13:
            j1j r0 = new j1j
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.i
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L37
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r10)
            goto L68
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r5
        L31:
            add r8 = r0.j
            defpackage.hzg.W(r10)
            goto L5d
        L37:
            defpackage.hzg.W(r10)
            java.lang.Object r10 = r8.c
            add r10 = (defpackage.add) r10
            wq10 r9 = (defpackage.wq10) r9
            java.lang.Object r8 = r8.d
            vge r8 = (defpackage.vge) r8
            r0.j = r10
            r0.i = r4
            java.lang.Object r2 = r8.d
            io6 r2 = (defpackage.io6) r2
            fu r4 = new fu
            r6 = 11
            r4.<init>(r9, r8, r5, r6)
            java.lang.Object r8 = defpackage.ln1.K0(r2, r4, r0)
            if (r8 != r1) goto L5a
            goto L67
        L5a:
            r7 = r10
            r10 = r8
            r8 = r7
        L5d:
            r0.j = r5
            r0.i = r3
            java.lang.Object r8 = r8.emit(r10, r0)
            if (r8 != r1) goto L68
        L67:
            return r1
        L68:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tcb.f(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object g(Object obj, Continuation continuation) {
        r4j r4jVar;
        if (continuation instanceof r4j) {
            r4jVar = (r4j) continuation;
            int i = r4jVar.i;
            if ((i & Level.ALL_INT) != 0) {
                r4jVar.i = i - Level.ALL_INT;
            } else {
                r4jVar = new r4j(this, continuation);
            }
        } else {
            r4jVar = new r4j(this, continuation);
        }
        Object obj2 = r4jVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = r4jVar.i;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            qyi kyiVar = (qyi) obj;
            ((kvf) this.d).getClass();
            if (kyiVar instanceof kyi) {
                Iterable iterable = (Iterable) ((kyi) kyiVar).a;
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : iterable) {
                    y3v y3vVar = (y3v) obj3;
                    if ((y3vVar instanceof s3v) || (y3vVar instanceof t3v)) {
                        arrayList.add(obj3);
                    }
                }
                kyiVar = new kyi(arrayList);
            }
            r4jVar.i = 1;
            if (addVar.emit(kyiVar, r4jVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object h(Object obj, Continuation continuation) {
        bxj bxjVar;
        if (continuation instanceof bxj) {
            bxjVar = (bxj) continuation;
            int i = bxjVar.i;
            if ((i & Level.ALL_INT) != 0) {
                bxjVar.i = i - Level.ALL_INT;
            } else {
                bxjVar = new bxj(this, continuation);
            }
        } else {
            bxjVar = new bxj(this, continuation);
        }
        Object obj2 = bxjVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bxjVar.i;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            gxj gxjVar = (gxj) this.d;
            dgh[] dghVarArr = gxj.M1;
            Boolean boolValueOf = Boolean.valueOf(gxjVar.P6((jrj) obj));
            bxjVar.i = 1;
            if (addVar.emit(boolValueOf, bxjVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0089, code lost:
    
        if (r8.emit(r10, r1) == r2) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object i(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.d
            g4k r0 = (defpackage.g4k) r0
            boolean r1 = r10 instanceof defpackage.x3k
            if (r1 == 0) goto L17
            r1 = r10
            x3k r1 = (defpackage.x3k) r1
            int r2 = r1.i
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.i = r2
            goto L1c
        L17:
            x3k r1 = new x3k
            r1.<init>(r8, r10)
        L1c:
            java.lang.Object r10 = r1.h
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            int r3 = r1.i
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L3b
            if (r3 == r5) goto L35
            if (r3 != r4) goto L2f
            defpackage.hzg.W(r10)
            goto L8c
        L2f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r6
        L35:
            add r8 = r1.j
            defpackage.hzg.W(r10)
            goto L54
        L3b:
            defpackage.hzg.W(r10)
            java.lang.Object r8 = r8.c
            add r8 = (defpackage.add) r8
            java.util.List r9 = (java.util.List) r9
            ume r10 = r0.r
            r9.getClass()
            r1.j = r8
            r1.i = r5
            java.lang.Object r10 = r10.a(r9, r1)
            if (r10 != r2) goto L54
            goto L8b
        L54:
            o43 r10 = (defpackage.o43) r10
            java.util.ArrayList r9 = r10.a
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r9 = r9.iterator()
        L61:
            boolean r3 = r9.hasNext()
            if (r3 == 0) goto L81
            java.lang.Object r3 = r9.next()
            r5 = r3
            p43 r5 = (defpackage.p43) r5
            com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs r7 = r0.d
            boolean r7 = r7.b
            if (r7 == 0) goto L7d
            y50 r5 = r5.a
            boolean r5 = r5.isDownloadable()
            if (r5 != 0) goto L7d
            goto L61
        L7d:
            r10.add(r3)
            goto L61
        L81:
            r1.j = r6
            r1.i = r4
            java.lang.Object r8 = r8.emit(r10, r1)
            if (r8 != r2) goto L8c
        L8b:
            return r2
        L8c:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tcb.i(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
    
        if (r1.emit(r10, r2) == r12) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(boolean r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.d
            dls r0 = (defpackage.dls) r0
            java.lang.Object r1 = r10.c
            add r1 = (defpackage.add) r1
            boolean r2 = r12 instanceof defpackage.nfb
            if (r2 == 0) goto L1b
            r2 = r12
            nfb r2 = (defpackage.nfb) r2
            int r3 = r2.k
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.k = r3
            goto L20
        L1b:
            nfb r2 = new nfb
            r2.<init>(r10, r12)
        L20:
            java.lang.Object r10 = r2.i
            vo6 r12 = defpackage.vo6.COROUTINE_SUSPENDED
            int r3 = r2.k
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L3f
            if (r3 == r5) goto L39
            if (r3 != r4) goto L32
            defpackage.hzg.W(r10)
            goto L70
        L32:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            r10 = 0
            return r10
        L39:
            long r11 = r2.h
            defpackage.hzg.W(r10)
            goto L56
        L3f:
            defpackage.hzg.W(r10)
            long r6 = java.lang.System.currentTimeMillis()
            if (r11 == 0) goto L59
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            r2.h = r6
            r2.k = r5
            java.lang.Object r10 = r1.emit(r10, r2)
            if (r10 != r12) goto L55
            goto L6f
        L55:
            r11 = r6
        L56:
            r0.b = r11
            goto L73
        L59:
            long r10 = r0.b
            long r10 = r6 - r10
            r8 = 250(0xfa, double:1.235E-321)
            int r10 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r10 <= 0) goto L73
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            r2.h = r6
            r2.k = r4
            java.lang.Object r10 = r1.emit(r10, r2)
            if (r10 != r12) goto L70
        L6f:
            return r12
        L70:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        L73:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tcb.b(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0222  */
    /* JADX WARN: Code duplicated, block: B:144:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:162:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:180:0x035c  */
    /* JADX WARN: Code duplicated, block: B:206:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:228:0x0433  */
    /* JADX WARN: Code duplicated, block: B:244:0x048d A[PHI: r1 r4
  0x048d: PHI (r1v42 nsy) = (r1v41 nsy), (r1v43 nsy) binds: [B:237:0x0462, B:242:0x0483] A[DONT_GENERATE, DONT_INLINE]
  0x048d: PHI (r4v35 add) = (r4v34 add), (r4v37 add) binds: [B:237:0x0462, B:242:0x0483] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:255:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:277:0x051c  */
    /* JADX WARN: Code duplicated, block: B:296:0x0573  */
    /* JADX WARN: Code duplicated, block: B:318:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:344:0x065a  */
    /* JADX WARN: Code duplicated, block: B:362:0x069c  */
    /* JADX WARN: Code duplicated, block: B:382:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:510:0x0a09  */
    /* JADX WARN: Code duplicated, block: B:550:0x0b5c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0180  */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x03ab, code lost:
    
        if (r0.emit(r1, r3) == r2) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x047a, code lost:
    
        if (r0 == r2) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0498, code lost:
    
        if (r4.emit(r0, r3) == r2) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0502, code lost:
    
        if (r1.emit(r0, r3) == r2) goto L269;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r6v14, types: [y9a] */
    /* JADX WARN: Type inference failed for: r6v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v24, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v28, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v31, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v36, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v27 */
    @Override // defpackage.add
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r37, kotlin.coroutines.Continuation r38) {
        /*
            Method dump skipped, instruction units count: 3060
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tcb.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
