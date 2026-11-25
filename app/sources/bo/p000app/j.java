package bo.p000app;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.appsflyer.AppsFlyerProperties;
import com.braze.enums.inappmessage.InAppMessageFailureType;
import com.braze.models.IBrazeLocation;
import com.braze.models.inappmessage.MessageButton;
import com.braze.models.outgoing.BrazeProperties;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.JsonUtils;
import defpackage.dgh;
import defpackage.k530;
import defpackage.khl;
import defpackage.ndx;
import defpackage.onh;
import defpackage.rr4;
import defpackage.sdx;
import defpackage.tos;
import defpackage.unh;
import defpackage.uos;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u00002\u00020\u0001:\u0001\"B-\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b.\u0010/BG\b\u0016\u0012\u0006\u00100\u001a\u00020\f\u0012\b\b\u0002\u00101\u001a\u00020\u0002\u0012\b\b\u0002\u00102\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0004\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b.\u00103J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR/\u0010$\u001a\u0004\u0018\u00010\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010#R/\u0010*\u001a\u0004\u0018\u00010%2\b\u0010\u001e\u001a\u0004\u0018\u00010%8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010 \u001a\u0004\b'\u0010(\"\u0004\b\"\u0010)R\u0014\u0010-\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u00064"}, d2 = {"Lbo/app/j;", "Lbo/app/w1;", "Lorg/json/JSONObject;", "e", "", "toString", "", "other", "", "equals", "", "hashCode", "Lbo/app/d1;", LinkHeader.Parameters.Type, "Lbo/app/d1;", "j", "()Lbo/app/d1;", "data", "Lorg/json/JSONObject;", "k", "()Lorg/json/JSONObject;", "", "timestampSeconds", "D", "v", "()D", "uniqueIdentifier", "Ljava/lang/String;", "r", "()Ljava/lang/String;", "<set-?>", "userId$delegate", "Lbo/app/f3;", "w", "a", "(Ljava/lang/String;)V", "userId", "Lbo/app/e5;", "sessionId$delegate", "n", "()Lbo/app/e5;", "(Lbo/app/e5;)V", "sessionId", DateTokenConverter.CONVERTER_KEY, "()Z", "isNonPersistable", "<init>", "(Lbo/app/d1;Lorg/json/JSONObject;DLjava/lang/String;)V", "eventType", "eventData", "eventTimeInSeconds", "(Lbo/app/d1;Lorg/json/JSONObject;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public class j implements w1 {
    public static final a h;
    static final /* synthetic */ dgh[] i;
    private final d1 b;
    private final JSONObject c;
    private final double d;
    private final String e;
    private final f3 f;
    private final f3 g;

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
            return "Caught exception creating Braze event json";
        }
    }

    static {
        khl khlVar = new khl(j.class, "userId", "getUserId()Ljava/lang/String;", 0);
        uos uosVar = tos.a;
        i = new dgh[]{uosVar.f(khlVar), rr4.c(j.class, "sessionId", "getSessionId()Lcom/braze/models/SessionId;", 0, uosVar)};
        h = new a(null);
    }

    public j(d1 d1Var, JSONObject jSONObject, double d, String str) {
        d1Var.getClass();
        jSONObject.getClass();
        str.getClass();
        this.b = d1Var;
        this.c = jSONObject;
        this.d = d;
        this.e = str;
        this.f = new f3();
        this.g = new f3();
        if (d1Var != d1.UNKNOWN) {
            return;
        }
        k530.l("Event type cannot be unknown.");
        throw null;
    }

    @Override // bo.p000app.w1
    public final void a(String str) {
        this.f.setValue(this, i[0], str);
    }

    @Override // bo.p000app.w1
    public boolean d() {
        return this.b == d1.INTERNAL_ERROR && getC().optBoolean("nop", false);
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public JSONObject getB() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.b.getJsonObject());
            jSONObject.put("data", getC());
            jSONObject.put(RtspHeaders.Values.TIME, getD());
            String strW = w();
            if (strW != null && strW.length() != 0) {
                jSONObject.put("user_id", w());
            }
            e5 e5VarN = n();
            if (e5VarN != null) {
                jSONObject.put("session_id", e5VarN.getJsonObject());
            }
            return jSONObject;
        } catch (JSONException e) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e, b.b);
            return jSONObject;
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !getClass().equals(other.getClass())) {
            return false;
        }
        return Intrinsics.f(getE(), ((j) other).getE());
    }

    public int hashCode() {
        return getE().hashCode();
    }

    @Override // bo.p000app.w1
    /* JADX INFO: renamed from: j, reason: from getter */
    public final d1 getB() {
        return this.b;
    }

    @Override // bo.p000app.w1
    /* JADX INFO: renamed from: k, reason: from getter */
    public JSONObject getC() {
        return this.c;
    }

    @Override // bo.p000app.w1
    public final e5 n() {
        return (e5) this.g.getValue(this, i[1]);
    }

    @Override // bo.p000app.w1
    /* JADX INFO: renamed from: r, reason: from getter */
    public String getE() {
        return this.e;
    }

    public String toString() {
        return p();
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public double getD() {
        return this.d;
    }

    public final String w() {
        return (String) this.f.getValue(this, i[0]);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ=\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\u0011J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\t\u0010\u0014J-\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\t\u0010\u001bJ!\u0010\u001e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u0004\u0018\u00010\b2\u0006\u0010 \u001a\u00020\u0004H\u0007¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u0004\u0018\u00010\b2\u0006\u0010 \u001a\u00020\u0004H\u0007¢\u0006\u0004\b#\u0010\"J\u0019\u0010$\u001a\u0004\u0018\u00010\b2\u0006\u0010 \u001a\u00020\u0004H\u0007¢\u0006\u0004\b$\u0010\"J\u0019\u0010%\u001a\u0004\u0018\u00010\b2\u0006\u0010 \u001a\u00020\u0004H\u0007¢\u0006\u0004\b%\u0010\"J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010 \u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\"J\u0019\u0010&\u001a\u0004\u0018\u00010\b2\u0006\u0010 \u001a\u00020\u0004H\u0007¢\u0006\u0004\b&\u0010\"J\u0019\u0010(\u001a\u0004\u0018\u00010\b2\u0006\u0010'\u001a\u00020\u0004H\u0007¢\u0006\u0004\b(\u0010\"J\u0019\u0010)\u001a\u0004\u0018\u00010\b2\u0006\u0010'\u001a\u00020\u0004H\u0007¢\u0006\u0004\b)\u0010\"J\u0019\u0010\u001e\u001a\u0004\u0018\u00010\b2\u0006\u0010'\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\"J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010'\u001a\u00020\u00042\u0006\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b\t\u0010,J!\u0010$\u001a\u0004\u0018\u00010\b2\u0006\u0010'\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0004H\u0007¢\u0006\u0004\b$\u0010\u001fJ!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010'\u001a\u00020\u00042\u0006\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\b\t\u00100J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\t\u00101J\u0019\u00103\u001a\u0004\u0018\u00010\b2\u0006\u00102\u001a\u00020\u0004H\u0007¢\u0006\u0004\b3\u0010\"J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u00104\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\t\u00106J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u00107\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\u001fJ!\u0010!\u001a\u0004\u0018\u00010\b2\u0006\u00107\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0004H\u0007¢\u0006\u0004\b!\u0010\u001fJ+\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u00107\u001a\u00020\u00042\u0010\u00108\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u000109H\u0007¢\u0006\u0004\b\t\u0010:J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\t\u0010;J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010=\u001a\u00020<H\u0007¢\u0006\u0004\b\t\u0010>J)\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u00107\u001a\u00020\u00042\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020?H\u0007¢\u0006\u0004\b\t\u0010BJ!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u00107\u001a\u00020\u00042\u0006\u0010D\u001a\u00020CH\u0007¢\u0006\u0004\b\t\u0010EJ!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010F\u001a\u00020\u00042\u0006\u0010H\u001a\u00020GH\u0007¢\u0006\u0004\b\t\u0010IJ!\u0010#\u001a\u0004\u0018\u00010\b2\u0006\u0010J\u001a\u00020\u00042\u0006\u0010K\u001a\u00020\u0004H\u0007¢\u0006\u0004\b#\u0010\u001fJ!\u0010%\u001a\u0004\u0018\u00010\b2\u0006\u0010L\u001a\u00020\u00042\u0006\u0010M\u001a\u00020\u0004H\u0007¢\u0006\u0004\b%\u0010\u001fJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\t\u0010NJ3\u0010\t\u001a\u00020C2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.H\u0001¢\u0006\u0004\b\t\u0010OJ\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\b0PH\u0002¢\u0006\u0004\b\t\u0010RR\u0014\u0010S\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010U\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006W"}, d2 = {"Lbo/app/j$a;", "", "<init>", "()V", "", "eventName", "Lcom/braze/models/outgoing/BrazeProperties;", "properties", "Lbo/app/w1;", "a", "(Ljava/lang/String;Lcom/braze/models/outgoing/BrazeProperties;)Lbo/app/w1;", "productId", AppsFlyerProperties.CURRENCY_CODE, "Ljava/math/BigDecimal;", "price", "", "quantity", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;ILcom/braze/models/outgoing/BrazeProperties;)Lbo/app/w1;", "Lcom/braze/models/IBrazeLocation;", "location", "(Lcom/braze/models/IBrazeLocation;)Lbo/app/w1;", "", "throwable", "Lbo/app/e5;", "sessionId", "", "shouldPersist", "(Ljava/lang/Throwable;Lbo/app/e5;Z)Lbo/app/w1;", "alias", onh.MAP_MARKER_TYPE, "g", "(Ljava/lang/String;Ljava/lang/String;)Lbo/app/w1;", "cardId", "f", "(Ljava/lang/String;)Lbo/app/w1;", "e", DateTokenConverter.CONVERTER_KEY, "b", "c", "triggerId", "h", IntegerTokenConverter.CONVERTER_KEY, "Lcom/braze/models/inappmessage/MessageButton;", "messageButton", "(Ljava/lang/String;Lcom/braze/models/inappmessage/MessageButton;)Lbo/app/w1;", "buttonId", "Lcom/braze/enums/inappmessage/InAppMessageFailureType;", "inAppMessageFailureType", "(Ljava/lang/String;Lcom/braze/enums/inappmessage/InAppMessageFailureType;)Lbo/app/w1;", "()Lbo/app/w1;", "name", "j", "customUserAttributeKey", "incrementValue", "(Ljava/lang/String;I)Lbo/app/w1;", Action.KEY_ATTRIBUTE, "value", "", "(Ljava/lang/String;[Ljava/lang/String;)Lbo/app/w1;", "(Lbo/app/e5;)Lbo/app/w1;", "", "sessionDurationSeconds", "(J)Lbo/app/w1;", "", "latitude", "longitude", "(Ljava/lang/String;DD)Lbo/app/w1;", "Lorg/json/JSONObject;", "json", "(Ljava/lang/String;Lorg/json/JSONObject;)Lbo/app/w1;", "subscriptionGroupId", "Lbo/app/o5;", "subscriptionGroupStatus", "(Ljava/lang/String;Lbo/app/o5;)Lbo/app/w1;", "campaignId", "pageId", "serializedEvent", "uniqueIdentifier", "(Ljava/lang/Throwable;)Ljava/lang/String;", "(Ljava/lang/String;Ljava/lang/String;Lcom/braze/enums/inappmessage/InAppMessageFailureType;)Lorg/json/JSONObject;", "Lkotlin/Function0;", "block", "(Lkotlin/jvm/functions/Function0;)Lbo/app/w1;", "MAX_STACK_TRACE_STRING_LENGTH", "I", "SHOULD_NOT_BE_PERSISTED_KEY", "Ljava/lang/String;", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {

        /* JADX INFO: renamed from: bo.app.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class C0018a extends unh implements Function0<w1> {
            final /* synthetic */ String b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0018a(String str, String str2) {
                super(0);
                this.b = str;
                this.c = str2;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put(Action.KEY_ATTRIBUTE, this.b).put("value", this.c);
                d1 d1Var = d1.ADD_TO_CUSTOM_ATTRIBUTE_ARRAY;
                jSONObjectPut.getClass();
                return new j(d1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class a0 extends unh implements Function0<w1> {
            final /* synthetic */ long b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a0(long j) {
                super(0);
                this.b = j;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put(DateTokenConverter.CONVERTER_KEY, this.b);
                d1 d1Var = d1.SESSION_END;
                jSONObjectPut.getClass();
                return new j(d1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class b extends unh implements Function0<w1> {
            final /* synthetic */ String b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, String str2) {
                super(0);
                this.b = str;
                this.c = str2;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject(this.b);
                String string = jSONObject.getString("name");
                d1.a aVar = d1.c;
                string.getClass();
                d1 d1VarA = aVar.a(string);
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                double d = jSONObject.getDouble(RtspHeaders.Values.TIME);
                String optionalString = JsonUtils.getOptionalString(jSONObject, "user_id");
                String optionalString2 = JsonUtils.getOptionalString(jSONObject, "session_id");
                jSONObject2.getClass();
                return new j(d1VarA, jSONObject2, d, this.c, optionalString, optionalString2);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class b0 extends unh implements Function0<w1> {
            final /* synthetic */ e5 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b0(e5 e5Var) {
                super(0);
                this.b = e5Var;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() {
                j jVar = new j(d1.SESSION_START, (JSONObject) null, 0.0d, (String) null, 14, (DefaultConstructorMarker) null);
                jVar.a(this.b);
                return jVar;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class c extends unh implements Function0<w1> {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(0);
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(this.b);
                jSONObject.put("ids", jSONArray);
                return new j(d1.CONTENT_CARDS_CLICK, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class c0 extends unh implements Function0<w1> {
            final /* synthetic */ String b;
            final /* synthetic */ String[] c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c0(String str, String[] strArr) {
                super(0);
                this.b = str;
                this.c = strArr;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Action.KEY_ATTRIBUTE, this.b);
                String[] strArr = this.c;
                if (strArr == null) {
                    jSONObject.put("value", JSONObject.NULL);
                } else {
                    jSONObject.put("value", JsonUtils.constructJsonArray(strArr));
                }
                return new j(d1.SET_CUSTOM_ATTRIBUTE_ARRAY, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class d extends unh implements Function0<w1> {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str) {
                super(0);
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(this.b);
                jSONObject.put("ids", jSONArray);
                return new j(d1.CONTENT_CARDS_CONTROL_IMPRESSION, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class d0 extends unh implements Function0<w1> {
            final /* synthetic */ String b;
            final /* synthetic */ o5 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d0(String str, o5 o5Var) {
                super(0);
                this.b = str;
                this.c = o5Var;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("group_id", this.b).put("status", this.c.getJsonObject());
                d1 d1Var = d1.SUBSCRIPTION_GROUP_UPDATE;
                jSONObjectPut.getClass();
                return new j(d1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class e extends unh implements Function0<w1> {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(String str) {
                super(0);
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(this.b);
                jSONObject.put("ids", jSONArray);
                return new j(d1.CONTENT_CARDS_DISMISS, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class e0 extends unh implements Function0<w1> {
            final /* synthetic */ String b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e0(String str, String str2) {
                super(0);
                this.b = str;
                this.c = str2;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("a", this.b).put("l", this.c);
                d1 d1Var = d1.USER_ALIAS;
                jSONObjectPut.getClass();
                return new j(d1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class f extends unh implements Function0<w1> {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(String str) {
                super(0);
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(this.b);
                jSONObject.put("ids", jSONArray);
                return new j(d1.CONTENT_CARDS_IMPRESSION, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
        public static final class f0 extends unh implements Function0<String> {
            public static final f0 b = new f0();

            public f0() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Failed to create event";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class g extends unh implements Function0<w1> {
            final /* synthetic */ String b;
            final /* synthetic */ BrazeProperties c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(String str, BrazeProperties brazeProperties) {
                super(0);
                this.b = str;
                this.c = brazeProperties;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("n", this.b);
                BrazeProperties brazeProperties = this.c;
                if (brazeProperties != null && brazeProperties.getSize() > 0) {
                    jSONObjectPut.put("p", this.c.getB());
                }
                d1 d1Var = d1.CUSTOM_EVENT;
                jSONObjectPut.getClass();
                return new j(d1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class h extends unh implements Function0<w1> {
            final /* synthetic */ Throwable b;
            final /* synthetic */ e5 c;
            final /* synthetic */ boolean d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(Throwable th, e5 e5Var, boolean z) {
                super(0);
                this.b = th;
                this.c = e5Var;
                this.d = z;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException, IOException {
                String str;
                StringBuilder sb = new StringBuilder("\n                original_sdk_version: 24.3.0\n                exception_class: ");
                sb.append(this.b.getClass().getName());
                sb.append("\n                available_cpus: ");
                sb.append(Runtime.getRuntime().availableProcessors());
                sb.append("\n                ");
                e5 e5Var = this.c;
                if (e5Var != null) {
                    str = "session_id: " + e5Var;
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append("\n                ");
                sb.append(j.h.a(this.b));
                sb.append("\n            ");
                JSONObject jSONObjectPut = new JSONObject().put("e", ndx.c(sb.toString()));
                if (!this.d) {
                    jSONObjectPut.put("nop", true);
                }
                d1 d1Var = d1.INTERNAL_ERROR;
                jSONObjectPut.getClass();
                return new j(d1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class i extends unh implements Function0<w1> {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(String str) {
                super(0);
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(this.b);
                jSONObject.put("ids", jSONArray);
                return new j(d1.NEWS_FEED_CARD_CLICK, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: renamed from: bo.app.j$a$j, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class C0019j extends unh implements Function0<w1> {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0019j(String str) {
                super(0);
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(this.b);
                jSONObject.put("ids", jSONArray);
                return new j(d1.NEWS_FEED_CARD_IMPRESSION, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class l extends unh implements Function0<w1> {
            final /* synthetic */ String b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(String str, String str2) {
                super(0);
                this.b = str;
                this.c = str2;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() {
                String str = null;
                return new j(d1.INAPP_MESSAGE_BUTTON_CLICK, a.a(j.h, this.b, this.c, null, 4, null), 0.0d, str, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class m extends unh implements Function0<w1> {
            final /* synthetic */ String b;
            final /* synthetic */ MessageButton c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m(String str, MessageButton messageButton) {
                super(0);
                this.b = str;
                this.c = messageButton;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() {
                String str = null;
                return new j(d1.INAPP_MESSAGE_BUTTON_CLICK, a.a(j.h, this.b, this.c.getStringId(), null, 4, null), 0.0d, str, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class n extends unh implements Function0<w1> {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public n(String str) {
                super(0);
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() {
                String str = null;
                return new j(d1.INAPP_MESSAGE_CLICK, a.a(j.h, this.b, null, null, 6, null), 0.0d, str, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class o extends unh implements Function0<w1> {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public o(String str) {
                super(0);
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() {
                String str = null;
                return new j(d1.INAPP_MESSAGE_CONTROL_IMPRESSION, a.a(j.h, this.b, null, null, 6, null), 0.0d, str, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class p extends unh implements Function0<w1> {
            final /* synthetic */ String b;
            final /* synthetic */ InAppMessageFailureType c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public p(String str, InAppMessageFailureType inAppMessageFailureType) {
                super(0);
                this.b = str;
                this.c = inAppMessageFailureType;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() {
                return new j(d1.INAPP_MESSAGE_DISPLAY_FAILURE, a.a(j.h, this.b, null, this.c, 2, null), 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class q extends unh implements Function0<w1> {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public q(String str) {
                super(0);
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() {
                String str = null;
                return new j(d1.INAPP_MESSAGE_IMPRESSION, a.a(j.h, this.b, null, null, 6, null), 0.0d, str, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class r extends unh implements Function0<w1> {
            final /* synthetic */ String b;
            final /* synthetic */ int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public r(String str, int i) {
                super(0);
                this.b = str;
                this.c = i;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put(Action.KEY_ATTRIBUTE, this.b).put("value", this.c);
                d1 d1Var = d1.INCREMENT;
                jSONObjectPut.getClass();
                return new j(d1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class s extends unh implements Function0<w1> {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public s(String str) {
                super(0);
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("n", this.b);
                d1 d1Var = d1.INTERNAL;
                jSONObjectPut.getClass();
                return new j(d1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class t extends unh implements Function0<w1> {
            final /* synthetic */ String b;
            final /* synthetic */ double c;
            final /* synthetic */ double d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public t(String str, double d, double d2) {
                super(0);
                this.b = str;
                this.c = d;
                this.d = d2;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put(Action.KEY_ATTRIBUTE, this.b).put("latitude", this.c).put("longitude", this.d);
                d1 d1Var = d1.LOCATION_CUSTOM_ATTRIBUTE_ADD;
                jSONObjectPut.getClass();
                return new j(d1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class v extends unh implements Function0<w1> {
            public v(IBrazeLocation iBrazeLocation) {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() {
                d1.a aVar = d1.c;
                throw null;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class w extends unh implements Function0<w1> {
            final /* synthetic */ String b;
            final /* synthetic */ JSONObject c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public w(String str, JSONObject jSONObject) {
                super(0);
                this.b = str;
                this.c = jSONObject;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put(Action.KEY_ATTRIBUTE, this.b).put("value", this.c);
                d1 d1Var = d1.NESTED_CUSTOM_ATTRIBUTE_MERGE;
                jSONObjectPut.getClass();
                return new j(d1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class x extends unh implements Function0<w1> {
            final /* synthetic */ BrazeProperties b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ BigDecimal e;
            final /* synthetic */ int f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public x(BrazeProperties brazeProperties, String str, String str2, BigDecimal bigDecimal, int i) {
                super(0);
                this.b = brazeProperties;
                this.c = str;
                this.d = str2;
                this.e = bigDecimal;
                this.f = i;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                String str = this.c;
                String str2 = this.d;
                BigDecimal bigDecimal = this.e;
                int i = this.f;
                jSONObject.put("pid", str);
                jSONObject.put("c", str2);
                jSONObject.put("p", q3.a(bigDecimal).doubleValue());
                jSONObject.put("q", i);
                BrazeProperties brazeProperties = this.b;
                if (brazeProperties != null && brazeProperties.getSize() > 0) {
                    jSONObject.put("pr", this.b.getB());
                }
                return new j(d1.PURCHASE, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class y extends unh implements Function0<w1> {
            final /* synthetic */ String b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public y(String str, String str2) {
                super(0);
                this.b = str;
                this.c = str2;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("cid", this.b).put("a", this.c);
                d1 d1Var = d1.PUSH_STORY_PAGE_CLICK;
                jSONObjectPut.getClass();
                return new j(d1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbo/app/w1;", "a", "()Lbo/app/w1;"}, k = 3, mv = {1, 6, 0})
        public static final class z extends unh implements Function0<w1> {
            final /* synthetic */ String b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public z(String str, String str2) {
                super(0);
                this.b = str;
                this.c = str2;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w1 invoke() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put(Action.KEY_ATTRIBUTE, this.b).put("value", this.c);
                d1 d1Var = d1.REMOVE_FROM_CUSTOM_ATTRIBUTE_ARRAY;
                jSONObjectPut.getClass();
                return new j(d1Var, jSONObjectPut, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JSONObject a(String triggerId, String buttonId, InAppMessageFailureType inAppMessageFailureType) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            if (triggerId != null && triggerId.length() != 0) {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(triggerId);
                jSONObject.put("trigger_ids", jSONArray);
            }
            if (buttonId != null && buttonId.length() != 0) {
                jSONObject.put("bid", buttonId);
            }
            if (inAppMessageFailureType != null) {
                jSONObject.put("error_code", inAppMessageFailureType.getB());
            }
            return jSONObject;
        }

        public final w1 b(String serializedEvent, String uniqueIdentifier) {
            serializedEvent.getClass();
            uniqueIdentifier.getClass();
            return a(new b(serializedEvent, uniqueIdentifier));
        }

        public final w1 c(String cardId) {
            cardId.getClass();
            return a(new e(cardId));
        }

        public final w1 d(String triggerId, String buttonId) {
            triggerId.getClass();
            buttonId.getClass();
            return a(new l(triggerId, buttonId));
        }

        public final w1 e(String campaignId, String pageId) {
            campaignId.getClass();
            pageId.getClass();
            return a(new y(campaignId, pageId));
        }

        public final w1 f(String key, String value) {
            key.getClass();
            value.getClass();
            return a(new z(key, value));
        }

        public final w1 g(String alias, String label) {
            alias.getClass();
            label.getClass();
            return a(new e0(alias, label));
        }

        public final w1 h(String triggerId) {
            triggerId.getClass();
            return a(new o(triggerId));
        }

        public final w1 i(String triggerId) {
            triggerId.getClass();
            return a(new q(triggerId));
        }

        public final w1 j(String name) {
            name.getClass();
            return a(new s(name));
        }

        private a() {
        }

        public final w1 b(String cardId) {
            cardId.getClass();
            return a(new d(cardId));
        }

        public final w1 d(String cardId) {
            cardId.getClass();
            return a(new f(cardId));
        }

        public final w1 e(String cardId) {
            cardId.getClass();
            return a(new i(cardId));
        }

        public final w1 f(String cardId) {
            cardId.getClass();
            return a(new C0019j(cardId));
        }

        public final w1 g(String triggerId) {
            triggerId.getClass();
            return a(new n(triggerId));
        }

        public final w1 a(String productId, String currencyCode, BigDecimal price, int quantity, BrazeProperties properties) {
            productId.getClass();
            currencyCode.getClass();
            price.getClass();
            return a(new x(properties, productId, currencyCode, price, quantity));
        }

        public final w1 a(IBrazeLocation location) {
            location.getClass();
            return a(new v(location));
        }

        public final w1 a(Throwable throwable, e5 sessionId, boolean shouldPersist) {
            throwable.getClass();
            return a(new h(throwable, sessionId, shouldPersist));
        }

        public final w1 a(String cardId) {
            cardId.getClass();
            return a(new c(cardId));
        }

        public final w1 a(String triggerId, MessageButton messageButton) {
            triggerId.getClass();
            messageButton.getClass();
            return a(new m(triggerId, messageButton));
        }

        public final w1 a(String triggerId, InAppMessageFailureType inAppMessageFailureType) {
            triggerId.getClass();
            inAppMessageFailureType.getClass();
            return a(new p(triggerId, inAppMessageFailureType));
        }

        public final w1 a() {
            return j("feed_displayed");
        }

        public final w1 a(String customUserAttributeKey, int incrementValue) {
            customUserAttributeKey.getClass();
            return a(new r(customUserAttributeKey, incrementValue));
        }

        public final w1 a(String key, String value) {
            key.getClass();
            value.getClass();
            return a(new C0018a(key, value));
        }

        public final w1 a(String key, String[] value) {
            key.getClass();
            return a(new c0(key, value));
        }

        public final w1 a(e5 sessionId) {
            sessionId.getClass();
            return a(new b0(sessionId));
        }

        public final w1 a(long sessionDurationSeconds) {
            return a(new a0(sessionDurationSeconds));
        }

        public final w1 a(String key, double latitude, double longitude) {
            key.getClass();
            return a(new t(key, latitude, longitude));
        }

        public final w1 a(String key, JSONObject json) {
            key.getClass();
            json.getClass();
            return a(new w(key, json));
        }

        public final w1 a(String subscriptionGroupId, o5 subscriptionGroupStatus) {
            subscriptionGroupId.getClass();
            subscriptionGroupStatus.getClass();
            return a(new d0(subscriptionGroupId, subscriptionGroupStatus));
        }

        public final String a(Throwable throwable) {
            throwable.getClass();
            StringWriter stringWriter = new StringWriter();
            throwable.printStackTrace(new PrintWriter(stringWriter));
            String string = stringWriter.toString();
            string.getClass();
            return sdx.J(Level.TRACE_INT, string);
        }

        public static /* synthetic */ JSONObject a(a aVar, String str, String str2, InAppMessageFailureType inAppMessageFailureType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = null;
            }
            if ((i2 & 2) != 0) {
                str2 = null;
            }
            if ((i2 & 4) != 0) {
                inAppMessageFailureType = null;
            }
            return aVar.a(str, str2, inAppMessageFailureType);
        }

        public final w1 a(String eventName, BrazeProperties properties) {
            eventName.getClass();
            return a(new g(eventName, properties));
        }

        private final w1 a(Function0<? extends w1> block) {
            try {
                return (w1) block.invoke();
            } catch (Exception e2) {
                BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, f0.b);
                return null;
            }
        }
    }

    @Override // bo.p000app.w1
    public final void a(e5 e5Var) {
        this.g.setValue(this, i[1], e5Var);
    }

    public /* synthetic */ j(d1 d1Var, JSONObject jSONObject, double d, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(d1Var, (i2 & 2) != 0 ? new JSONObject() : jSONObject, (i2 & 4) != 0 ? DateTimeUtils.nowInSecondsPrecise() : d, (i2 & 8) != 0 ? rr4.f() : str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(d1 d1Var, JSONObject jSONObject, double d, String str, String str2, String str3) {
        this(d1Var, jSONObject, d, str);
        d1Var.getClass();
        jSONObject.getClass();
        str.getClass();
        a(str2);
        a(str3 != null ? e5.d.a(str3) : null);
    }
}
