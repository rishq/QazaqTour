package bo.p000app;

import android.content.Context;
import android.content.SharedPreferences;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.appsflyer.AdRevenueScheme;
import com.braze.enums.Gender;
import com.braze.enums.NotificationSubscriptionType;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.braze.support.StringUtils;
import defpackage.coi;
import defpackage.unh;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB9\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000f2\b\u0010\u001e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001a\u0010\u0011J\u0017\u0010 \u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b \u0010\u0011J\u0017\u0010\"\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\"\u0010\u0011J\u0017\u0010\u001a\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b\u001a\u0010%J\u0017\u0010\u001d\u001a\u00020\u000f2\b\u0010&\u001a\u0004\u0018\u00010#¢\u0006\u0004\b\u001d\u0010%J\u0017\u0010(\u001a\u00020\u00152\b\u0010'\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b(\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\t2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b\u001a\u0010,J\r\u0010(\u001a\u00020\u000f¢\u0006\u0004\b(\u0010-J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\b\u001a\u00100J\u000f\u00101\u001a\u00020\u0002H\u0016¢\u0006\u0004\b1\u00102J\u001f\u0010\u001a\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u00022\u0006\u00104\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u00105J!\u0010\u001d\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010*H\u0007¢\u0006\u0004\b\u001d\u0010,J\u0017\u0010\u001d\u001a\u00020\u00152\u0006\u00106\u001a\u00020.H\u0002¢\u0006\u0004\b\u001d\u00107J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b\u0016\u0010,R.\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u00108\u001a\u0004\b\"\u00109\"\u0004\b1\u0010\u0011R\u0011\u0010;\u001a\u00020.8G¢\u0006\u0006\u001a\u0004\b\u0013\u0010:R\u0014\u0010<\u001a\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010:¨\u0006="}, d2 = {"Lbo/app/m6;", "Lbo/app/a;", "Lbo/app/x3;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lbo/app/j2;", "pushRegistrationDataProvider", "Lbo/app/v4;", "sdkEnablementProvider", "", "userId", "apiKey", "<init>", "(Landroid/content/Context;Lbo/app/j2;Lbo/app/v4;Ljava/lang/String;Ljava/lang/String;)V", "firstName", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)V", "lastName", "g", "email", "", "c", "(Ljava/lang/String;)Z", "Lcom/braze/enums/Gender;", "gender", "a", "(Lcom/braze/enums/Gender;)V", "dateString", "b", AdRevenueScheme.COUNTRY, "homeCity", "e", "language", "f", "Lcom/braze/enums/NotificationSubscriptionType;", "subscription", "(Lcom/braze/enums/NotificationSubscriptionType;)V", "pushNotificationSubscription", "phoneNumber", "h", Action.KEY_ATTRIBUTE, "", "value", "(Ljava/lang/String;Ljava/lang/Object;)Z", "()V", "Lorg/json/JSONObject;", "outboundJson", "(Lorg/json/JSONObject;)V", IntegerTokenConverter.CONVERTER_KEY, "()Lbo/app/x3;", "outboundObject", "isSuccessful", "(Lbo/app/x3;Z)V", "userObjectJson", "(Lorg/json/JSONObject;)Z", "Ljava/lang/String;", "()Ljava/lang/String;", "()Lorg/json/JSONObject;", "userObjectFromCache", "customAttributesObjectFromCache", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final class m6 extends bo.p000app.a<x3> {
    public static final a g = new a(null);
    private final j2 b;
    private final v4 c;
    private final SharedPreferences d;
    private final SharedPreferences e;
    private String f;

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
            return "No push token available to add to attributes object.";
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
            return "Couldn't add push token to outbound json";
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
            return "Could not create custom attributes json object from preferences";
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
            return "Failed to add merged custom attributes back to user object.";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class f extends unh implements Function0<String> {
        public static final f b = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Push token cache cleared.";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(Ljava/lang/String;)V"}, k = 3, mv = {1, 6, 0})
    public static final class g extends unh implements Function1<String, Unit> {
        public g() {
            super(1);
        }

        public final void a(String str) {
            str.getClass();
            m6.this.c("user_id", str);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class h extends unh implements Function0<String> {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(0);
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to load user object json from prefs with json string: " + this.b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class j extends unh implements Function0<String> {
        public static final j b = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "SDK is disabled. Not writing to user cache.";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class k extends unh implements Function0<String> {
        final /* synthetic */ String b;
        final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, Object obj) {
            super(0);
            this.b = str;
            this.c = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            StringBuilder sb = new StringBuilder("Could not write to custom attributes json object with key: [");
            sb.append(this.b);
            sb.append("] value: [");
            return coi.k(sb, this.c, ']');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class l extends unh implements Function0<String> {
        final /* synthetic */ String b;
        final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, Object obj) {
            super(0);
            this.b = str;
            this.c = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            StringBuilder sb = new StringBuilder("Failed to write to user object json from prefs with key: [");
            sb.append(this.b);
            sb.append("] value: [");
            return coi.k(sb, this.c, ']');
        }
    }

    public m6(Context context, j2 j2Var, v4 v4Var, String str, String str2) throws NoSuchAlgorithmException {
        context.getClass();
        j2Var.getClass();
        v4Var.getClass();
        this.b = j2Var;
        this.c = v4Var;
        this.f = str;
        String cacheFileSuffix = StringUtils.getCacheFileSuffix(context, str, str2);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.appboy.storage.user_cache.v3" + cacheFileSuffix, 0);
        sharedPreferences.getClass();
        this.d = sharedPreferences;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.braze.storage.user_cache.push_token_store" + cacheFileSuffix, 0);
        sharedPreferences2.getClass();
        this.e = sharedPreferences2;
    }

    private final boolean b(JSONObject userObjectJson) {
        if (this.c.a()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.W, (Throwable) null, j.b, 2, (Object) null);
            return false;
        }
        this.d.edit().putString("user_cache_attributes_object", userObjectJson.toString()).apply();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean c(String key, Object value) {
        Object obj;
        JSONObject jSONObjectG = g();
        if (value == null) {
            try {
                obj = JSONObject.NULL;
            } catch (JSONException e2) {
                BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, new l(key, value));
                return false;
            }
        } else {
            obj = value;
        }
        jSONObjectG.put(key, obj);
        return b(jSONObjectG);
    }

    private final JSONObject e() {
        JSONObject jSONObjectG = g();
        if (jSONObjectG.has("custom")) {
            try {
                JSONObject jSONObject = jSONObjectG.getJSONObject("custom");
                jSONObject.getClass();
                return jSONObject;
            } catch (JSONException e2) {
                BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, d.b);
            }
        }
        return new JSONObject();
    }

    @Override // bo.p000app.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(x3 outboundObject, boolean isSuccessful) {
        outboundObject.getClass();
        JSONObject b2 = outboundObject.getB();
        if (isSuccessful) {
            if (b2.has("push_token")) {
                this.e.edit().putString("push_token", b2.optString("push_token")).apply();
                return;
            }
            return;
        }
        JSONObject jSONObjectG = g();
        JSONObject jSONObjectPlus = JsonUtils.plus(b2, jSONObjectG);
        jSONObjectPlus.remove("push_token");
        JSONObject jSONObjectOptJSONObject = jSONObjectG.optJSONObject("custom");
        JSONObject jSONObjectOptJSONObject2 = b2.optJSONObject("custom");
        try {
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 != null) {
                jSONObjectPlus.put("custom", JsonUtils.plus(jSONObjectOptJSONObject2, jSONObjectOptJSONObject));
            } else {
                if (jSONObjectOptJSONObject == null) {
                    if (jSONObjectOptJSONObject2 != null) {
                        jSONObjectPlus.put("custom", jSONObjectOptJSONObject2);
                    }
                    this.d.edit().putString("user_cache_attributes_object", jSONObjectPlus.toString()).apply();
                }
                jSONObjectPlus.put("custom", jSONObjectOptJSONObject);
            }
        } catch (JSONException e2) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, e.b);
        }
        this.d.edit().putString("user_cache_attributes_object", jSONObjectPlus.toString()).apply();
    }

    public final synchronized void d(String firstName) {
        c("first_name", firstName);
    }

    public final synchronized void f(String language) {
        c("language", language);
    }

    public final JSONObject g() {
        String string = this.d.getString("user_cache_attributes_object", null);
        if (string == null) {
            return new JSONObject();
        }
        try {
            return new JSONObject(string);
        } catch (JSONException e2) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, new h(string));
            return new JSONObject();
        }
    }

    public final synchronized void h() {
        try {
            try {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, f.b, 2, (Object) null);
                this.e.edit().clear().apply();
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // bo.p000app.a
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public x3 d() {
        StringUtils.ifNonEmpty(this.f, new g());
        JSONObject jSONObjectG = g();
        a(jSONObjectG);
        this.d.edit().clear().apply();
        return new x3(jSONObjectG);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004¨\u0006\u0018"}, d2 = {"Lbo/app/m6$a;", "", "", "ATTRIBUTION_DATA_KEY", "Ljava/lang/String;", "BIRTHDAY_KEY", "COUNTRY_KEY", "CUSTOM_ATTRIBUTES_OBJECT_KEY", "EMAIL_KEY", "EMAIL_SUBSCRIPTION_KEY", "FIRST_NAME_KEY", "GENDER_KEY", "HOME_CITY_KEY", "LANGUAGE_KEY", "LAST_NAME_KEY", "PHONE_NUMBER_KEY", "PUSH_NOTIFICATION_SUBSCRIPTION_KEY", "PUSH_TOKEN_CACHE_FILE_PREFIX", "PUSH_TOKEN_KEY", "SERIALIZED_USER_OBJECT_JSON_KEY", "USER_CACHE_FILE_PREFIX_V3", "USER_ID_KEY", "<init>", "()V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getF() {
        return this.f;
    }

    public final synchronized boolean c(String email) {
        return c("email", email);
    }

    public final synchronized void e(String homeCity) {
        c("home_city", homeCity);
    }

    public final synchronized void i(String str) {
        this.f = str;
        c("user_id", str);
    }

    public final synchronized boolean h(String phoneNumber) {
        return c("phone", phoneNumber);
    }

    public final synchronized void g(String lastName) {
        c("last_name", lastName);
    }

    public final synchronized boolean b(String dateString) {
        dateString.getClass();
        return c("dob", dateString);
    }

    public final synchronized void b(NotificationSubscriptionType pushNotificationSubscription) {
        String jsonKey;
        if (pushNotificationSubscription != null) {
            try {
                jsonKey = pushNotificationSubscription.getValue();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            jsonKey = null;
        }
        c("push_subscribe", jsonKey);
    }

    public final boolean b(String key, Object value) {
        Object obj;
        key.getClass();
        JSONObject jSONObjectE = e();
        if (value == null) {
            try {
                obj = JSONObject.NULL;
            } catch (JSONException e2) {
                BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, new k(key, value));
                return false;
            }
        } else {
            obj = value;
        }
        jSONObjectE.put(key, obj);
        return c("custom", jSONObjectE);
    }

    public /* synthetic */ m6(Context context, j2 j2Var, v4 v4Var, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, j2Var, v4Var, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2);
    }

    public final synchronized void a(Gender gender) {
        String jsonKey;
        if (gender != null) {
            try {
                jsonKey = gender.getValue();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            jsonKey = null;
        }
        c("gender", jsonKey);
    }

    public final synchronized void a(String country) {
        c(AdRevenueScheme.COUNTRY, country);
    }

    public final synchronized void a(NotificationSubscriptionType subscription) {
        String jsonKey;
        if (subscription != null) {
            try {
                jsonKey = subscription.getValue();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            jsonKey = null;
        }
        c("email_subscribe", jsonKey);
    }

    public final synchronized boolean a(String key, Object value) {
        key.getClass();
        value.getClass();
        return b(key, value);
    }

    public final void a(JSONObject outboundJson) {
        outboundJson.getClass();
        try {
            String strA = this.b.a();
            try {
                if (strA == null) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, b.b, 3, (Object) null);
                    return;
                } else {
                    if (strA.equals(this.e.getString("push_token", null))) {
                        return;
                    }
                    outboundJson.put("push_token", strA);
                    return;
                }
            } catch (JSONException e2) {
                e = e2;
            }
        } catch (JSONException e3) {
            e = e3;
        }
        BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e, c.b);
    }
}
