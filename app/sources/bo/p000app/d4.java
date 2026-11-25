package bo.p000app;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000fB!\b\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lbo/app/d4;", "Lbo/app/j;", "", "isNoneActionType", "Z", "x", "()Z", "Lbo/app/d1;", "eventType", "Lorg/json/JSONObject;", "eventData", "", "actionType", "<init>", "(Lbo/app/d1;Lorg/json/JSONObject;Ljava/lang/String;)V", "a", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final class d4 extends j {
    public static final a k = new a(null);
    private final boolean j;

    private d4(d1 d1Var, JSONObject jSONObject, String str) {
        super(d1Var, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
        this.j = Intrinsics.f(str, "ab_none");
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final boolean getJ() {
        return this.j;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¨\u0006\n"}, d2 = {"Lbo/app/d4$a;", "", "", "campaignId", "actionId", "actionType", "Lbo/app/w1;", "a", "<init>", "()V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final w1 a(String campaignId, String actionId, String actionType) throws JSONException {
            campaignId.getClass();
            actionId.getClass();
            actionType.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cid", campaignId);
            jSONObject.put("a", actionId);
            return new d4(d1.PUSH_ACTION_BUTTON_CLICKED, jSONObject, actionType, null);
        }

        private a() {
        }
    }

    public /* synthetic */ d4(d1 d1Var, JSONObject jSONObject, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(d1Var, jSONObject, str);
    }
}
