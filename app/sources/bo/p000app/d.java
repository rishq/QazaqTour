package bo.p000app;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.braze.models.BrazeGeofence;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import defpackage.unh;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001%B=\u0012$\u00103\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\u0002`\t02\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R)\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\u0002`\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001f\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010\u001dR\u0019\u0010'\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010+\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R\u0019\u0010.\u001a\u0004\u0018\u00010-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u0006:"}, d2 = {"Lbo/app/d;", "", "Lorg/json/JSONObject;", "jsonObject", "Lorg/json/JSONObject;", "g", "()Lorg/json/JSONObject;", "", "", "Lcom/braze/communication/HttpHeaders;", "httpHeaders", "Ljava/util/Map;", "f", "()Ljava/util/Map;", "Lbo/app/a0;", "contentCardsResponse", "Lbo/app/a0;", "a", "()Lbo/app/a0;", "Lcom/braze/models/inappmessage/IInAppMessage;", "templatedInAppMessage", "Lcom/braze/models/inappmessage/IInAppMessage;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/braze/models/inappmessage/IInAppMessage;", "", "Lbo/app/x2;", "triggeredActions", "Ljava/util/List;", "j", "()Ljava/util/List;", "Lbo/app/y4;", "serverConfig", "Lbo/app/y4;", "h", "()Lbo/app/y4;", "Lcom/braze/models/BrazeGeofence;", "geofences", "e", "Lorg/json/JSONArray;", "featureFlagsData", "Lorg/json/JSONArray;", "c", "()Lorg/json/JSONArray;", "feedJson", DateTokenConverter.CONVERTER_KEY, "Lbo/app/n2;", "error", "Lbo/app/n2;", "b", "()Lbo/app/n2;", "Lkotlin/Pair;", "responseData", "Lbo/app/z1;", "request", "Lbo/app/y1;", "brazeManager", "<init>", "(Lkotlin/Pair;Lbo/app/z1;Lbo/app/y1;)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final class d {
    public static final e k = new e(null);
    private final JSONObject a;
    private final Map<String, String> b;
    private final a0 c;
    private final IInAppMessage d;
    private final List<x2> e;
    private final y4 f;
    private final List<BrazeGeofence> g;
    private final JSONArray h;
    private final JSONArray i;
    private final n2 j;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class a extends unh implements Function0<String> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Encountered Exception processing Content Cards response: " + d.this.getA();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class b extends unh implements Function0<String> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Found " + d.this.j().size() + " triggered actions in server response.";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class c extends unh implements Function0<String> {
        final /* synthetic */ JSONObject b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(JSONObject jSONObject) {
            super(0);
            this.b = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Got server config: " + JsonUtils.getPrettyPrintedString(this.b);
        }
    }

    /* JADX INFO: renamed from: bo.app.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class C0014d extends unh implements Function0<String> {
        final /* synthetic */ JSONObject b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0014d(JSONObject jSONObject) {
            super(0);
            this.b = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Encountered Exception processing server config: " + this.b;
        }
    }

    public d(Pair<? extends JSONObject, ? extends Map<String, String>> pair, z1 z1Var, y1 y1Var) {
        a0 a0Var;
        y4 y4Var;
        pair.getClass();
        z1Var.getClass();
        y1Var.getClass();
        JSONObject jSONObject = (JSONObject) pair.b;
        this.a = jSONObject;
        this.b = (Map) pair.c;
        this.i = jSONObject.optJSONArray("feed");
        n2 n2VarA = k.a(jSONObject, z1Var);
        this.j = n2VarA;
        if (n2VarA == null && (z1Var instanceof c0)) {
            try {
                a0Var = new a0(jSONObject);
            } catch (Exception e2) {
                BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.W, e2, new a());
                a0Var = null;
            }
        } else {
            a0Var = null;
        }
        this.c = a0Var;
        List<x2> listA = f6.a.a(this.a.optJSONArray("triggers"), y1Var);
        this.e = listA;
        if (listA != null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new b(), 2, (Object) null);
        }
        JSONObject jSONObjectOptJSONObject = this.a.optJSONObject("config");
        if (jSONObjectOptJSONObject != null) {
            try {
                y4Var = new y4(jSONObjectOptJSONObject);
                try {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new c(jSONObjectOptJSONObject), 2, (Object) null);
                } catch (Exception e3) {
                    e = e3;
                    BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.W, e, new C0014d(jSONObjectOptJSONObject));
                }
            } catch (Exception e4) {
                e = e4;
                y4Var = null;
            }
        } else {
            y4Var = null;
        }
        this.f = y4Var;
        this.d = f6.a.a(this.a.optJSONObject("templated_message"), y1Var);
        JSONArray jSONArrayOptJSONArray = this.a.optJSONArray("geofences");
        this.g = jSONArrayOptJSONArray != null ? n1.a(jSONArrayOptJSONArray) : null;
        this.h = this.a.optJSONArray("feature_flags");
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a0 getC() {
        return this.c;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final n2 getJ() {
        return this.j;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final JSONArray getH() {
        return this.h;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final JSONArray getI() {
        return this.i;
    }

    public final List<BrazeGeofence> e() {
        return this.g;
    }

    public final Map<String, String> f() {
        return this.b;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final JSONObject getA() {
        return this.a;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final y4 getF() {
        return this.f;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final IInAppMessage getD() {
        return this.d;
    }

    public final List<x2> j() {
        return this.e;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\nR\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\nR\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\nR\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\n¨\u0006\u0017"}, d2 = {"Lbo/app/d$e;", "", "Lorg/json/JSONObject;", "jsonObject", "Lbo/app/z1;", "request", "Lbo/app/n2;", "a", "", "CONFIG_KEY", "Ljava/lang/String;", "ERROR_KEY", "FEATURE_FLAGS", "FEED_KEY", "GEOFENCES", "INVALID_API_KEY_ERROR_MESSAGE", "SDK_AUTH_ERROR_CODE_KEY", "SDK_AUTH_ERROR_KEY", "SDK_AUTH_ERROR_REASON_KEY", "TEMPLATED_MESSAGE_KEY", "TRIGGERS_KEY", "<init>", "()V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
    public static final class e {
        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final n2 a(JSONObject jsonObject, z1 request) {
            jsonObject.getClass();
            request.getClass();
            String optionalString = JsonUtils.getOptionalString(jsonObject, "error");
            JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject("auth_error");
            if (jSONObjectOptJSONObject != null) {
                return new t4(request, jSONObjectOptJSONObject.optInt("error_code", -1), JsonUtils.getOptionalString(jSONObjectOptJSONObject, "reason"), optionalString);
            }
            if (Intrinsics.f(optionalString, "invalid_api_key")) {
                return new g3(optionalString, request);
            }
            if (optionalString != null) {
                return new g(optionalString, request);
            }
            return null;
        }

        private e() {
        }
    }
}
