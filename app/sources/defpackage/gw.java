package defpackage;

import com.qazaqtour.qazaqtour.ui.settings.advanced.AdvancedSettingsFragment;
import com.qazaqtour.crop.recording.ui.CropRecordingActivity;
import com.qazaqtour.infra.map.area.download.AreaDownloadWorker;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gw extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gw(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x007b, code lost:
    
        if (r11.collect(r1, r10) == r2) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object b(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.k
            com.qazaqtour.crop.recording.ui.CropRecordingActivity r0 = (com.qazaqtour.crop.recording.ui.CropRecordingActivity) r0
            java.lang.Object r1 = r10.j
            to6 r1 = (defpackage.to6) r1
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r3 = r10.i
            r4 = 3
            r5 = 1
            r6 = 0
            r7 = 2
            if (r3 == 0) goto L2a
            if (r3 == r5) goto L26
            if (r3 == r7) goto L22
            if (r3 != r4) goto L1c
            defpackage.hzg.W(r11)
            goto L7e
        L1c:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r6
        L22:
            defpackage.hzg.W(r11)
            goto L60
        L26:
            defpackage.hzg.W(r11)
            goto L49
        L2a:
            defpackage.hzg.W(r11)
            int r11 = com.qazaqtour.crop.recording.ui.CropRecordingActivity.i
            uad r11 = r0.s()
            v9d r11 = r11.c
            e6x r11 = r11.a
            tr1 r3 = new tr1
            r8 = 19
            r3.<init>(r7, r6, r8)
            r10.j = r1
            r10.i = r5
            java.lang.Object r11 = defpackage.cn3.N(r11, r3, r10)
            if (r11 != r2) goto L49
            goto L7d
        L49:
            int r11 = com.qazaqtour.crop.recording.ui.CropRecordingActivity.i
            uad r11 = r0.s()
            r9d r11 = r11.d
            e6x r11 = r11.c
            long r8 = com.qazaqtour.crop.recording.ui.CropRecordingActivity.h
            r10.j = r6
            r10.i = r7
            java.lang.Object r11 = defpackage.aij.S(r11, r8, r1, r10)
            if (r11 != r2) goto L60
            goto L7d
        L60:
            int r11 = com.qazaqtour.crop.recording.ui.CropRecordingActivity.i
            g7 r11 = r0.f
            java.lang.Object r11 = r11.getValue()
            uy6 r11 = (defpackage.uy6) r11
            eh4 r11 = r11.m
            w8 r1 = new w8
            r3 = 22
            r1.<init>(r0, r3)
            r10.j = r6
            r10.i = r4
            java.lang.Object r10 = r11.collect(r1, r10)
            if (r10 != r2) goto L7e
        L7d:
            return r2
        L7e:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw.b(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001d, B:36:0x0073, B:30:0x005e, B:33:0x0067, B:14:0x002a, B:15:0x002e, B:28:0x0058, B:29:0x005d, B:23:0x0048, B:25:0x004f), top: B:40:0x0013 }] */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0070, code lost:
    
        if (defpackage.cn1.I(500, r12) == r2) goto L35;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0070 -> B:36:0x0073). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object e(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.k
            m47 r0 = (defpackage.m47) r0
            fqw r1 = r0.c
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r3 = r12.i
            r4 = 0
            r5 = 500(0x1f4, double:2.47E-321)
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 4
            r9 = 3
            r10 = 2
            r11 = 1
            if (r3 == 0) goto L36
            if (r3 == r11) goto L32
            if (r3 == r10) goto L2e
            if (r3 == r9) goto L2a
            if (r3 != r8) goto L23
            defpackage.hzg.W(r13)     // Catch: java.lang.Throwable -> L21
            goto L73
        L21:
            r12 = move-exception
            goto L77
        L23:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r12)
            r12 = 0
            return r12
        L2a:
            defpackage.hzg.W(r13)     // Catch: java.lang.Throwable -> L21
            goto L67
        L2e:
            defpackage.hzg.W(r13)     // Catch: java.lang.Throwable -> L21
            goto L58
        L32:
            defpackage.hzg.W(r13)
            goto L48
        L36:
            defpackage.hzg.W(r13)
            java.lang.Object r13 = r12.j
            m7h r13 = (defpackage.m7h) r13
            if (r13 == 0) goto L48
            r12.i = r11
            java.lang.Object r13 = defpackage.cn3.z(r13, r12)
            if (r13 != r2) goto L48
            goto L72
        L48:
            r1.h(r7)     // Catch: java.lang.Throwable -> L21
            boolean r13 = r0.a     // Catch: java.lang.Throwable -> L21
            if (r13 != 0) goto L5e
            r12.i = r10     // Catch: java.lang.Throwable -> L21
            vo6 r12 = defpackage.cn1.n(r12)     // Catch: java.lang.Throwable -> L21
            if (r12 != r2) goto L58
            goto L72
        L58:
            kotlin.KotlinNothingValueException r12 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L21
            r12.<init>()     // Catch: java.lang.Throwable -> L21
            throw r12     // Catch: java.lang.Throwable -> L21
        L5e:
            r12.i = r9     // Catch: java.lang.Throwable -> L21
            java.lang.Object r13 = defpackage.cn1.I(r5, r12)     // Catch: java.lang.Throwable -> L21
            if (r13 != r2) goto L67
            goto L72
        L67:
            r1.h(r4)     // Catch: java.lang.Throwable -> L21
            r12.i = r8     // Catch: java.lang.Throwable -> L21
            java.lang.Object r13 = defpackage.cn1.I(r5, r12)     // Catch: java.lang.Throwable -> L21
            if (r13 != r2) goto L73
        L72:
            return r2
        L73:
            r1.h(r7)     // Catch: java.lang.Throwable -> L21
            goto L5e
        L77:
            r1.h(r4)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw.e(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r0.d.o((defpackage.sne) r8, r7) == r1) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object f(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.j
            ka7 r0 = (defpackage.ka7) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r7.i
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L26
            if (r2 == r5) goto L22
            if (r2 == r4) goto L1e
            if (r2 != r3) goto L17
            defpackage.hzg.W(r8)
            goto L51
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            r7 = 0
            return r7
        L1e:
            defpackage.hzg.W(r8)
            goto L44
        L22:
            defpackage.hzg.W(r8)
            goto L3a
        L26:
            defpackage.hzg.W(r8)
            dgn r8 = r0.x
            h40 r2 = r0.H
            java.lang.Object r6 = r7.k
            java.lang.String r6 = (java.lang.String) r6
            r7.i = r5
            java.lang.Object r8 = r8.u(r2, r6, r7)
            if (r8 != r1) goto L3a
            goto L50
        L3a:
            r7.i = r4
            r8 = 0
            java.lang.Object r8 = r0.D6(r8, r7)
            if (r8 != r1) goto L44
            goto L50
        L44:
            sne r8 = (defpackage.sne) r8
            r7.i = r3
            xs4 r0 = r0.d
            java.lang.Object r7 = r0.o(r8, r7)
            if (r7 != r1) goto L51
        L50:
            return r1
        L51:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw.f(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:49:0x010a A[PHI: r2 r11
  0x010a: PHI (r2v21 tee) = (r2v19 tee), (r2v26 tee) binds: [B:47:0x0107, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x010a: PHI (r11v16 java.lang.Object) = (r11v10 java.lang.Object), (r11v0 java.lang.Object) binds: [B:47:0x0107, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0112  */
    /* JADX WARN: Code duplicated, block: B:56:0x0128  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009b, code lost:
    
        if ((r10 instanceof defpackage.vr20) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011a, code lost:
    
        if (r1.k(r2, r10) == r3) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object g(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw.g(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        if (r0.o7(r13, 420.0f) == r2) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object h(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.j
            yq7 r0 = (defpackage.yq7) r0
            java.lang.Object r1 = r12.k
            qv20 r1 = (defpackage.qv20) r1
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r3 = r12.i
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L23
            if (r3 == r5) goto L1f
            if (r3 != r4) goto L18
            defpackage.hzg.W(r13)
            goto L6b
        L18:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r12)
            r12 = 0
            return r12
        L1f:
            defpackage.hzg.W(r13)
            goto L51
        L23:
            defpackage.hzg.W(r13)
            tfg r13 = r1.a
            d50 r9 = r1.c
            r12.i = r5
            jv20 r3 = r0.f
            e6x r3 = r3.d
        L30:
            java.lang.Object r5 = r3.getValue()
            r6 = r5
            qv20 r6 = (defpackage.qv20) r6
            r7 = r13
            java.util.Collection r7 = (java.util.Collection) r7
            tfg r7 = defpackage.isg.c0(r7)
            r10 = 0
            r11 = 10
            r8 = 0
            qv20 r6 = defpackage.qv20.a(r6, r7, r8, r9, r10, r11)
            boolean r5 = r3.k(r5, r6)
            if (r5 == 0) goto L30
            kotlin.Unit r13 = kotlin.Unit.a
            if (r13 != r2) goto L51
            goto L6a
        L51:
            it20 r13 = r1.h
            if (r13 != 0) goto L58
            r0.z7()
        L58:
            it20 r13 = r1.h
            if (r13 == 0) goto L6b
            vie r13 = r13.b
            if (r13 == 0) goto L6b
            r12.i = r4
            r12 = 1137836032(0x43d20000, float:420.0)
            kotlin.Unit r12 = r0.o7(r13, r12)
            if (r12 != r2) goto L6b
        L6a:
            return r2
        L6b:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw.h(java.lang.Object):java.lang.Object");
    }

    private final Object j(Object obj) throws Throwable {
        j1l j1lVar = (j1l) this.k;
        ca8 ca8Var = (ca8) this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.i;
        Continuation continuation = null;
        if (b == 0) {
            hzg.W(obj);
            s5x s5xVarE = ca8Var.h.e();
            if (s5xVarE instanceof a68) {
                Function2 function2 = j1lVar.a;
                CoroutineContext coroutineContext = j1lVar.d;
                this.i = (byte) 1;
                Object objB = ca8Var.c().b(new u25(ca8Var, coroutineContext, function2, continuation, (byte) 2), this);
                if (objB != vo6Var) {
                    return objB;
                }
            } else {
                if (!(s5xVarE instanceof g0s) && !(s5xVarE instanceof ga10)) {
                    if (s5xVarE instanceof r1d) {
                        throw ((r1d) s5xVarE).b;
                    }
                    if (s5xVarE instanceof k4n) {
                        k530.f("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    k530.a();
                    return null;
                }
                if (s5xVarE != j1lVar.c) {
                    throw ((g0s) s5xVarE).b;
                }
                this.i = (byte) 2;
                if (ca8Var.f(this) != vo6Var) {
                }
            }
        }
        if (b == 1) {
            hzg.W(obj);
            return obj;
        }
        if (b != 2) {
            if (b == 3) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        Function2 function3 = j1lVar.a;
        CoroutineContext coroutineContext2 = j1lVar.d;
        this.i = (byte) 3;
        Object objB2 = ca8Var.c().b(new u25(ca8Var, coroutineContext2, function3, continuation, (byte) 2), this);
        return objB2 == vo6Var ? vo6Var : objB2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
    
        if (((defpackage.hb1) r5).f(r1, r12) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        if (defpackage.hb1.b((defpackage.hb1) r5, r7, r8, null, r12, 12) == r0) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object k(java.lang.Object r13) {
        /*
            r12 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r12.i
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1b
            if (r1 == r4) goto L17
            if (r1 != r3) goto L11
            defpackage.hzg.W(r13)
            goto L6b
        L11:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r12)
            return r2
        L17:
            defpackage.hzg.W(r13)
            goto L3e
        L1b:
            defpackage.hzg.W(r13)
            java.lang.Object r13 = r12.j
            bt9 r13 = (defpackage.bt9) r13
            if (r13 == 0) goto L6e
            boolean r1 = r13 instanceof defpackage.zs9
            java.lang.Object r5 = r12.k
            if (r1 == 0) goto L41
            hb1 r5 = (defpackage.hb1) r5
            zs9 r13 = (defpackage.zs9) r13
            float r13 = r13.b
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r13)
            r12.i = r4
            java.lang.Object r12 = r5.f(r1, r12)
            if (r12 != r0) goto L3e
            goto L6a
        L3e:
            kotlin.Unit r12 = kotlin.Unit.a
            goto L6b
        L41:
            boolean r1 = r13 instanceof defpackage.ys9
            if (r1 == 0) goto L46
            goto L4a
        L46:
            boolean r1 = r13 instanceof defpackage.at9
            if (r1 == 0) goto L6e
        L4a:
            r6 = r5
            hb1 r6 = (defpackage.hb1) r6
            float r13 = defpackage.p510.b0(r13)
            java.lang.Float r7 = new java.lang.Float
            r7.<init>(r13)
            r13 = 0
            r1 = 6
            r4 = 250(0xfa, float:3.5E-43)
            j210 r8 = defpackage.uq50.o0(r4, r13, r2, r1)
            r12.i = r3
            r9 = 0
            r11 = 12
            r10 = r12
            java.lang.Object r12 = defpackage.hb1.b(r6, r7, r8, r9, r10, r11)
            if (r12 != r0) goto L6b
        L6a:
            return r0
        L6b:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        L6e:
            defpackage.k530.a()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw.k(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x003f -> B:11:0x001f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object l(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.j
            add r0 = (defpackage.add) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r7.i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L1c
            if (r2 == r4) goto L18
            if (r2 != r3) goto L11
            goto L1c
        L11:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            r7 = 0
            return r7
        L18:
            defpackage.hzg.W(r8)
            goto L2c
        L1c:
            defpackage.hzg.W(r8)
        L1f:
            r7.j = r0
            r7.i = r4
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r8 = defpackage.cn1.I(r5, r7)
            if (r8 != r1) goto L2c
            goto L41
        L2c:
            java.lang.Object r8 = r7.k
            nf8 r8 = (defpackage.nf8) r8
            float r8 = r8.c
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r8)
            r7.j = r0
            r7.i = r3
            java.lang.Object r8 = r0.emit(r2, r7)
            if (r8 != r1) goto L1f
        L41:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw.l(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c A[Catch: Exception -> 0x0019, CancellationException -> 0x00ae, TRY_ENTER, TryCatch #2 {CancellationException -> 0x00ae, Exception -> 0x0019, blocks: (B:7:0x0015, B:32:0x007c, B:34:0x0080, B:19:0x003c, B:21:0x0046, B:24:0x0056, B:26:0x005a, B:28:0x0062, B:29:0x0066, B:35:0x0084, B:37:0x008a, B:39:0x0092, B:14:0x0026), top: B:46:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0046 A[Catch: Exception -> 0x0019, CancellationException -> 0x00ae, TryCatch #2 {CancellationException -> 0x00ae, Exception -> 0x0019, blocks: (B:7:0x0015, B:32:0x007c, B:34:0x0080, B:19:0x003c, B:21:0x0046, B:24:0x0056, B:26:0x005a, B:28:0x0062, B:29:0x0066, B:35:0x0084, B:37:0x008a, B:39:0x0092, B:14:0x0026), top: B:46:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0055  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056 A[Catch: Exception -> 0x0019, CancellationException -> 0x00ae, PHI: r2 r10
  0x0056: PHI (r2v2 ??) = (r2v18 ??), (r2v19 ??) binds: [B:22:0x0053, B:14:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x0056: PHI (r10v4 java.lang.Object) = (r10v12 java.lang.Object), (r10v21 java.lang.Object) binds: [B:22:0x0053, B:14:0x0026] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x00ae, Exception -> 0x0019, blocks: (B:7:0x0015, B:32:0x007c, B:34:0x0080, B:19:0x003c, B:21:0x0046, B:24:0x0056, B:26:0x005a, B:28:0x0062, B:29:0x0066, B:35:0x0084, B:37:0x008a, B:39:0x0092, B:14:0x0026), top: B:46:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[Catch: Exception -> 0x0019, CancellationException -> 0x00ae, TryCatch #2 {CancellationException -> 0x00ae, Exception -> 0x0019, blocks: (B:7:0x0015, B:32:0x007c, B:34:0x0080, B:19:0x003c, B:21:0x0046, B:24:0x0056, B:26:0x005a, B:28:0x0062, B:29:0x0066, B:35:0x0084, B:37:0x008a, B:39:0x0092, B:14:0x0026), top: B:46:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0062 A[Catch: Exception -> 0x0019, CancellationException -> 0x00ae, TryCatch #2 {CancellationException -> 0x00ae, Exception -> 0x0019, blocks: (B:7:0x0015, B:32:0x007c, B:34:0x0080, B:19:0x003c, B:21:0x0046, B:24:0x0056, B:26:0x005a, B:28:0x0062, B:29:0x0066, B:35:0x0084, B:37:0x008a, B:39:0x0092, B:14:0x0026), top: B:46:0x000b }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, to6] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0060 -> B:17:0x0036). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0062 -> B:17:0x0036). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0079 -> B:32:0x007c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object m(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.k
            fc9 r0 = (defpackage.fc9) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r9.i
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L2e
            if (r2 == r5) goto L22
            if (r2 != r4) goto L1c
            java.lang.Object r2 = r9.j
            to6 r2 = (defpackage.to6) r2
            defpackage.hzg.W(r10)     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            goto L7c
        L19:
            r10 = move-exception
            goto L96
        L1c:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r3
        L22:
            java.lang.Object r2 = r9.j
            to6 r2 = (defpackage.to6) r2
            defpackage.hzg.W(r10)     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            sh4 r10 = (defpackage.sh4) r10     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            java.lang.Object r10 = r10.a     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            goto L56
        L2e:
            defpackage.hzg.W(r10)
            java.lang.Object r10 = r9.j
            to6 r10 = (defpackage.to6) r10
            r2 = r10
        L36:
            boolean r10 = defpackage.al6.t0(r2)
            if (r10 == 0) goto Lb0
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            java.lang.Long r10 = r0.g(r6)     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            if (r10 != 0) goto L66
            sm3 r10 = r0.r     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            r9.j = r2     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            r9.i = r5     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            r10.getClass()     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            java.lang.Object r10 = defpackage.sm3.C(r10, r9)     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            if (r10 != r1) goto L56
            goto L7b
        L56:
            boolean r6 = r10 instanceof defpackage.qh4     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            if (r6 != 0) goto Lb0
            java.lang.Object r10 = defpackage.sh4.b(r10)     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            cc9 r10 = (defpackage.cc9) r10     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            if (r10 == 0) goto L36
            r0.e(r10)     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            goto L36
        L66:
            long r6 = r10.longValue()     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            jn5 r10 = new jn5     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            r8 = 11
            r10.<init>(r0, r3, r8)     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            r9.j = r2     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            r9.i = r4     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            java.lang.Object r10 = defpackage.isi.Z(r6, r10, r9)     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            if (r10 != r1) goto L7c
        L7b:
            return r1
        L7c:
            sh4 r10 = (defpackage.sh4) r10     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            if (r10 != 0) goto L84
            r0.d()     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            goto L36
        L84:
            java.lang.Object r10 = r10.a     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            boolean r6 = r10 instanceof defpackage.qh4     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            if (r6 != 0) goto Lb0
            java.lang.Object r10 = defpackage.sh4.b(r10)     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            cc9 r10 = (defpackage.cc9) r10     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            if (r10 == 0) goto L36
            r0.e(r10)     // Catch: java.lang.Exception -> L19 java.util.concurrent.CancellationException -> Lae
            goto L36
        L96:
            zgj r6 = r0.c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "DiagnosticsClient: Error in actor loop: "
            r7.<init>(r8)
            java.lang.String r10 = r10.getMessage()
            r7.append(r10)
            java.lang.String r10 = r7.toString()
            r6.error(r10)
            goto L36
        Lae:
            r9 = move-exception
            throw r9
        Lb0:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw.m(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:14:0x002a A[PHI: r5
  0x002a: PHI (r5v5 java.lang.Object) = (r5v4 java.lang.Object), (r5v0 java.lang.Object) binds: [B:12:0x0027, B:9:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x003a -> B:11:0x001b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object o(java.lang.Object r5) {
        /*
            r4 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r4.i
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L18
            if (r1 == r3) goto L14
            if (r1 != r2) goto Ld
            goto L18
        Ld:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r4)
            r4 = 0
            return r4
        L14:
            defpackage.hzg.W(r5)
            goto L2a
        L18:
            defpackage.hzg.W(r5)
        L1b:
            java.lang.Object r5 = r4.j
            xp9 r5 = (defpackage.xp9) r5
            sm3 r5 = r5.f
            r4.i = r3
            java.lang.Object r5 = r5.receive(r4)
            if (r5 != r0) goto L2a
            goto L3c
        L2a:
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            java.lang.Object r1 = r4.k
            e1i r1 = (defpackage.e1i) r1
            r4.i = r2
            java.lang.Object r5 = defpackage.thj.P(r1, r5, r4)
            if (r5 != r0) goto L1b
        L3c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0068, code lost:
    
        if (r10 == r4) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object p(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.k
            isp r0 = (defpackage.isp) r0
            java.lang.String r1 = r0.a
            java.lang.Object r2 = r10.j
            v4b r2 = (defpackage.v4b) r2
            osp r3 = r2.f
            vo6 r4 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r5 = r10.i
            r6 = 0
            r7 = 2
            r8 = 1
            if (r5 == 0) goto L2b
            if (r5 == r8) goto L23
            if (r5 != r7) goto L1d
            defpackage.hzg.W(r11)
            goto L6b
        L1d:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r6
        L23:
            defpackage.hzg.W(r11)
            gct r11 = (defpackage.gct) r11
            java.lang.Object r11 = r11.b
            goto L37
        L2b:
            defpackage.hzg.W(r11)
            r10.i = r8
            java.lang.Object r11 = r3.b(r0, r10)
            if (r11 != r4) goto L37
            goto L6a
        L37:
            ycd r11 = r3.e(r1)
            ycd r1 = r3.f(r1)
            fd r3 = new fd
            r5 = 3
            r9 = 11
            r3.<init>(r5, r6, r9)
            z8 r5 = new z8
            r9 = 28
            r5.<init>(r2, r0, r9)
            r10.i = r7
            ycd[] r0 = new defpackage.ycd[r7]
            r2 = 0
            r0[r2] = r11
            r0[r8] = r1
            va6 r11 = defpackage.va6.e
            ted r1 = new ted
            r2 = 4
            r1.<init>(r3, r6, r2)
            java.lang.Object r10 = defpackage.ln1.H(r5, r1, r10, r11, r0)
            if (r10 != r4) goto L66
            goto L68
        L66:
            kotlin.Unit r10 = kotlin.Unit.a
        L68:
            if (r10 != r4) goto L6b
        L6a:
            return r4
        L6b:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw.p(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0097  */
    /* JADX WARN: Code duplicated, block: B:33:0x009a  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a2, code lost:
    
        if (r10 == r3) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object q(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw.q(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new gw((AdvancedSettingsFragment) obj2, continuation, (byte) 0);
            case 1:
                return new gw((i60) this.j, (m6t) obj2, continuation, (byte) 1);
            case 2:
                gw gwVar = new gw((va0) obj2, continuation, (byte) 2);
                gwVar.j = obj;
                return gwVar;
            case 3:
                return new gw((q11) this.j, (bq9) obj2, continuation, (byte) 3);
            case 4:
                return new gw((t61) this.j, (lng) obj2, continuation, (byte) 4);
            case 5:
                return new gw((ky1) obj2, continuation, (byte) 5);
            case 6:
                return new gw((AreaDownloadWorker) obj2, continuation, (byte) 6);
            case 7:
                return new gw((xf2) obj2, continuation, (byte) 7);
            case 8:
                return new gw((yrj) this.j, (e23) obj2, continuation, (byte) 8);
            case 9:
                return new gw((v23) obj2, continuation, (byte) 9);
            case 10:
                return new gw((b53) this.j, (y2e) obj2, continuation, (byte) 10);
            case 11:
                gw gwVar2 = new gw((hc3) obj2, continuation, (byte) 11);
                gwVar2.j = obj;
                return gwVar2;
            case 12:
                gw gwVar3 = new gw((vc3) obj2, continuation, (byte) 12);
                gwVar3.j = obj;
                return gwVar3;
            case 13:
                return new gw((pl40) obj2, continuation, HttpConstants.CR);
            case 14:
                gw gwVar4 = new gw((lg4) obj2, continuation, (byte) 14);
                gwVar4.j = obj;
                return gwVar4;
            case 15:
                return new gw((m45) this.j, (r1p) obj2, continuation, (byte) 15);
            case 16:
                gw gwVar5 = new gw((CropRecordingActivity) obj2, continuation, (byte) 16);
                gwVar5.j = obj;
                return gwVar5;
            case 17:
                return new gw((m7h) this.j, (m47) obj2, continuation, (byte) 17);
            case 18:
                return new gw((ka7) this.j, (String) obj2, continuation, (byte) 18);
            case 19:
                return new gw((yq7) obj2, continuation, (byte) 19);
            case 20:
                return new gw((yq7) this.j, (qv20) obj2, continuation, (byte) 20);
            case 21:
                return new gw((ca8) this.j, (j1l) obj2, continuation, (byte) 21);
            case 22:
                return new gw((bt9) this.j, (hb1) obj2, continuation, (byte) 22);
            case 23:
                gw gwVar6 = new gw((nf8) obj2, continuation, (byte) 23);
                gwVar6.j = obj;
                return gwVar6;
            case 24:
                gw gwVar7 = new gw((fc9) obj2, continuation, (byte) 24);
                gwVar7.j = obj;
                return gwVar7;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new gw((xp9) this.j, (e1i) obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new gw((v4b) this.j, (isp) obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new gw((qkb) obj2, continuation, (byte) 27);
            default:
                return new gw((q3c) this.j, (String) obj2, continuation, (byte) 28);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((gw) create((cqp) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((gw) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((gw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0219  */
    /* JADX WARN: Code duplicated, block: B:117:0x0234  */
    /* JADX WARN: Code duplicated, block: B:131:0x029f  */
    /* JADX WARN: Code duplicated, block: B:136:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:137:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:325:0x0678  */
    /* JADX WARN: Code duplicated, block: B:327:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:329:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:332:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:336:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:339:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:340:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:342:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:343:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:396:0x0843  */
    /* JADX WARN: Code duplicated, block: B:526:0x0aa9  */
    /* JADX WARN: Code duplicated, block: B:529:0x0ab5 A[LOOP:2: B:527:0x0aaf->B:529:0x0ab5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:530:0x0ac0  */
    /* JADX WARN: Code duplicated, block: B:533:0x0acc A[LOOP:3: B:531:0x0ac6->B:533:0x0acc, LOOP_END] */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x035a, code lost:
    
        if (r0 == r1) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x037f, code lost:
    
        if (r0 == r1) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
    
        if (defpackage.ln1.K0(r2, r3, r30) == r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0443, code lost:
    
        if (r6.a(r2, r30) == r1) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x04cc, code lost:
    
        if (defpackage.hb1.b(r0, r1, r2, null, r30, 12) == r10) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0564, code lost:
    
        if (r1 == r0) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x05b5, code lost:
    
        if (r0 == r6) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x05cc, code lost:
    
        if (r0 == r6) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x079b, code lost:
    
        if (r0 == r6) goto L372;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x0845, code lost:
    
        if (r0 == r1) goto L398;
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x08a3, code lost:
    
        if (defpackage.m4w.m((defpackage.m4w) r1, r2, r30) == r0) goto L418;
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x0956, code lost:
    
        if (r1 == r0) goto L465;
     */
    /* JADX WARN: Code restructure failed: missing block: B:494:0x0a16, code lost:
    
        if (r2.execute((defpackage.v92) r1, r5, r3, r6, r5, r30) == r7) goto L495;
     */
    /* JADX WARN: Code restructure failed: missing block: B:575:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0194, code lost:
    
        if (r0.emit(r2, r30) == r1) goto L88;
     */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v4, types: [android.graphics.Bitmap, android.net.Uri] */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gw(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }
}
