package bo.p000app;

import android.app.AlarmManager;
import android.content.Context;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.managers.BrazeGeofenceManager;
import com.braze.support.BrazeLogger;
import defpackage.hzg;
import defpackage.k530;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.to6;
import defpackage.unh;
import defpackage.vo6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010f\u001a\u00020e\u0012\u0006\u0010h\u001a\u00020g\u0012\u0006\u0010j\u001a\u00020i\u0012\u0006\u0010l\u001a\u00020k\u0012\u0006\u0010n\u001a\u00020m\u0012\u0006\u0010p\u001a\u00020o\u0012\u0006\u0010r\u001a\u00020q\u0012\u0006\u0010s\u001a\u00020q¢\u0006\u0004\bt\u0010uJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u0003\u0010\u000eR\"\u0010\u0010\u001a\u00020\u000f8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0003\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010 \u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010%\u001a\u00020$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010*\u001a\u00020)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010/\u001a\u00020.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u00104\u001a\u0002038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001a\u00109\u001a\u0002088\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010>\u001a\u00020=8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010C\u001a\u00020B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010H\u001a\u00020G8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010M\u001a\u00020L8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010R\u001a\u00020Q8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001a\u0010W\u001a\u00020V8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001a\u0010\\\u001a\u00020[8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u001a\u0010a\u001a\u00020`8\u0016X\u0096\u0004¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d¨\u0006v"}, d2 = {"Lbo/app/n6;", "Lbo/app/y2;", "", "a", "Lbo/app/a5;", "serverConfigStorageProvider", "Lbo/app/a5;", "e", "()Lbo/app/a5;", "Lbo/app/m6;", "userCache", "Lbo/app/m6;", "b", "()Lbo/app/m6;", "(Lbo/app/m6;)V", "Lbo/app/l0;", "deviceCache", "Lbo/app/l0;", "c", "()Lbo/app/l0;", "(Lbo/app/l0;)V", "Lbo/app/a1;", "eventManager", "Lbo/app/a1;", "k", "()Lbo/app/a1;", "Lbo/app/f;", "automaticDispatchManager", "Lbo/app/f;", "n", "()Lbo/app/f;", "Lbo/app/z0;", "eventListenerFactory", "Lbo/app/z0;", "q", "()Lbo/app/z0;", "Lbo/app/i0;", "dataRefreshPolicyProvider", "Lbo/app/i0;", DateTokenConverter.CONVERTER_KEY, "()Lbo/app/i0;", "Lbo/app/u;", "brazeSessionManager", "Lbo/app/u;", "t", "()Lbo/app/u;", "Lbo/app/c1;", "eventStorageManager", "Lbo/app/c1;", "f", "()Lbo/app/c1;", "Lbo/app/c2;", "deviceDataProvider", "Lbo/app/c2;", "r", "()Lbo/app/c2;", "Lbo/app/u4;", "sdkAuthenticationCache", "Lbo/app/u4;", "o", "()Lbo/app/u4;", "Lbo/app/q;", "brazeMessagingSessionManager", "Lbo/app/q;", "s", "()Lbo/app/q;", "Lbo/app/y1;", "brazeManager", "Lbo/app/y1;", "m", "()Lbo/app/y1;", "Lbo/app/d6;", "triggerManager", "Lbo/app/d6;", "l", "()Lbo/app/d6;", "Lcom/braze/managers/BrazeGeofenceManager;", "geofenceManager", "Lcom/braze/managers/BrazeGeofenceManager;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/braze/managers/BrazeGeofenceManager;", "Lbo/app/o;", "brazeLocationManager", "Lbo/app/o;", "h", "()Lbo/app/o;", "Lbo/app/f1;", "featureFlagsManager", "Lbo/app/f1;", "p", "()Lbo/app/f1;", "Lbo/app/l1;", "feedStorageProvider", "Lbo/app/l1;", "g", "()Lbo/app/l1;", "Lbo/app/b0;", "contentCardsStorageProvider", "Lbo/app/b0;", "j", "()Lbo/app/b0;", "Landroid/content/Context;", "applicationContext", "Lbo/app/r3;", "offlineUserStorageProvider", "Lcom/braze/configuration/BrazeConfigurationProvider;", "configurationProvider", "Lbo/app/g2;", "externalEventPublisher", "Lbo/app/d2;", "deviceIdProvider", "Lbo/app/j2;", "registrationDataProvider", "", "disableAllNetworkRequests", "disableAutomaticNetworkRequests", "<init>", "(Landroid/content/Context;Lbo/app/r3;Lcom/braze/configuration/BrazeConfigurationProvider;Lbo/app/g2;Lbo/app/d2;Lbo/app/j2;ZZ)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final class n6 implements y2 {
    private final b0 A;
    private final m2 B;
    private final String a;
    private final String b;
    private final v4 c;
    private final a5 d;
    public m6 e;
    public l0 f;
    private final a1 g;
    private final f h;
    private final k5 i;
    private final x0 j;
    private final z0 k;
    private final i0 l;
    private final u m;
    private final j5 n;
    private final b1 o;
    private final c1 p;
    private final c2 q;
    private final u4 r;
    private final q s;
    private final w4 t;
    private final y1 u;
    private final d6 v;
    private final BrazeGeofenceManager w;
    private final o x;
    private final f1 y;
    private final l1 z;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {1, 6, 0})
    @pf8(c = "com.braze.managers.UserDependencyManager$requestClose$1", f = "UserDependencyManager.kt", l = {}, m = "invokeSuspend")
    public static final class a extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        int b;
        private /* synthetic */ Object c;

        /* JADX INFO: renamed from: bo.app.n6$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
        public static final class C0023a extends unh implements Function0<String> {
            public static final C0023a b = new C0023a();

            public C0023a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "User cache was locked, waiting.";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
        public static final class b extends unh implements Function0<String> {
            public static final b b = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "User cache notified. Continuing UserDependencyManager shutdown";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
        public static final class c extends unh implements Function0<String> {
            public static final c b = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Device cache was locked, waiting.";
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
                return "Device cache notified. Continuing UserDependencyManager shutdown";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
        public static final class e extends unh implements Function0<String> {
            public static final e b = new e();

            public e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Exception while shutting down dispatch manager. Continuing.";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
        public static final class f extends unh implements Function0<String> {
            public static final f b = new f();

            public f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Exception while stopping data sync. Continuing.";
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((a) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = n6.this.new a(continuation);
            aVar.c = obj;
            return aVar;
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.b != 0) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            to6 to6Var = (to6) this.c;
            try {
                if (n6.this.b().b()) {
                    BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                    BrazeLogger.brazelog$default(brazeLogger, to6Var, BrazeLogger.Priority.I, (Throwable) null, C0023a.b, 2, (Object) null);
                    n6.this.b().c();
                    BrazeLogger.brazelog$default(brazeLogger, to6Var, (BrazeLogger.Priority) null, (Throwable) null, b.b, 3, (Object) null);
                }
                if (n6.this.c().b()) {
                    BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
                    BrazeLogger.brazelog$default(brazeLogger2, to6Var, BrazeLogger.Priority.I, (Throwable) null, c.b, 2, (Object) null);
                    n6.this.c().c();
                    BrazeLogger.brazelog$default(brazeLogger2, to6Var, (BrazeLogger.Priority) null, (Throwable) null, d.b, 3, (Object) null);
                }
                n6.this.getH().a(n6.this.getG());
            } catch (Exception e2) {
                BrazeLogger.INSTANCE.brazelog(to6Var, BrazeLogger.Priority.W, e2, e.b);
            }
            try {
                n6.this.getL().f();
            } catch (Exception e3) {
                BrazeLogger.INSTANCE.brazelog(to6Var, BrazeLogger.Priority.W, e3, f.b);
            }
            n6.this.getG().a(new x(), (Class<x>) x.class);
            return Unit.a;
        }
    }

    public n6(Context context, r3 r3Var, BrazeConfigurationProvider brazeConfigurationProvider, g2 g2Var, d2 d2Var, j2 j2Var, boolean z, boolean z2) {
        Context context2;
        context.getClass();
        r3Var.getClass();
        brazeConfigurationProvider.getClass();
        g2Var.getClass();
        d2Var.getClass();
        j2Var.getClass();
        String strA = r3Var.a();
        this.a = strA;
        String string = brazeConfigurationProvider.getBrazeApiKey().toString();
        this.b = string;
        v4 v4Var = new v4(context);
        this.c = v4Var;
        this.d = new a5(context, string);
        this.g = new a1(v4Var);
        k5 k5Var = new k5(context, strA, string);
        this.i = k5Var;
        x0 x0Var = new x0(k5Var, getG());
        this.j = x0Var;
        this.l = new i0(context, getG(), new h0(context));
        a1 g = getG();
        Object systemService = context.getSystemService("alarm");
        if (systemService == null) {
            k530.j("null cannot be cast to non-null type android.app.AlarmManager");
            throw null;
        }
        this.m = new u(context, x0Var, g, g2Var, (AlarmManager) systemService, brazeConfigurationProvider.getSessionTimeoutSeconds(), brazeConfigurationProvider.isSessionStartBasedTimeoutEnabled());
        j5 j5Var = new j5(context, strA, string);
        this.n = j5Var;
        b1 b1Var = new b1(j5Var, getG());
        this.o = b1Var;
        this.p = new c1(b1Var);
        this.r = new u4(context, strA, string);
        this.s = new q(context, getG(), getD());
        w4 w4Var = new w4(context, strA, string);
        this.t = w4Var;
        this.u = new p(context, strA, string, getM(), getG(), brazeConfigurationProvider, getD(), getP(), z2, getS(), v4Var);
        this.v = new d6(context, getU(), getG(), g2Var, brazeConfigurationProvider, strA, string);
        this.w = new BrazeGeofenceManager(context, string, getU(), brazeConfigurationProvider, getD(), getG());
        this.x = new o(context, getU(), brazeConfigurationProvider);
        this.y = new f1(context, string, getD(), getU());
        this.z = new l1(context, strA, getU());
        this.A = new b0(context, strA, string, getU(), null, 16, null);
        n4 n4Var = new n4(t1.a(), getG(), g2Var, getZ(), getD(), getA(), getU());
        this.B = n4Var;
        if (Intrinsics.f(strA, "")) {
            a(new m6(context, j2Var, v4Var, null, null, 24, null));
            a(new l0(context, null, null, 6, null));
            context2 = context;
        } else {
            context2 = context;
            a(new m6(context, j2Var, v4Var, strA, string));
            a(new l0(context2, strA, string));
        }
        this.q = new m0(context2, brazeConfigurationProvider, d2Var, c());
        r0 r0Var = new r0(b(), getQ(), brazeConfigurationProvider, getR(), w4Var, getG());
        getL().a(z2);
        this.h = new f(brazeConfigurationProvider, getG(), n4Var, r0Var, z);
        this.k = new z0(context, getX(), getH(), getU(), b(), c(), getV(), getV().getH(), getP(), getW(), g2Var, brazeConfigurationProvider, getA(), w4Var, getD(), getY());
    }

    @Override // bo.p000app.y2
    public void a() {
        ln1.f0(BrazeCoroutineScope.INSTANCE, null, null, new a(null), 3);
    }

    @Override // bo.p000app.y2
    public m6 b() {
        m6 m6Var = this.e;
        if (m6Var != null) {
            return m6Var;
        }
        Intrinsics.l("userCache");
        throw null;
    }

    @Override // bo.p000app.y2
    public l0 c() {
        l0 l0Var = this.f;
        if (l0Var != null) {
            return l0Var;
        }
        Intrinsics.l("deviceCache");
        throw null;
    }

    @Override // bo.p000app.y2
    /* JADX INFO: renamed from: d, reason: from getter */
    public i0 getL() {
        return this.l;
    }

    @Override // bo.p000app.y2
    /* JADX INFO: renamed from: e, reason: from getter */
    public a5 getD() {
        return this.d;
    }

    @Override // bo.p000app.y2
    /* JADX INFO: renamed from: f, reason: from getter */
    public c1 getP() {
        return this.p;
    }

    @Override // bo.p000app.y2
    /* JADX INFO: renamed from: g, reason: from getter */
    public l1 getZ() {
        return this.z;
    }

    @Override // bo.p000app.y2
    /* JADX INFO: renamed from: h, reason: from getter */
    public o getX() {
        return this.x;
    }

    @Override // bo.p000app.y2
    /* JADX INFO: renamed from: i, reason: from getter */
    public BrazeGeofenceManager getW() {
        return this.w;
    }

    @Override // bo.p000app.y2
    /* JADX INFO: renamed from: j, reason: from getter */
    public b0 getA() {
        return this.A;
    }

    @Override // bo.p000app.y2
    /* JADX INFO: renamed from: k, reason: from getter */
    public a1 getG() {
        return this.g;
    }

    @Override // bo.p000app.y2
    /* JADX INFO: renamed from: l, reason: from getter */
    public d6 getV() {
        return this.v;
    }

    @Override // bo.p000app.y2
    /* JADX INFO: renamed from: m, reason: from getter */
    public y1 getU() {
        return this.u;
    }

    @Override // bo.p000app.y2
    /* JADX INFO: renamed from: n, reason: from getter */
    public f getH() {
        return this.h;
    }

    @Override // bo.p000app.y2
    /* JADX INFO: renamed from: o, reason: from getter */
    public u4 getR() {
        return this.r;
    }

    @Override // bo.p000app.y2
    /* JADX INFO: renamed from: p, reason: from getter */
    public f1 getY() {
        return this.y;
    }

    @Override // bo.p000app.y2
    /* JADX INFO: renamed from: q, reason: from getter */
    public z0 getK() {
        return this.k;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public c2 getQ() {
        return this.q;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public q getS() {
        return this.s;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public u getM() {
        return this.m;
    }

    public void a(l0 l0Var) {
        l0Var.getClass();
        this.f = l0Var;
    }

    public void a(m6 m6Var) {
        m6Var.getClass();
        this.e = m6Var;
    }
}
