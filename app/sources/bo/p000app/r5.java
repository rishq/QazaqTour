package bo.p000app;

import com.braze.enums.inappmessage.InAppMessageFailureType;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import defpackage.d6e;
import defpackage.unh;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0005B1\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u00107\u001a\u000206\u0012\b\u00108\u001a\u0004\u0018\u000102¢\u0006\u0004\b9\u0010:J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\"\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J \u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0007R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010&\u001a\u00020%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0016\u00101\u001a\u0004\u0018\u00010.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u0006;"}, d2 = {"Lbo/app/r5;", "Lbo/app/s;", "Lbo/app/o2;", "scheduleConfig", "", "a", "Lbo/app/g2;", "internalPublisher", "externalPublisher", "Lbo/app/d;", "apiResponse", "", "Lbo/app/n2;", "responseError", "", "x", "Lbo/app/s2;", "triggerEvent", "Lbo/app/s2;", "v", "()Lbo/app/s2;", "templatePayloadExpirationTimestamp", "J", "u", "()J", "Lbo/app/x2;", "triggeredAction", "Lbo/app/x2;", "w", "()Lbo/app/x2;", "Lbo/app/w3;", "outboundRespondWith", "Lbo/app/w3;", "c", "()Lbo/app/w3;", "setOutboundRespondWith", "(Lbo/app/w3;)V", "Lbo/app/e1;", "backoffStateProvider", "Lbo/app/e1;", "t", "()Lbo/app/e1;", "containsNoNewData", "Z", "b", "()Z", "Lorg/json/JSONObject;", "l", "()Lorg/json/JSONObject;", "payload", "", "urlBase", "Lbo/app/s5;", "templatedTriggeredAction", "Lbo/app/y1;", "brazeManager", "userId", "<init>", "(Ljava/lang/String;Lbo/app/s5;Lbo/app/s2;Lbo/app/y1;Ljava/lang/String;)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final class r5 extends s {
    public static final a C = new a(null);
    private final e1 A;
    private final boolean B;
    private final s5 r;
    private final s2 s;
    private final y1 t;
    private final String u;
    private final long v;
    private final long w;
    private final long x;
    private final x2 y;
    private w3 z;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class b extends unh implements Function0<String> {
        public static final b b = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Template request failed. Attempting to log in-app message template request failure.";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class c extends unh implements Function0<String> {
        public static final c b = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Trigger ID not found. Not logging in-app message template request failure.";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class d extends unh implements Function0<String> {
        public static final d b = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Experienced JSONException while retrieving parameters. Returning null.";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class e extends unh implements Function0<String> {
        final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j) {
            super(0);
            this.b = j;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return d6e.r(new StringBuilder("Template request has not yet expired. It expires at time: "), ". Proceeding with retry.", this.b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class f extends unh implements Function0<String> {
        final /* synthetic */ long b;
        final /* synthetic */ r5 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(long j, r5 r5Var) {
            super(0);
            this.b = j;
            this.c = r5Var;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Template request expired at time: " + this.b + " and is not eligible for a response retry. Not retrying or performing any fallback triggers. " + this.c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(String str, s5 s5Var, s2 s2Var, y1 y1Var, String str2) {
        super(new r4(d6e.m(str, "template")));
        str.getClass();
        s5Var.getClass();
        s2Var.getClass();
        y1Var.getClass();
        this.r = s5Var;
        this.s = s2Var;
        this.t = y1Var;
        this.u = s5Var.getJ();
        long jA = a(s5Var.getC());
        this.v = jA;
        long jMin = Math.min(jA, 60000L);
        this.w = jMin;
        this.x = s5Var.getL();
        this.y = s5Var;
        this.z = new w3.a(null, null, null, null, 15, null).b(str2).a();
        this.A = new e1((int) jMin, 1000);
    }

    @Override // bo.p000app.s, bo.p000app.l2
    public boolean a(n2 responseError) {
        responseError.getClass();
        if (!(responseError instanceof o3) && !(responseError instanceof t4)) {
            return false;
        }
        long jE = this.s.e() + this.v;
        if (DateTimeUtils.nowInMilliseconds() < jE) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new e(jE), 2, (Object) null);
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new f(jE, this), 3, (Object) null);
        return false;
    }

    @Override // bo.p000app.s, bo.p000app.z1
    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getB() {
        return this.B;
    }

    @Override // bo.p000app.s, bo.p000app.z1
    /* JADX INFO: renamed from: c, reason: from getter */
    public w3 getZ() {
        return this.z;
    }

    @Override // bo.p000app.s, bo.p000app.z1
    public JSONObject l() {
        JSONObject jSONObjectL = super.l();
        if (jSONObjectL == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("trigger_id", this.u);
            jSONObject.put("trigger_event_type", this.s.d());
            w1 w1VarA = this.s.a();
            jSONObject.put("data", w1VarA != null ? w1VarA.getValue() : null);
            jSONObjectL.put("template", jSONObject);
            w3 z = getZ();
            if (z != null && z.z()) {
                w3 z2 = getZ();
                jSONObjectL.put("respond_with", z2 != null ? z2.getKey() : null);
            }
            return jSONObjectL;
        } catch (JSONException e2) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.W, e2, d.b);
            return null;
        }
    }

    @Override // bo.p000app.s, bo.p000app.l2
    /* JADX INFO: renamed from: t, reason: from getter and merged with bridge method [inline-methods] */
    public e1 m() {
        return this.A;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final long getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final s2 getS() {
        return this.s;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final x2 getY() {
        return this.y;
    }

    public final void x() {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, this, BrazeLogger.Priority.I, (Throwable) null, b.b, 2, (Object) null);
        if (StringsKt.T(this.u)) {
            BrazeLogger.brazelog$default(brazeLogger, this, (BrazeLogger.Priority) null, (Throwable) null, c.b, 3, (Object) null);
            return;
        }
        try {
            w1 w1VarA = j.h.a(this.u, InAppMessageFailureType.TEMPLATE_REQUEST);
            if (w1VarA != null) {
                this.t.a(w1VarA);
            }
        } catch (JSONException e2) {
            this.t.b(e2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004¨\u0006\u000e"}, d2 = {"Lbo/app/r5$a;", "", "", "EVENT_DATA_KEY", "Ljava/lang/String;", "", "EXTRA_DELAY_IN_SECONDS", "I", "TEMPLATE_OBJECT_KEY", "TRIGGER_EVENT_TYPE", "TRIGGER_ID_KEY", "URL_EXTENSION", "<init>", "()V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // bo.p000app.s, bo.p000app.l2
    public void a(g2 internalPublisher, g2 externalPublisher, n2 responseError) {
        internalPublisher.getClass();
        externalPublisher.getClass();
        responseError.getClass();
        super.a(internalPublisher, externalPublisher, responseError);
        x();
        if (responseError instanceof g) {
            internalPublisher.a(new i6(this.s, this.r), (Class<i6>) i6.class);
        }
    }

    @Override // bo.p000app.l2
    public void a(g2 internalPublisher, g2 externalPublisher, bo.p000app.d apiResponse) {
        internalPublisher.getClass();
        externalPublisher.getClass();
        m().c();
        if ((apiResponse != null ? apiResponse.getD() : null) != null) {
            apiResponse.getD().setLocalPrefetchedAssetPaths(this.r.y());
        } else {
            x();
        }
    }

    private final long a(o2 scheduleConfig) {
        if (scheduleConfig.getF() == -1) {
            return TimeUnit.SECONDS.toMillis(scheduleConfig.getE() + 30);
        }
        return scheduleConfig.getF();
    }
}
