package com.qazaqtour.model.rpc;

import ch.qos.logback.core.CoreConstants;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import defpackage.ect;
import defpackage.fct;
import defpackage.gct;
import defpackage.jz4;
import defpackage.y;
import defpackage.y9a;
import io.ktor.http.ContentType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J(\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u000e\u0010\f\u001a\u0004\u0018\u00010\r*\u00020\u0007H\u0002¨\u0006\u000f"}, d2 = {"Lcom/qazaqtour/model/rpc/ErrorCollectionJsonDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/qazaqtour/model/rpc/ErrorCollection;", "<init>", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lcom/google/gson/JsonDeserializationContext;", "asNullableString", "", "Companion", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ErrorCollectionJsonDeserializer implements JsonDeserializer<ErrorCollection> {
    public static final String TAG = "ErrorCollectionJsonDeserializer";

    private final String asNullableString(JsonElement jsonElement) {
        if (jsonElement.isJsonNull()) {
            return null;
        }
        return jsonElement.getAsString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [y9a] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7, types: [com.qazaqtour.model.rpc.ErrorCollection] */
    @Override // com.google.gson.JsonDeserializer
    public ErrorCollection deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        ?? fctVar;
        ?? arrayList;
        String strAsNullableString;
        String strAsNullableString2;
        JsonElement jsonElement;
        String strAsNullableString3;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        ?? r1 = 0;
        if (json == null || !json.isJsonArray()) {
            if (json == null || !json.isJsonObject()) {
                return null;
            }
            JsonObject asJsonObject = json.getAsJsonObject();
            return deserialize(asJsonObject != null ? asJsonObject.get("errors") : null, typeOfT, context);
        }
        try {
            ect ectVar = gct.c;
            JsonArray asJsonArray = json.getAsJsonArray();
            if (asJsonArray != null) {
                arrayList = new ArrayList(jz4.q(10, asJsonArray));
                for (JsonElement jsonElement4 : asJsonArray) {
                    JsonObject asJsonObject2 = jsonElement4.getAsJsonObject();
                    String str = "";
                    if (asJsonObject2 == null || (jsonElement3 = asJsonObject2.get("code")) == null || (strAsNullableString = asNullableString(jsonElement3)) == null) {
                        strAsNullableString = "";
                    }
                    JsonObject asJsonObject3 = jsonElement4.getAsJsonObject();
                    if (asJsonObject3 == null || (jsonElement2 = asJsonObject3.get(ContentType.Message.TYPE)) == null || (strAsNullableString2 = asNullableString(jsonElement2)) == null) {
                        strAsNullableString2 = "";
                    }
                    JsonObject asJsonObject4 = jsonElement4.getAsJsonObject();
                    if (asJsonObject4 != null && (jsonElement = asJsonObject4.get("target")) != null && (strAsNullableString3 = asNullableString(jsonElement)) != null) {
                        str = strAsNullableString3;
                    }
                    arrayList.add(new Error(strAsNullableString, strAsNullableString2, str));
                }
            } else {
                arrayList = y9a.b;
            }
            fctVar = new ErrorCollection();
            Iterator it = ((Iterable) arrayList).iterator();
            while (it.hasNext()) {
                fctVar.addError((Error) it.next());
            }
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (gct.b(fctVar) == null) {
            r1 = fctVar;
        } else {
            y.h(TAG, "Failed to parse error collection: " + json);
        }
        return (ErrorCollection) r1;
    }
}
