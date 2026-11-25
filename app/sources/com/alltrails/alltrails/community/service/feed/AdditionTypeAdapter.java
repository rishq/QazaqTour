package com.alltrails.alltrails.community.service.feed;

import ch.qos.logback.core.CoreConstants;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import defpackage.k530;
import defpackage.pu;
import defpackage.qu;
import defpackage.ru;
import java.lang.reflect.Type;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/alltrails/alltrails/community/service/feed/AdditionTypeAdapter;", "Lcom/google/gson/JsonDeserializer;", "Lpu;", "<init>", "()V", "Lcom/google/gson/JsonElement;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/JsonDeserializationContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "deserialize", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lpu;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AdditionTypeAdapter implements JsonDeserializer<pu> {
    public static final int $stable = 0;

    @Override // com.google.gson.JsonDeserializer
    public pu deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        JsonObject asJsonObject;
        if (json == null || (asJsonObject = json.getAsJsonObject()) == null) {
            return pu.d.INSTANCE;
        }
        if (context == null) {
            return pu.d.INSTANCE;
        }
        qu quVar = (qu) context.deserialize(asJsonObject.get("additionType"), qu.class);
        if (quVar == null) {
            return pu.d.INSTANCE;
        }
        int i = ru.$EnumSwitchMapping$0[quVar.ordinal()];
        if (i == 1) {
            Object objDeserialize = context.deserialize(json, pu.c.class);
            objDeserialize.getClass();
            return (pu) objDeserialize;
        }
        if (i == 2) {
            Object objDeserialize2 = context.deserialize(json, pu.b.class);
            objDeserialize2.getClass();
            return (pu) objDeserialize2;
        }
        if (i == 3) {
            return pu.d.INSTANCE;
        }
        k530.a();
        return null;
    }
}
