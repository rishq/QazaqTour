package bo.p000app;

import com.braze.enums.inappmessage.InAppMessageFailureType;
import com.braze.enums.inappmessage.MessageType;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.models.inappmessage.InAppMessageControl;
import com.braze.models.inappmessage.InAppMessageFull;
import com.braze.models.inappmessage.InAppMessageHtml;
import com.braze.models.inappmessage.InAppMessageHtmlFull;
import com.braze.models.inappmessage.InAppMessageModal;
import com.braze.models.inappmessage.InAppMessageSlideup;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import defpackage.unh;
import io.ktor.http.LinkHeader;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: renamed from: bo.app.b3, reason: from Kotlin metadata */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\b\u001a\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\n\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lorg/json/JSONObject;", "inAppMessageJson", "Lbo/app/y1;", "brazeManager", "Lcom/braze/models/inappmessage/IInAppMessage;", "a", "(Lorg/json/JSONObject;Lbo/app/y1;)Lcom/braze/models/inappmessage/IInAppMessage;", "Lbo/app/d3;", "(Lorg/json/JSONObject;)Lbo/app/d3;", "Lorg/json/JSONArray;", "b", "(Lorg/json/JSONObject;)Lorg/json/JSONArray;", "", "(Lorg/json/JSONObject;Lbo/app/y1;)V", "", "c", "(Lorg/json/JSONObject;)Z", "android-sdk-base_release"}, k = 2, mv = {1, 6, 0})
public abstract class JSONObject {
    private static final String a = BrazeLogger.INSTANCE.getBrazeLogTag("InAppMessageModelUtils");

    /* JADX INFO: renamed from: bo.app.b3$a */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MessageType.values().length];
            iArr[MessageType.FULL.ordinal()] = 1;
            iArr[MessageType.MODAL.ordinal()] = 2;
            iArr[MessageType.SLIDEUP.ordinal()] = 3;
            iArr[MessageType.HTML_FULL.ordinal()] = 4;
            iArr[MessageType.HTML.ordinal()] = 5;
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: bo.app.b3$b */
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
            return "Deserializing control in-app message.";
        }
    }

    /* JADX INFO: renamed from: bo.app.b3$c */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class c extends unh implements Function0<String> {
        final /* synthetic */ org.json.JSONObject b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(org.json.JSONObject jSONObject) {
            super(0);
            this.b = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "In-app message type was unknown for in-app message: " + JsonUtils.getPrettyPrintedString(this.b);
        }
    }

    /* JADX INFO: renamed from: bo.app.b3$d */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class d extends unh implements Function0<String> {
        final /* synthetic */ org.json.JSONObject b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(org.json.JSONObject jSONObject) {
            super(0);
            this.b = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Unknown in-app message type. Returning null: " + JsonUtils.getPrettyPrintedString(this.b);
        }
    }

    /* JADX INFO: renamed from: bo.app.b3$e */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class e extends unh implements Function0<String> {
        final /* synthetic */ org.json.JSONObject b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(org.json.JSONObject jSONObject) {
            super(0);
            this.b = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to deserialize the in-app message: " + JsonUtils.getPrettyPrintedString(this.b) + ". Returning null.";
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005e A[Catch: Exception -> 0x0021, TRY_ENTER, TryCatch #1 {Exception -> 0x0021, blocks: (B:3:0x0007, B:5:0x000d, B:19:0x005e, B:21:0x0073, B:31:0x008a, B:32:0x009f, B:34:0x00a6, B:35:0x00ac, B:36:0x00b2, B:37:0x00b8), top: B:44:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0073 A[Catch: Exception -> 0x0021, TryCatch #1 {Exception -> 0x0021, blocks: (B:3:0x0007, B:5:0x000d, B:19:0x005e, B:21:0x0073, B:31:0x008a, B:32:0x009f, B:34:0x00a6, B:35:0x00ac, B:36:0x00b2, B:37:0x00b8), top: B:44:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x007e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0081  */
    /* JADX WARN: Code duplicated, block: B:27:0x0084  */
    /* JADX WARN: Code duplicated, block: B:29:0x0087  */
    /* JADX WARN: Code duplicated, block: B:31:0x008a A[Catch: Exception -> 0x0021, TryCatch #1 {Exception -> 0x0021, blocks: (B:3:0x0007, B:5:0x000d, B:19:0x005e, B:21:0x0073, B:31:0x008a, B:32:0x009f, B:34:0x00a6, B:35:0x00ac, B:36:0x00b2, B:37:0x00b8), top: B:44:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x009f A[Catch: Exception -> 0x0021, TryCatch #1 {Exception -> 0x0021, blocks: (B:3:0x0007, B:5:0x000d, B:19:0x005e, B:21:0x0073, B:31:0x008a, B:32:0x009f, B:34:0x00a6, B:35:0x00ac, B:36:0x00b2, B:37:0x00b8), top: B:44:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a6 A[Catch: Exception -> 0x0021, TryCatch #1 {Exception -> 0x0021, blocks: (B:3:0x0007, B:5:0x000d, B:19:0x005e, B:21:0x0073, B:31:0x008a, B:32:0x009f, B:34:0x00a6, B:35:0x00ac, B:36:0x00b2, B:37:0x00b8), top: B:44:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ac A[Catch: Exception -> 0x0021, TryCatch #1 {Exception -> 0x0021, blocks: (B:3:0x0007, B:5:0x000d, B:19:0x005e, B:21:0x0073, B:31:0x008a, B:32:0x009f, B:34:0x00a6, B:35:0x00ac, B:36:0x00b2, B:37:0x00b8), top: B:44:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2 A[Catch: Exception -> 0x0021, TryCatch #1 {Exception -> 0x0021, blocks: (B:3:0x0007, B:5:0x000d, B:19:0x005e, B:21:0x0073, B:31:0x008a, B:32:0x009f, B:34:0x00a6, B:35:0x00ac, B:36:0x00b2, B:37:0x00b8), top: B:44:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b8 A[Catch: Exception -> 0x0021, TRY_LEAVE, TryCatch #1 {Exception -> 0x0021, blocks: (B:3:0x0007, B:5:0x000d, B:19:0x005e, B:21:0x0073, B:31:0x008a, B:32:0x009f, B:34:0x00a6, B:35:0x00ac, B:36:0x00b2, B:37:0x00b8), top: B:44:0x0007 }] */
    public static final IInAppMessage a(org.json.JSONObject jSONObject, y1 y1Var) {
        MessageType messageType;
        int i;
        IInAppMessage inAppMessageFull;
        jSONObject.getClass();
        y1Var.getClass();
        try {
            if (c(jSONObject)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, a, BrazeLogger.Priority.D, (Throwable) null, (Function0) b.b, 4, (Object) null);
                return new InAppMessageControl(jSONObject, y1Var);
            }
            try {
                v0 v0Var = v0.a;
                String string = jSONObject.getString(LinkHeader.Parameters.Type);
                string.getClass();
                Locale locale = Locale.US;
                locale.getClass();
                String upperCase = string.toUpperCase(locale);
                upperCase.getClass();
                MessageType[] messageTypeArrValues = MessageType.values();
                int length = messageTypeArrValues.length;
                int i2 = 0;
                do {
                    if (i2 >= length) {
                        throw new NoSuchElementException("Array contains no element matching the predicate.");
                    }
                    messageType = messageTypeArrValues[i2];
                    i2++;
                    if (messageType == null) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, a, BrazeLogger.Priority.I, (Throwable) null, (Function0) new c(jSONObject), 4, (Object) null);
                        b(jSONObject, y1Var);
                        return null;
                    }
                    i = a.a[messageType.ordinal()];
                    if (i != 1) {
                        inAppMessageFull = new InAppMessageFull(jSONObject, y1Var);
                    } else if (i != 2) {
                        inAppMessageFull = new InAppMessageModal(jSONObject, y1Var);
                    } else if (i != 3) {
                        inAppMessageFull = new InAppMessageSlideup(jSONObject, y1Var);
                    } else if (i != 4) {
                        inAppMessageFull = new InAppMessageHtmlFull(jSONObject, y1Var);
                    } else {
                        if (i != 5) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, a, BrazeLogger.Priority.W, (Throwable) null, (Function0) new d(jSONObject), 4, (Object) null);
                            b(jSONObject, y1Var);
                            return null;
                        }
                        inAppMessageFull = new InAppMessageHtml(jSONObject, y1Var);
                    }
                    return inAppMessageFull;
                } while (!Intrinsics.f(messageType.name(), upperCase));
            } catch (Exception unused) {
                messageType = null;
            }
            if (messageType == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, a, BrazeLogger.Priority.I, (Throwable) null, (Function0) new c(jSONObject), 4, (Object) null);
                b(jSONObject, y1Var);
                return null;
            }
            i = a.a[messageType.ordinal()];
            if (i != 1) {
                inAppMessageFull = new InAppMessageFull(jSONObject, y1Var);
            } else if (i != 2) {
                inAppMessageFull = new InAppMessageModal(jSONObject, y1Var);
            } else if (i != 3) {
                inAppMessageFull = new InAppMessageSlideup(jSONObject, y1Var);
            } else if (i != 4) {
                inAppMessageFull = new InAppMessageHtmlFull(jSONObject, y1Var);
            } else {
                if (i != 5) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, a, BrazeLogger.Priority.W, (Throwable) null, (Function0) new d(jSONObject), 4, (Object) null);
                    b(jSONObject, y1Var);
                    return null;
                }
                inAppMessageFull = new InAppMessageHtml(jSONObject, y1Var);
            }
            return inAppMessageFull;
        } catch (Exception e2) {
            BrazeLogger.INSTANCE.brazelog(a, BrazeLogger.Priority.E, (Throwable) e2, (Function0<String>) new e(jSONObject));
            return null;
        }
    }

    public static final JSONArray b(org.json.JSONObject jSONObject) {
        org.json.JSONObject jSONObjectOptJSONObject;
        jSONObject.getClass();
        org.json.JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("themes");
        JSONArray jSONArrayOptJSONArray = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("dark")) == null) ? null : jSONObjectOptJSONObject.optJSONArray("btns");
        return jSONArrayOptJSONArray == null ? new JSONArray() : jSONArrayOptJSONArray;
    }

    public static final boolean c(org.json.JSONObject jSONObject) {
        jSONObject.getClass();
        return jSONObject.optBoolean("is_control", false);
    }

    private static final void b(org.json.JSONObject jSONObject, y1 y1Var) {
        String strOptString = jSONObject.optString("trigger_id");
        if (strOptString == null || strOptString.length() == 0) {
            return;
        }
        j.a aVar = j.h;
        strOptString.getClass();
        w1 w1VarA = aVar.a(strOptString, InAppMessageFailureType.UNKNOWN_MESSAGE_TYPE);
        if (w1VarA != null) {
            y1Var.a(w1VarA);
        }
    }

    public static final d3 a(org.json.JSONObject jSONObject) {
        jSONObject.getClass();
        org.json.JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("themes");
        org.json.JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("dark") : null;
        if (jSONObjectOptJSONObject2 != null) {
            return new d3(jSONObjectOptJSONObject2);
        }
        return null;
    }
}
