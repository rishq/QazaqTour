package bo.p000app;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.support.BrazeLogger;
import defpackage.jk30;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.m7h;
import defpackage.pf8;
import defpackage.to6;
import defpackage.unh;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0014B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0014\u0010\u0019J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u001bJ\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0016\u0010\u0019J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u0014\u0010\u001eJ\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010 J\r\u0010!\u001a\u00020\u0013¢\u0006\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010$¨\u0006&"}, d2 = {"Lbo/app/f;", "Lbo/app/e2;", "Lcom/braze/configuration/BrazeConfigurationProvider;", "appConfigurationProvider", "Lbo/app/g2;", "internalIEventMessenger", "Lbo/app/m2;", "requestExecutor", "Lbo/app/r0;", "dispatchManager", "", "mockAllNetworkRequests", "<init>", "(Lcom/braze/configuration/BrazeConfigurationProvider;Lbo/app/g2;Lbo/app/m2;Lbo/app/r0;Z)V", "Lm7h;", "c", "()Lm7h;", "Lbo/app/z1;", "request", "", "a", "(Lbo/app/z1;)V", "b", "Lbo/app/w1;", "event", "(Lbo/app/w1;)V", "internalEventPublisher", "(Lbo/app/g2;Lbo/app/z1;)V", "Lbo/app/e5;", "sessionId", "(Lbo/app/e5;)V", "eventMessenger", "(Lbo/app/g2;)V", DateTokenConverter.CONVERTER_KEY, "()V", "Lbo/app/j0;", "()Lbo/app/j0;", "dataSyncRequest", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final class f implements e2 {
    public static final a i = new a(null);
    private static final String j = BrazeLogger.getBrazeLogTag((Class<?>) f.class);
    private final BrazeConfigurationProvider a;
    private final m2 b;
    private final r0 c;
    private final boolean d;
    private final ReentrantLock e;
    private final t0 f;
    private volatile boolean g;
    private volatile m7h h;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p0.b.values().length];
            iArr[p0.b.ADD_PENDING_BRAZE_EVENT.ordinal()] = 1;
            iArr[p0.b.ADD_BRAZE_EVENT.ordinal()] = 2;
            iArr[p0.b.FLUSH_PENDING_BRAZE_EVENTS.ordinal()] = 3;
            iArr[p0.b.ADD_REQUEST.ordinal()] = 4;
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {1, 6, 0})
    @pf8(c = "com.braze.dispatch.AutomaticDispatchDecorator$kickoffDispatchJob$1", f = "AutomaticDispatchDecorator.kt", l = {138}, m = "invokeSuspend")
    public static final class c extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        int b;
        private /* synthetic */ Object c;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
        public static final class a extends unh implements Function0<String> {
            final /* synthetic */ Exception b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Exception exc) {
                super(0);
                this.b = exc;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Automatic thread interrupted! This is usually the result of calling changeUser(). [" + this.b + ']';
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((c) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = f.this.new c(continuation);
            cVar.c = obj;
            return cVar;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0028 A[Catch: Exception -> 0x0011, TRY_ENTER, TryCatch #0 {Exception -> 0x0011, blocks: (B:6:0x000d, B:18:0x0039, B:15:0x0028), top: B:23:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:17:0x0038 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0036 -> B:18:0x0039). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.x23
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
                int r1 = r7.b
                r2 = 1
                if (r1 == 0) goto L1a
                if (r1 != r2) goto L13
                java.lang.Object r1 = r7.c
                to6 r1 = (defpackage.to6) r1
                defpackage.hzg.W(r8)     // Catch: java.lang.Exception -> L11
                goto L39
            L11:
                r8 = move-exception
                goto L41
            L13:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.k530.f(r7)
                r7 = 0
                return r7
            L1a:
                defpackage.hzg.W(r8)
                java.lang.Object r8 = r7.c
                to6 r8 = (defpackage.to6) r8
                r1 = r8
            L22:
                boolean r8 = defpackage.al6.t0(r1)
                if (r8 == 0) goto L52
                bo.app.f r8 = bo.p000app.f.this     // Catch: java.lang.Exception -> L11
                bo.app.r0 r8 = bo.p000app.f.a(r8)     // Catch: java.lang.Exception -> L11
                r7.c = r1     // Catch: java.lang.Exception -> L11
                r7.b = r2     // Catch: java.lang.Exception -> L11
                java.lang.Object r8 = r8.a(r7)     // Catch: java.lang.Exception -> L11
                if (r8 != r0) goto L39
                return r0
            L39:
                bo.app.z1 r8 = (bo.p000app.z1) r8     // Catch: java.lang.Exception -> L11
                bo.app.f r3 = bo.p000app.f.this     // Catch: java.lang.Exception -> L11
                bo.p000app.f.a(r3, r8)     // Catch: java.lang.Exception -> L11
                goto L22
            L41:
                com.braze.support.BrazeLogger r3 = com.braze.support.BrazeLogger.INSTANCE
                java.lang.String r4 = bo.p000app.f.a()
                com.braze.support.BrazeLogger$Priority r5 = com.braze.support.BrazeLogger.Priority.V
                bo.app.f$c$a r6 = new bo.app.f$c$a
                r6.<init>(r8)
                r3.brazelog(r4, r5, r8, r6)
                goto L22
            L52:
                kotlin.Unit r7 = kotlin.Unit.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: bo.app.f.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class d extends unh implements Function0<String> {
        public static final d b = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Automatic request execution start was previously requested, continuing without action.";
        }
    }

    public f(BrazeConfigurationProvider brazeConfigurationProvider, g2 g2Var, m2 m2Var, r0 r0Var, boolean z) {
        brazeConfigurationProvider.getClass();
        g2Var.getClass();
        m2Var.getClass();
        r0Var.getClass();
        this.a = brazeConfigurationProvider;
        this.b = m2Var;
        this.c = r0Var;
        this.d = z;
        this.e = new ReentrantLock();
        this.f = new t0(g2Var, z);
        g2Var.b(p0.class, new jk30(this, g2Var, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(f fVar, g2 g2Var, p0 p0Var) throws Throwable {
        fVar.getClass();
        g2Var.getClass();
        p0Var.getClass();
        p0.b a2 = p0Var.getA();
        w1 b2 = p0Var.getB();
        e5 c2 = p0Var.getC();
        z1 d2 = p0Var.getD();
        int i2 = b.a[a2.ordinal()];
        if (i2 == 1) {
            if (b2 != null) {
                fVar.b(b2);
            }
        } else if (i2 == 2) {
            if (b2 != null) {
                fVar.a(b2);
            }
        } else if (i2 == 3) {
            if (c2 != null) {
                fVar.a(c2);
            }
        } else if (i2 == 4 && d2 != null) {
            fVar.a(g2Var, d2);
        }
    }

    private final void b(z1 request) {
        if (request.getB() || this.d) {
            this.f.a(request);
        } else {
            this.b.a(request);
        }
    }

    private final m7h c() {
        return ln1.f0(BrazeCoroutineScope.INSTANCE, null, null, new c(null), 3);
    }

    public final void d() {
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            if (this.g) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, j, (BrazeLogger.Priority) null, (Throwable) null, (Function0) d.b, 6, (Object) null);
                return;
            }
            this.h = c();
            this.g = true;
            Unit unit = Unit.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lbo/app/f$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final j0 b() {
        return new j0(this.a.getBaseUrlForRequests(), null, 2, 0 == true ? 1 : 0);
    }

    public void b(w1 event) {
        event.getClass();
        this.c.b(event);
    }

    @Override // bo.p000app.e2
    public void a(w1 event) {
        event.getClass();
        this.c.a(event);
    }

    public void a(g2 internalEventPublisher, z1 request) {
        internalEventPublisher.getClass();
        request.getClass();
        this.c.a(internalEventPublisher, request);
    }

    public void a(e5 sessionId) throws Throwable {
        sessionId.getClass();
        this.c.a(sessionId);
    }

    public final void a(g2 eventMessenger) {
        eventMessenger.getClass();
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            m7h m7hVar = this.h;
            if (m7hVar != null) {
                m7hVar.a(null);
            }
            this.h = null;
            Unit unit = Unit.a;
            reentrantLock.unlock();
            if (!this.c.b()) {
                this.c.a(eventMessenger, b());
            }
            z1 z1VarD = this.c.d();
            if (z1VarD != null) {
                b(z1VarD);
            }
            eventMessenger.a();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(z1 request) {
        if (!request.getB() && !this.d) {
            this.b.b(request);
        } else {
            this.f.b(request);
        }
    }
}
