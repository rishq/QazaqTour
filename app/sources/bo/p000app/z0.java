package bo.p000app;

import android.content.Context;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.braze.Braze;
import com.braze.BrazeInternal;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.enums.BrazeSdkMetadata;
import com.braze.events.FeatureFlagsUpdatedEvent;
import com.braze.events.IEventSubscriber;
import com.braze.events.InAppMessageEvent;
import com.braze.managers.BrazeGeofenceManager;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import defpackage.hzg;
import defpackage.jk30;
import defpackage.k530;
import defpackage.lwx;
import defpackage.m7h;
import defpackage.pf8;
import defpackage.rm30;
import defpackage.unh;
import defpackage.vo6;
import io.netty.handler.codec.http.HttpConstants;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0006\u0010F\u001a\u00020E\u0012\u0006\u0010H\u001a\u00020G\u0012\u0006\u0010J\u001a\u00020I\u0012\b\b\u0001\u0010L\u001a\u00020K\u0012\u0006\u0010N\u001a\u00020M\u0012\u0006\u0010P\u001a\u00020O\u0012\u0006\u0010R\u001a\u00020Q\u0012\u0006\u0010T\u001a\u00020S\u0012\u0006\u0010V\u001a\u00020U\u0012\u0006\u0010X\u001a\u00020W\u0012\u0006\u0010Y\u001a\u00020\b\u0012\u0006\u0010[\u001a\u00020Z\u0012\u0006\u0010]\u001a\u00020\\\u0012\u0006\u0010_\u001a\u00020^\u0012\u0006\u0010a\u001a\u00020`\u0012\u0006\u0010c\u001a\u00020b¢\u0006\u0004\bd\u0010eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bJ\b\u0010\n\u001a\u00020\u0004H\u0007J\b\u0010\u000b\u001a\u00020\u0004H\u0007J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fJ\b\u0010\u0010\u001a\u00020\u0004H\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0013R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0013R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0013R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0013R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0013R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\u000e8G¢\u0006\u0006\u001a\u0004\b&\u0010\u0013R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u000e8G¢\u0006\u0006\u001a\u0004\b)\u0010\u0013R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020+0\u000e8G¢\u0006\u0006\u001a\u0004\b,\u0010\u0013R \u00102\u001a\b\u0012\u0004\u0012\u00020.0\u000e8@X\u0081\u0004¢\u0006\f\u0012\u0004\b0\u00101\u001a\u0004\b/\u0010\u0013R\u0017\u00105\u001a\b\u0012\u0004\u0012\u0002030\u000e8G¢\u0006\u0006\u001a\u0004\b4\u0010\u0013R\u0017\u00108\u001a\b\u0012\u0004\u0012\u0002060\u000e8G¢\u0006\u0006\u001a\u0004\b7\u0010\u0013R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u0002090\u000e8G¢\u0006\u0006\u001a\u0004\b:\u0010\u0013R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020<0\u000e8G¢\u0006\u0006\u001a\u0004\b=\u0010\u0013R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020?0\u000e8G¢\u0006\u0006\u001a\u0004\b@\u0010\u0013R\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020B0\u000e8G¢\u0006\u0006\u001a\u0004\bC\u0010\u0013¨\u0006f"}, d2 = {"Lbo/app/z0;", "", "Lbo/app/f5;", "sessionSealedEvent", "", "a", "r", "s", "Lbo/app/g2;", "eventMessenger", "u", "t", "Ljava/util/concurrent/Semaphore;", "semaphore", "Lcom/braze/events/IEventSubscriber;", "", "v", "Lbo/app/l3;", "h", "()Lcom/braze/events/IEventSubscriber;", "messagingSessionEventSubscriber", "l", "sessionSealedEventSubscriber", "Lbo/app/b6;", "o", "triggerEventEventSubscriber", "Lbo/app/i6;", "p", "triggeredActionRetryEventSubscriber", "Lbo/app/y;", IntegerTokenConverter.CONVERTER_KEY, "retryContentCardsEventSubscriber", "Lbo/app/x;", "cancelRetryContentCardsEventSubscriber", "Lbo/app/m5;", "m", "storageExceptionSubscriber", "Lbo/app/s0;", "c", "dispatchSucceededEventSubscriber", "Lbo/app/q0;", "b", "dispatchFailedEventSubscriber", "Lbo/app/d5;", "k", "sessionCreatedEventSubscriber", "Lbo/app/z4;", "j", "getServerConfigEventSubscriber$android_sdk_base_release$annotations", "()V", "serverConfigEventSubscriber", "Lbo/app/q1;", "f", "geofencesEventSubscriber", "Lbo/app/g1;", DateTokenConverter.CONVERTER_KEY, "featureFlagsEventSubscriber", "Lbo/app/h1;", "e", "featureFlagsRequestSuccessEventSubscriber", "Lbo/app/z5;", "n", "triggerEligiblePushClickEventSubscriber", "Lbo/app/k6;", "q", "triggeredActionsReceivedEventSubscriber", "Lbo/app/c3;", "g", "inAppMessagePublishEventSubscriber", "Landroid/content/Context;", "applicationContext", "Lbo/app/i2;", "locationManager", "Lbo/app/e2;", "dispatchManager", "Lbo/app/y1;", "brazeManager", "Lbo/app/m6;", "userCache", "Lbo/app/l0;", "deviceCache", "Lbo/app/t2;", "triggerManager", "Lbo/app/w2;", "triggerReEligibilityManager", "Lbo/app/c1;", "eventStorageManager", "Lcom/braze/managers/BrazeGeofenceManager;", "geofenceManager", "externalEventPublisher", "Lcom/braze/configuration/BrazeConfigurationProvider;", "configurationProvider", "Lbo/app/b0;", "contentCardsStorageProvider", "Lbo/app/w4;", "sdkMetadataCache", "Lbo/app/a5;", "serverConfigStorageProvider", "Lbo/app/f1;", "featureFlagsManager", "<init>", "(Landroid/content/Context;Lbo/app/i2;Lbo/app/e2;Lbo/app/y1;Lbo/app/m6;Lbo/app/l0;Lbo/app/t2;Lbo/app/w2;Lbo/app/c1;Lcom/braze/managers/BrazeGeofenceManager;Lbo/app/g2;Lcom/braze/configuration/BrazeConfigurationProvider;Lbo/app/b0;Lbo/app/w4;Lbo/app/a5;Lbo/app/f1;)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final class z0 {
    private final Context a;
    private final i2 b;
    private final e2 c;
    public final y1 d;
    private final m6 e;
    private final l0 f;
    private final t2 g;
    private final w2 h;
    private final c1 i;
    private final BrazeGeofenceManager j;
    private final g2 k;
    private final BrazeConfigurationProvider l;
    private final b0 m;
    private final w4 n;
    private a5 o;
    private final f1 p;
    public final AtomicBoolean q;
    private final AtomicBoolean r;
    private z5 s;
    private m7h t;
    private final AtomicBoolean u;
    private final AtomicBoolean v;
    private final AtomicBoolean w;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class a extends unh implements Function0<String> {
        public static final a b = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to log error.";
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
            return "Requesting Content Card refresh on session created event due to configuration.";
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
            return "Content Cards already initialized. Not retrieving.";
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
            return "Requesting Feature Flags refresh on session created event due to configuration.";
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
            return "Feature Flags already initialized. Not retrieving.";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class f extends unh implements Function0<String> {
        final /* synthetic */ x2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(x2 x2Var) {
            super(0);
            this.b = x2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Could not publish in-app message with trigger action id: " + this.b.getB();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class g extends unh implements Function0<String> {
        public static final g b = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Requesting trigger refresh.";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class h extends unh implements Function0<String> {
        final /* synthetic */ long b;
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(long j, int i) {
            super(0);
            this.b = j;
            this.c = i;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "ContentCardRetryEvent received. timeInMS: " + this.b + ", retryCount: " + this.c;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    @pf8(c = "com.braze.events.EventListenerFactory$retryContentCardsEventSubscriber$1$2", f = "EventListenerFactory.kt", l = {}, m = "invokeSuspend")
    public static final class i extends lwx implements Function1<Continuation<? super Unit>, Object> {
        int b;
        final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i, Continuation<? super i> continuation) {
            super(1, continuation);
            this.d = i;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((i) create(continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return z0.this.new i(this.d, continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.b != 0) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            z0 z0Var = z0.this;
            z0Var.d.a(z0Var.m.e(), z0.this.m.f(), this.d);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class j extends unh implements Function0<String> {
        public static final j b = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Session start event for new session received.";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class k extends unh implements Function0<String> {
        public static final k b = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Requesting Braze Geofence refresh on session created event due to configuration.";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class l extends unh implements Function0<String> {
        public static final l b = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Not automatically requesting Braze Geofence refresh on session created event due to configuration.";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class m extends unh implements Function0<String> {
        public static final m b = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Not automatically requesting Content Card refresh on session created event due to server configuration.";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class n extends unh implements Function0<String> {
        public static final n b = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Not automatically requesting Feature Flags refresh on session created event due to server configuration.";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class o extends unh implements Function0<String> {
        public static final o b = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to log the storage exception.";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class p extends unh implements Function0<String> {
        public static final p b = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Requesting trigger update due to trigger-eligible push click event";
        }
    }

    public z0(Context context, i2 i2Var, e2 e2Var, y1 y1Var, m6 m6Var, l0 l0Var, t2 t2Var, w2 w2Var, c1 c1Var, BrazeGeofenceManager brazeGeofenceManager, g2 g2Var, BrazeConfigurationProvider brazeConfigurationProvider, b0 b0Var, w4 w4Var, a5 a5Var, f1 f1Var) {
        context.getClass();
        i2Var.getClass();
        e2Var.getClass();
        y1Var.getClass();
        m6Var.getClass();
        l0Var.getClass();
        t2Var.getClass();
        w2Var.getClass();
        c1Var.getClass();
        brazeGeofenceManager.getClass();
        g2Var.getClass();
        brazeConfigurationProvider.getClass();
        b0Var.getClass();
        w4Var.getClass();
        a5Var.getClass();
        f1Var.getClass();
        this.a = context;
        this.b = i2Var;
        this.c = e2Var;
        this.d = y1Var;
        this.e = m6Var;
        this.f = l0Var;
        this.g = t2Var;
        this.h = w2Var;
        this.i = c1Var;
        this.j = brazeGeofenceManager;
        this.k = g2Var;
        this.l = brazeConfigurationProvider;
        this.m = b0Var;
        this.n = w4Var;
        this.o = a5Var;
        this.p = f1Var;
        this.q = new AtomicBoolean(false);
        this.r = new AtomicBoolean(false);
        this.u = new AtomicBoolean(false);
        this.v = new AtomicBoolean(false);
        this.w = new AtomicBoolean(false);
    }

    private final IEventSubscriber<l3> h() {
        return new rm30(this, HttpConstants.CR);
    }

    private final IEventSubscriber<y> i() {
        return new rm30(this, (byte) 2);
    }

    private final IEventSubscriber<f5> l() {
        return new rm30(this, (byte) 11);
    }

    private final IEventSubscriber<m5> m() {
        return new rm30(this, (byte) 9);
    }

    private final IEventSubscriber<b6> o() {
        return new rm30(this, (byte) 15);
    }

    private final IEventSubscriber<i6> p() {
        return new rm30(this, (byte) 6);
    }

    private final void r() {
        if (!this.v.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, c.b, 3, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, b.b, 3, (Object) null);
            y1.a(this.d, this.m.e(), this.m.f(), 0, 4, null);
        }
    }

    private final void s() {
        if (!this.w.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, e.b, 3, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, d.b, 3, (Object) null);
            this.p.e();
        }
    }

    public final void a(g2 eventMessenger) {
        eventMessenger.getClass();
        eventMessenger.b(q0.class, b());
        eventMessenger.b(s0.class, c());
        eventMessenger.b(d5.class, k());
        eventMessenger.b(f5.class, l());
        eventMessenger.b(z5.class, n());
        eventMessenger.b(z4.class, j());
        eventMessenger.b(Throwable.class, a((Semaphore) null));
        eventMessenger.b(m5.class, m());
        eventMessenger.b(k6.class, q());
        eventMessenger.b(l3.class, h());
        eventMessenger.b(q1.class, f());
        eventMessenger.b(g1.class, d());
        eventMessenger.b(h1.class, e());
        eventMessenger.b(b6.class, o());
        eventMessenger.b(c3.class, g());
        eventMessenger.b(i6.class, p());
        eventMessenger.b(y.class, i());
        eventMessenger.b(x.class, a());
    }

    public final IEventSubscriber<q0> b() {
        return new rm30(this, (byte) 3);
    }

    public final IEventSubscriber<s0> c() {
        return new rm30(this, (byte) 14);
    }

    public final IEventSubscriber<g1> d() {
        return new rm30(this, (byte) 12);
    }

    public final IEventSubscriber<h1> e() {
        return new rm30(this, (byte) 10);
    }

    public final IEventSubscriber<q1> f() {
        return new rm30(this, (byte) 4);
    }

    public final IEventSubscriber<c3> g() {
        return new rm30(this, (byte) 16);
    }

    public final IEventSubscriber<z4> j() {
        return new rm30(this, (byte) 0);
    }

    public final IEventSubscriber<d5> k() {
        return new rm30(this, (byte) 8);
    }

    public final IEventSubscriber<z5> n() {
        return new rm30(this, (byte) 7);
    }

    public final IEventSubscriber<k6> q() {
        return new rm30(this, (byte) 5);
    }

    public final void t() {
        z5 z5Var;
        if (!this.r.compareAndSet(true, false) || (z5Var = this.s) == null) {
            return;
        }
        this.g.a(new f4(z5Var.getA(), z5Var.getB()));
        this.s = null;
    }

    public final void u() {
        if (this.q.compareAndSet(true, false)) {
            this.g.a(new t3());
        }
    }

    public final void v() {
        if (this.d.c()) {
            this.q.set(true);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, g.b, 3, (Object) null);
            this.d.a(new w3.a(null, null, null, null, 15, null).c());
            this.d.a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z0 z0Var, s0 s0Var) {
        z0Var.getClass();
        s0Var.getClass();
        z1 a2 = s0Var.getA();
        k0 k0VarF = a2.getF();
        if (k0VarF != null) {
            z0Var.f.a(k0VarF, true);
        }
        x3 x3VarD = a2.getJ();
        if (x3VarD != null) {
            z0Var.e.a(x3VarD, true);
        }
        bo.p000app.k kVarE = a2.getL();
        if (kVarE != null) {
            z0Var.i.a(kVarE.b());
        }
        w3 w3VarC = a2.getZ();
        if (w3VarC != null && w3VarC.y()) {
            z0Var.d.a(false);
        }
        EnumSet<BrazeSdkMetadata> enumSetI = a2.i();
        if (enumSetI != null) {
            z0Var.n.a(enumSetI);
        }
        w3 w3VarC2 = a2.getZ();
        if (w3VarC2 == null || !w3VarC2.w()) {
            return;
        }
        z0Var.o.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z0 z0Var, q0 q0Var) {
        z0Var.getClass();
        q0Var.getClass();
        z1 a2 = q0Var.getA();
        w3 w3VarC = a2.getZ();
        if (w3VarC != null && w3VarC.y()) {
            z0Var.u();
            z0Var.t();
            z0Var.d.a(true);
        }
        k0 k0VarF = a2.getF();
        if (k0VarF != null) {
            z0Var.f.a(k0VarF, false);
        }
        x3 x3VarD = a2.getJ();
        if (x3VarD != null) {
            z0Var.e.a(x3VarD, false);
            if (x3VarD.getB().has("push_token")) {
                z0Var.e.h();
                z0Var.f.e();
            }
        }
        bo.p000app.k kVarE = a2.getL();
        if (kVarE != null) {
            Iterator<w1> it = kVarE.b().iterator();
            while (it.hasNext()) {
                z0Var.c.a(it.next());
            }
        }
        w3 w3VarC2 = a2.getZ();
        if (w3VarC2 == null || !w3VarC2.w()) {
            return;
        }
        z0Var.o.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z0 z0Var, d5 d5Var) {
        z0Var.getClass();
        d5Var.getClass();
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, z0Var, (BrazeLogger.Priority) null, (Throwable) null, j.b, 3, (Object) null);
        w1 w1VarA = bo.p000app.j.h.a(d5Var.getA().getB());
        if (w1VarA != null) {
            w1VarA.a(d5Var.getA().getB());
        }
        if (w1VarA != null) {
            z0Var.d.a(w1VarA);
        }
        z0Var.b.a();
        z0Var.d.a(true);
        z0Var.e.h();
        z0Var.f.e();
        z0Var.v();
        if (z0Var.l.isAutomaticGeofenceRequestsEnabled()) {
            BrazeLogger.brazelog$default(brazeLogger, z0Var, (BrazeLogger.Priority) null, (Throwable) null, k.b, 3, (Object) null);
            BrazeInternal.requestGeofenceRefresh(z0Var.a, false);
        } else {
            BrazeLogger.brazelog$default(brazeLogger, z0Var, (BrazeLogger.Priority) null, (Throwable) null, l.b, 3, (Object) null);
        }
        z0Var.u.set(true);
        if (z0Var.o.l()) {
            z0Var.r();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, z0Var, (BrazeLogger.Priority) null, (Throwable) null, m.b, 3, (Object) null);
        }
        if (z0Var.o.n()) {
            z0Var.s();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, z0Var, (BrazeLogger.Priority) null, (Throwable) null, n.b, 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z0 z0Var, l3 l3Var) {
        z0Var.getClass();
        l3Var.getClass();
        z0Var.d.a(true);
        z0Var.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z0 z0Var, f5 f5Var) {
        z0Var.getClass();
        f5Var.getClass();
        z0Var.a(f5Var);
        Braze.INSTANCE.getInstance(z0Var.a).requestImmediateDataFlush();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z0 z0Var, z4 z4Var) {
        z0Var.getClass();
        z4Var.getClass();
        y4 y4VarA = z4Var.getA();
        z0Var.j.configureFromServerConfig(y4VarA);
        if (z0Var.u.get()) {
            if (y4VarA.getJ()) {
                z0Var.r();
            }
            if (y4VarA.getM()) {
                z0Var.s();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z0 z0Var, q1 q1Var) {
        z0Var.getClass();
        q1Var.getClass();
        z0Var.j.registerGeofences(q1Var.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z0 z0Var, g1 g1Var) {
        z0Var.getClass();
        g1Var.getClass();
        z0Var.k.a(z0Var.p.a(g1Var.getA()), (Class<FeatureFlagsUpdatedEvent>) FeatureFlagsUpdatedEvent.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z0 z0Var, h1 h1Var) {
        z0Var.getClass();
        h1Var.getClass();
        z0Var.p.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z0 z0Var, z5 z5Var) {
        z0Var.getClass();
        z5Var.getClass();
        z0Var.r.set(true);
        z0Var.s = z5Var;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, z0Var, BrazeLogger.Priority.I, (Throwable) null, p.b, 2, (Object) null);
        z0Var.d.a(new w3.a(null, null, null, null, 15, null).c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z0 z0Var, k6 k6Var) {
        z0Var.getClass();
        k6Var.getClass();
        z0Var.g.a(k6Var.a());
        z0Var.u();
        z0Var.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z0 z0Var, b6 b6Var) {
        z0Var.getClass();
        b6Var.getClass();
        z0Var.g.a(b6Var.getA());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z0 z0Var, c3 c3Var) {
        z0Var.getClass();
        c3Var.getClass();
        s2 s2VarA = c3Var.getA();
        x2 x2VarB = c3Var.getB();
        IInAppMessage iInAppMessageC = c3Var.getC();
        String strD = c3Var.getD();
        synchronized (z0Var.h) {
            try {
                if (z0Var.h.b(x2VarB)) {
                    z0Var.k.a(new InAppMessageEvent(s2VarA, x2VarB, iInAppMessageC, strD), (Class<InAppMessageEvent>) InAppMessageEvent.class);
                    z0Var.h.a(x2VarB, DateTimeUtils.nowInSeconds());
                    z0Var.g.a(DateTimeUtils.nowInSeconds());
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, z0Var, (BrazeLogger.Priority) null, (Throwable) null, new f(x2VarB), 3, (Object) null);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z0 z0Var, i6 i6Var) {
        z0Var.getClass();
        i6Var.getClass();
        z0Var.g.a(i6Var.getA(), i6Var.getB());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z0 z0Var, y yVar) {
        z0Var.getClass();
        yVar.getClass();
        long a2 = yVar.getA();
        int b2 = yVar.getB();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, z0Var, BrazeLogger.Priority.V, (Throwable) null, new h(a2, b2), 2, (Object) null);
        m7h m7hVar = z0Var.t;
        if (m7hVar != null) {
            m7hVar.a(null);
        }
        z0Var.t = BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(a2), null, z0Var.new i(b2, null), 2, null);
    }

    private final IEventSubscriber<x> a() {
        return new rm30(this, (byte) 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z0 z0Var, x xVar) {
        z0Var.getClass();
        xVar.getClass();
        m7h m7hVar = z0Var.t;
        if (m7hVar != null) {
            m7hVar.a(null);
        }
        z0Var.t = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z0 z0Var, m5 m5Var) {
        z0Var.getClass();
        m5Var.getClass();
        try {
            z0Var.d.a(m5Var);
        } catch (Exception e2) {
            BrazeLogger.INSTANCE.brazelog(z0Var, BrazeLogger.Priority.E, e2, o.b);
        }
    }

    public final IEventSubscriber<Throwable> a(Semaphore semaphore) {
        return new jk30(this, semaphore, (byte) 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z0 z0Var, Semaphore semaphore, Throwable th) {
        z0Var.getClass();
        if (th != null) {
            try {
                z0Var.d.b(th);
            } catch (Exception e2) {
                BrazeLogger.INSTANCE.brazelog(z0Var, BrazeLogger.Priority.E, e2, a.b);
                if (semaphore == null) {
                    return;
                }
            } finally {
                if (semaphore != null) {
                    semaphore.release();
                }
            }
        }
    }

    private final void a(f5 sessionSealedEvent) {
        c5 a2 = sessionSealedEvent.getA();
        w1 w1VarA = bo.p000app.j.h.a(a2.v());
        if (w1VarA != null) {
            w1VarA.a(a2.getB());
            this.d.a(w1VarA);
        }
    }
}
