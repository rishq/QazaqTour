package com.qazaqtour.invalid.localmunity.service.privacy;

import ch.qos.logback.core.CoreConstants;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import defpackage.l7r;
import java.lang.reflect.Type;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceLevelJsonDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/a;", "<init>", "()V", "Lcom/google/gson/JsonElement;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/JsonDeserializationContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "deserialize", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lcom/qazaqtour/qazaqtour/community/service/privacy/a;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PrivacyPreferenceLevelJsonDeserializer implements JsonDeserializer<a> {
    public static final int $stable = 0;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.JsonDeserializer
    public a deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        if ((json != null ? json.getAsString() : null) != null) {
            return l7r.b(json.getAsString());
        }
        return (json != null ? Boolean.valueOf(json.getAsBoolean()) : null) != null ? a.Companion.from(json.getAsBoolean()) : a.d.INSTANCE;
    }
}
