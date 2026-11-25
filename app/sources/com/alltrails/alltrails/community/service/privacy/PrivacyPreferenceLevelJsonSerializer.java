package com.alltrails.alltrails.community.service.privacy;

import ch.qos.logback.core.CoreConstants;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import defpackage.jwo;
import defpackage.k530;
import java.lang.reflect.Type;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/alltrails/alltrails/community/service/privacy/PrivacyPreferenceLevelJsonSerializer;", "Lcom/google/gson/JsonSerializer;", "Lcom/alltrails/alltrails/community/service/privacy/a;", "<init>", "()V", "src", "Ljava/lang/reflect/Type;", "typeOfSrc", "Lcom/google/gson/JsonSerializationContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lcom/google/gson/JsonElement;", "serialize", "(Lcom/alltrails/alltrails/community/service/privacy/a;Ljava/lang/reflect/Type;Lcom/google/gson/JsonSerializationContext;)Lcom/google/gson/JsonElement;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PrivacyPreferenceLevelJsonSerializer implements JsonSerializer<a> {
    public static final int $stable = 0;

    @Override // com.google.gson.JsonSerializer
    public JsonElement serialize(a src, Type typeOfSrc, JsonSerializationContext context) {
        int iD = jwo.D(src);
        if (iD == -1) {
            JsonNull jsonNull = JsonNull.INSTANCE;
            jsonNull.getClass();
            return jsonNull;
        }
        if (iD == 0) {
            return new JsonPrimitive(Boolean.valueOf(((a.C0032a) src).getValue()));
        }
        if (iD == 1) {
            return new JsonPrimitive(((a.c) src).getLevel().getApiValue());
        }
        if (iD != 2) {
            k530.a();
            return null;
        }
        JsonNull jsonNull2 = JsonNull.INSTANCE;
        jsonNull2.getClass();
        return jsonNull2;
    }
}
