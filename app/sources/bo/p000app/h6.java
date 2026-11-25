package bo.p000app;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import defpackage.unh;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u00002\u00020\u0001:\u0001!B\u0011\b\u0014\u0012\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016R\u0014\u0010\n\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\tR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lbo/app/h6;", "Lbo/app/x2;", "Lbo/app/s2;", "event", "", "b", "Lorg/json/JSONObject;", "e", "x", "()Z", "isWithinTimeWindow", "w", "isPastStartDate", "v", "isNotExpired", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lbo/app/o2;", "scheduleConfig", "Lbo/app/o2;", "f", "()Lbo/app/o2;", "shouldPrefetchAssets", "Z", "m", "Lbo/app/e6;", "triggerMetadata", "Lbo/app/e6;", IntegerTokenConverter.CONVERTER_KEY, "()Lbo/app/e6;", "a", "(Lbo/app/e6;)V", "json", "<init>", "(Lorg/json/JSONObject;)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public abstract class h6 implements x2 {
    public static final a g = new a(null);
    private final String b;
    private final o2 c;
    private final boolean d;
    private e6 e;
    private final List<r2> f;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class b extends unh implements Function0<String> {
        final /* synthetic */ s2 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(s2 s2Var) {
            super(0);
            this.c = s2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Triggered action " + h6.this.getB() + " not eligible to be triggered by " + this.c.d() + " event. Current device time outside triggered action time window.";
        }
    }

    public h6(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        String string = jSONObject.getString("id");
        string.getClass();
        this.b = string;
        this.c = new s4(jSONObject);
        JSONArray jSONArray = jSONObject.getJSONArray("trigger_condition");
        if (jSONArray.length() > 0) {
            arrayList.addAll(f6.a.a(jSONArray));
        }
        this.d = jSONObject.optBoolean(LinkHeader.Rel.Prefetch, true);
    }

    private final boolean v() {
        return this.c.getC() == -1 || DateTimeUtils.nowInSeconds() < this.c.getC();
    }

    private final boolean w() {
        return this.c.getB() == -1 || DateTimeUtils.nowInSeconds() > this.c.getB();
    }

    private final boolean x() {
        return w() && v();
    }

    @Override // bo.p000app.x2
    public void a(e6 e6Var) {
        this.e = e6Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x003e A[RETURN] */
    @Override // bo.p000app.x2
    public boolean b(s2 event) {
        event.getClass();
        if (!x()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new b(event), 3, (Object) null);
            return false;
        }
        Iterator<r2> it = this.f.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().a(event)) {
                if (i != -1) {
                    return true;
                }
                return false;
            }
            i++;
        }
        i = -1;
        if (i != -1) {
            return true;
        }
        return false;
    }

    public JSONObject e() {
        try {
            JSONObject jsonKey = this.c.getJsonKey();
            if (jsonKey == null) {
                return null;
            }
            jsonKey.put("id", this.b);
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it = this.f.iterator();
            while (it.hasNext()) {
                jSONArray.put(((r2) it.next()).getJsonKey());
            }
            jsonKey.put("trigger_condition", jSONArray);
            jsonKey.put(LinkHeader.Rel.Prefetch, this.d);
            return jsonKey;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // bo.p000app.x2
    /* JADX INFO: renamed from: f, reason: from getter */
    public final o2 getC() {
        return this.c;
    }

    @Override // bo.p000app.x2
    /* JADX INFO: renamed from: getId, reason: from getter */
    public final String getB() {
        return this.b;
    }

    @Override // bo.p000app.x2
    /* JADX INFO: renamed from: i, reason: from getter */
    public e6 getE() {
        return this.e;
    }

    @Override // bo.p000app.x2
    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lbo/app/h6$a;", "", "", "ID", "Ljava/lang/String;", "PREFETCH", "TRIGGER_CONDITIONS", "<init>", "()V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }
}
