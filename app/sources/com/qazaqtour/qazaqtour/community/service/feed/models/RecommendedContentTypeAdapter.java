package com.qazaqtour.invalid.localmunity.service.feed.models;

import ch.qos.logback.core.CoreConstants;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import defpackage.e5s;
import defpackage.f5s;
import defpackage.k530;
import java.lang.reflect.Type;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/qazaqtour/qazaqtour/community/service/feed/models/RecommendedContentTypeAdapter;", "Lcom/google/gson/JsonDeserializer;", "Lcom/qazaqtour/qazaqtour/community/service/feed/models/b;", "<init>", "()V", "Lcom/google/gson/JsonElement;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/JsonDeserializationContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "deserialize", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lcom/qazaqtour/qazaqtour/community/service/feed/models/b;", "QazaqTour.cmty:cmty-feed-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RecommendedContentTypeAdapter implements JsonDeserializer<b> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.JsonDeserializer
    public b deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        JsonObject asJsonObject;
        if (json == null || (asJsonObject = json.getAsJsonObject()) == null) {
            return b.C0031b.INSTANCE;
        }
        if (context == null) {
            return b.C0031b.INSTANCE;
        }
        e5s e5sVar = (e5s) context.deserialize(asJsonObject.get("recommendationType"), e5s.class);
        if (e5sVar == null) {
            return b.C0031b.INSTANCE;
        }
        int i = f5s.$EnumSwitchMapping$0[e5sVar.ordinal()];
        if (i == 1) {
            Object objDeserialize = context.deserialize(json, b.a.class);
            objDeserialize.getClass();
            return (b) objDeserialize;
        }
        if (i == 2) {
            return b.C0031b.INSTANCE;
        }
        k530.a();
        return null;
    }
}
