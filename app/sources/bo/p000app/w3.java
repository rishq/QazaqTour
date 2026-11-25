package bo.p000app;

import com.braze.models.IPutIntoJson;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u0015\u0016B1\b\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0005R\u0014\u0010\f\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lbo/app/w3;", "Lcom/braze/models/IPutIntoJson;", "Lorg/json/JSONObject;", "Lbo/app/f2;", "v", "", "w", "y", "x", "z", "e", "()Z", "isEmpty", "", "userId", "containsRespondWithFeed", "containsRespondWithTriggers", "Lbo/app/v3;", "outboundConfigParams", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lbo/app/v3;)V", "a", "b", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final class w3 implements IPutIntoJson<JSONObject>, f2 {
    public static final b f = new b(null);
    private final String b;
    private final Boolean c;
    private final Boolean d;
    private final v3 e;

    private w3(String str, Boolean bool, Boolean bool2, v3 v3Var) {
        this.b = str;
        this.c = bool;
        this.d = bool2;
        this.e = v3Var;
    }

    @Override // bo.p000app.f2
    public boolean e() throws JSONException {
        v3 v3Var;
        JSONObject key = getKey();
        if (key.length() == 0) {
            return true;
        }
        if (this.c == null && this.d == null && (v3Var = this.e) != null) {
            return v3Var.e();
        }
        if (key.length() == 1) {
            return key.has("user_id");
        }
        return false;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public JSONObject getKey() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.b;
        if (str != null && str.length() != 0) {
            jSONObject.put("user_id", this.b);
        }
        Boolean bool = this.c;
        if (bool != null) {
            jSONObject.put("feed", bool.booleanValue());
        }
        Boolean bool2 = this.d;
        if (bool2 != null) {
            jSONObject.put("triggers", bool2.booleanValue());
        }
        v3 v3Var = this.e;
        if (v3Var != null) {
            jSONObject.put("config", v3Var.getJsonObject());
        }
        return jSONObject;
    }

    public final boolean w() {
        return this.e != null;
    }

    public final boolean x() {
        return this.c != null;
    }

    public final boolean y() {
        return this.d != null;
    }

    public final boolean z() {
        String str = this.b;
        return !(str == null || str.length() == 0);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lbo/app/w3$b;", "", "", "RESPOND_WITH_CONFIG_KEY", "Ljava/lang/String;", "RESPOND_WITH_FEED_KEY", "RESPOND_WITH_TRIGGERS_KEY", "USER_ID_KEY", "<init>", "()V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u0004\u001a\u00020\u0000J\u0006\u0010\u0005\u001a\u00020\u0000J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\b\u001a\u00020\tR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\b\u0010\r¨\u0006\u0013"}, d2 = {"Lbo/app/w3$a;", "", "", "userId", "b", "c", "Lbo/app/v3;", "outboundConfigParams", "a", "Lbo/app/w3;", "Ljava/lang/String;", "getUserId", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "", "containsRespondWithFeed", "containsRespondWithTriggers", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lbo/app/v3;)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private String a;
        private Boolean b;
        private Boolean c;
        private v3 d;

        public /* synthetic */ a(String str, Boolean bool, Boolean bool2, v3 v3Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : bool2, (i & 8) != 0 ? null : v3Var);
        }

        public final w3 a() {
            return new w3(this.a, this.b, this.c, this.d, null);
        }

        public final a b() {
            this.b = Boolean.TRUE;
            return this;
        }

        public final a c() {
            this.c = Boolean.TRUE;
            return this;
        }

        public final a b(String userId) {
            this.a = userId;
            return this;
        }

        public final a a(v3 outboundConfigParams) {
            outboundConfigParams.getClass();
            this.d = outboundConfigParams;
            return this;
        }

        public final void a(String str) {
            this.a = str;
        }

        public a(String str, Boolean bool, Boolean bool2, v3 v3Var) {
            this.a = str;
            this.b = bool;
            this.c = bool2;
            this.d = v3Var;
        }
    }

    public /* synthetic */ w3(String str, Boolean bool, Boolean bool2, v3 v3Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bool, bool2, v3Var);
    }
}
