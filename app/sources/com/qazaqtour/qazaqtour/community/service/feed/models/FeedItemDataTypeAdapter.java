package com.qazaqtour.invalid.localmunity.service.feed.models;

import ch.qos.logback.core.CoreConstants;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import defpackage.alc;
import defpackage.blc;
import defpackage.elc;
import defpackage.k530;
import defpackage.qlc;
import defpackage.ukc;
import defpackage.vkc;
import defpackage.wkc;
import defpackage.xkc;
import defpackage.ykc;
import defpackage.zkc;
import java.lang.reflect.Type;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/qazaqtour/qazaqtour/community/service/feed/models/FeedItemDataTypeAdapter;", "Lcom/google/gson/JsonDeserializer;", "Lblc;", "<init>", "()V", "Lcom/google/gson/JsonElement;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/JsonDeserializationContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "deserialize", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lblc;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FeedItemDataTypeAdapter implements JsonDeserializer<blc> {
    public static final int $stable = 0;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.JsonDeserializer
    public blc deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        JsonObject asJsonObject;
        if (json == null || (asJsonObject = json.getAsJsonObject()) == null) {
            return alc.INSTANCE;
        }
        if (context == null) {
            return alc.INSTANCE;
        }
        qlc qlcVar = (qlc) context.deserialize(asJsonObject.get("itemType"), qlc.class);
        if (qlcVar == null) {
            return alc.INSTANCE;
        }
        switch (elc.$EnumSwitchMapping$0[qlcVar.ordinal()]) {
            case 1:
                Object objDeserialize = context.deserialize(json, xkc.class);
                objDeserialize.getClass();
                return (blc) objDeserialize;
            case 2:
            case 3:
                Object objDeserialize2 = context.deserialize(json, zkc.class);
                objDeserialize2.getClass();
                return (blc) objDeserialize2;
            case 4:
            case 5:
                Object objDeserialize3 = context.deserialize(json, vkc.class);
                objDeserialize3.getClass();
                return (blc) objDeserialize3;
            case 6:
                Object objDeserialize4 = context.deserialize(json, ykc.class);
                objDeserialize4.getClass();
                return (blc) objDeserialize4;
            case 7:
                Object objDeserialize5 = context.deserialize(json, ukc.class);
                objDeserialize5.getClass();
                return (blc) objDeserialize5;
            case 8:
            case 9:
                Object objDeserialize6 = context.deserialize(json, wkc.class);
                objDeserialize6.getClass();
                return (blc) objDeserialize6;
            case 10:
                return alc.INSTANCE;
            default:
                k530.a();
                return null;
        }
    }
}
