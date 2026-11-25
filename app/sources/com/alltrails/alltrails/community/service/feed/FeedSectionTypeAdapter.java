package com.alltrails.alltrails.community.service.feed;

import ch.qos.logback.core.CoreConstants;
import com.alltrails.alltrails.community.service.feed.models.a;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import defpackage.aoc;
import defpackage.y;
import defpackage.znc;
import java.lang.reflect.Type;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/alltrails/alltrails/community/service/feed/FeedSectionTypeAdapter;", "Lcom/google/gson/JsonDeserializer;", "Lcom/alltrails/alltrails/community/service/feed/models/a;", "<init>", "()V", "Lcom/google/gson/JsonElement;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/JsonDeserializationContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "deserialize", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lcom/alltrails/alltrails/community/service/feed/models/a;", "Companion", "a", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FeedSectionTypeAdapter implements JsonDeserializer<a> {
    public static final int $stable = 0;
    public static final String TAG = "FeedSectionTypeAdapter";

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.JsonDeserializer
    public a deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        JsonObject asJsonObject;
        if (json == null || (asJsonObject = json.getAsJsonObject()) == null) {
            return a.e.INSTANCE;
        }
        if (context == null) {
            return a.e.INSTANCE;
        }
        znc zncVar = (znc) context.deserialize(asJsonObject.get("section_type"), znc.class);
        int i = zncVar == null ? -1 : aoc.$EnumSwitchMapping$0[zncVar.ordinal()];
        if (i == 1) {
            Object objDeserialize = context.deserialize(json, a.d.class);
            objDeserialize.getClass();
            return (a) objDeserialize;
        }
        if (i == 2) {
            Object objDeserialize2 = context.deserialize(json, a.b.class);
            objDeserialize2.getClass();
            return (a) objDeserialize2;
        }
        if (i == 3) {
            Object objDeserialize3 = context.deserialize(json, a.C0030a.class);
            objDeserialize3.getClass();
            return (a) objDeserialize3;
        }
        if (i == 4) {
            Object objDeserialize4 = context.deserialize(json, a.c.class);
            objDeserialize4.getClass();
            return (a) objDeserialize4;
        }
        y.h(TAG, "Unknown section type encountered: " + asJsonObject.get("section_type").getAsString());
        return a.e.INSTANCE;
    }
}
