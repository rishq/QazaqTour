package bo.p000app;

import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import defpackage.myh;
import defpackage.ndx;
import defpackage.unh;
import defpackage.v2y;
import defpackage.xvh;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004JK\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\u0002`\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0010\u0010\u0015JE\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\u0002`\t2\u0006\u0010\f\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0016JW\u0010\u0010\u001a \u0012\u0004\u0012\u00020\r\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\u0002`\t0\u00182\u0006\u0010\u0006\u001a\u00020\u00052\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\u0002`\t2\u0006\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0019¨\u0006\u001a"}, d2 = {"Lbo/app/i3;", "Lbo/app/h2;", "httpConnector", "<init>", "(Lbo/app/h2;)V", "Lbo/app/r4;", "requestTarget", "", "", "Lcom/braze/communication/HttpHeaders;", "requestHeaders", "Lxvh;", "requestIdentifier", "Lorg/json/JSONObject;", "jsonParams", "", "a", "(Lbo/app/r4;Ljava/util/Map;Lxvh;Lorg/json/JSONObject;)V", "result", "", "timeInMillis", "(Lorg/json/JSONObject;Lxvh;J)V", "(Lbo/app/r4;Ljava/util/Map;Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;", "payload", "Lkotlin/Pair;", "(Lbo/app/r4;Ljava/util/Map;Lorg/json/JSONObject;)Lkotlin/Pair;", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final class i3 implements h2 {
    private final h2 a;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class a extends unh implements Function0<String> {
        final /* synthetic */ r4 b;
        final /* synthetic */ Map<String, String> c;
        final /* synthetic */ JSONObject d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(r4 r4Var, Map<String, String> map, JSONObject jSONObject) {
            super(0);
            this.b = r4Var;
            this.c = map;
            this.d = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return u1.a(this.b, this.c, this.d);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class b extends unh implements Function0<String> {
        final /* synthetic */ r4 c;
        final /* synthetic */ Map<String, String> d;
        final /* synthetic */ xvh e;
        final /* synthetic */ JSONObject f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(r4 r4Var, Map<String, String> map, xvh xvhVar, JSONObject jSONObject) {
            super(0);
            this.c = r4Var;
            this.d = map;
            this.e = xvhVar;
            this.f = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return i3.this.a(this.c, this.d, (String) this.e.getValue(), this.f);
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
            return "Exception while logging request: ";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class d extends unh implements Function0<String> {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ xvh c;
        final /* synthetic */ long d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(JSONObject jSONObject, xvh xvhVar, long j) {
            super(0);
            this.b = jSONObject;
            this.c = xvhVar;
            this.d = j;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            String prettyPrintedString;
            JSONObject jSONObject = this.b;
            if (jSONObject == null || (prettyPrintedString = JsonUtils.getPrettyPrintedString(jSONObject)) == null) {
                prettyPrintedString = "none";
            }
            return "Result(id = " + ((String) this.c.getValue()) + " time = " + this.d + "ms)\n" + prettyPrintedString;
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
            return "Exception while logging result: ";
        }
    }

    public i3(h2 h2Var) {
        h2Var.getClass();
        this.a = h2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(r4 requestTarget, Map<String, String> requestHeaders, String requestIdentifier, JSONObject jsonParams) {
        StringBuilder sb = new StringBuilder("\n            |Making request with id => \"");
        sb.append(requestIdentifier);
        sb.append("\"\n            |to url: ");
        sb.append(requestTarget);
        sb.append("\n            \n            |with headers:\n            ");
        ArrayList arrayList = new ArrayList(requestHeaders.size());
        for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
            arrayList.add("|\"" + entry.getKey() + "\" => \"" + entry.getValue() + '\"');
        }
        sb.append(CollectionsKt.b0(arrayList, "\n", null, null, null, 62));
        sb.append("\n            |\n            |");
        sb.append(jsonParams == null ? "" : "and JSON :\n" + JsonUtils.getPrettyPrintedString(jsonParams));
        sb.append("\n    ");
        return ndx.d(sb.toString());
    }

    @Override // bo.p000app.h2
    public Pair<JSONObject, Map<String, String>> a(r4 requestTarget, Map<String, String> requestHeaders, JSONObject payload) {
        requestTarget.getClass();
        requestHeaders.getClass();
        payload.getClass();
        v2y v2yVarB = myh.b(new a(requestTarget, requestHeaders, payload));
        a(requestTarget, requestHeaders, v2yVarB, payload);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Pair<JSONObject, Map<String, String>> pairA = this.a.a(requestTarget, requestHeaders, payload);
        a((JSONObject) pairA.b, v2yVarB, System.currentTimeMillis() - jCurrentTimeMillis);
        return pairA;
    }

    private final void a(r4 requestTarget, Map<String, String> requestHeaders, xvh requestIdentifier, JSONObject jsonParams) {
        i3 i3Var;
        try {
            try {
                i3Var = this;
                try {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i3Var, (BrazeLogger.Priority) null, (Throwable) null, new b(requestTarget, requestHeaders, requestIdentifier, jsonParams), 3, (Object) null);
                } catch (Exception e2) {
                    e = e2;
                    BrazeLogger.INSTANCE.brazelog(i3Var, BrazeLogger.Priority.E, e, c.b);
                }
            } catch (Exception e3) {
                e = e3;
                i3Var = this;
            }
        } catch (Exception e4) {
            e = e4;
            i3Var = this;
        }
    }

    private final void a(JSONObject result, xvh requestIdentifier, long timeInMillis) {
        i3 i3Var;
        try {
            i3Var = this;
            try {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i3Var, (BrazeLogger.Priority) null, (Throwable) null, new d(result, requestIdentifier, timeInMillis), 3, (Object) null);
            } catch (Exception e2) {
                e = e2;
                BrazeLogger.INSTANCE.brazelog(i3Var, BrazeLogger.Priority.E, e, e.b);
            }
        } catch (Exception e3) {
            e = e3;
            i3Var = this;
        }
    }
}
