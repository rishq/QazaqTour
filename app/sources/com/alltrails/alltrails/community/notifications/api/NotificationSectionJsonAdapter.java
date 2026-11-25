package com.alltrails.alltrails.community.notifications.api;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import defpackage.f9n;
import defpackage.k530;
import defpackage.ran;
import defpackage.tan;
import java.lang.reflect.Type;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/community/notifications/api/NotificationSectionJsonAdapter;", "Lcom/google/gson/JsonDeserializer;", "Lf9n;", "<init>", "()V", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NotificationSectionJsonAdapter implements JsonDeserializer<f9n> {
    @Override // com.google.gson.JsonDeserializer
    public final f9n deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject asJsonObject = jsonElement != null ? jsonElement.getAsJsonObject() : null;
        if (asJsonObject == null || jsonDeserializationContext == null) {
            return f9n.g.INSTANCE;
        }
        tan tanVar = (tan) jsonDeserializationContext.deserialize(asJsonObject.get("section_type"), tan.class);
        switch (tanVar == null ? -1 : ran.a[tanVar.ordinal()]) {
            case -1:
                return f9n.g.INSTANCE;
            case 0:
            default:
                k530.a();
                return null;
            case 1:
                Object objDeserialize = jsonDeserializationContext.deserialize(jsonElement, f9n.d.class);
                objDeserialize.getClass();
                return (f9n) objDeserialize;
            case 2:
                Object objDeserialize2 = jsonDeserializationContext.deserialize(jsonElement, f9n.b.class);
                objDeserialize2.getClass();
                return (f9n) objDeserialize2;
            case 3:
                Object objDeserialize3 = jsonDeserializationContext.deserialize(jsonElement, f9n.a.class);
                objDeserialize3.getClass();
                return (f9n) objDeserialize3;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                Object objDeserialize4 = jsonDeserializationContext.deserialize(jsonElement, f9n.c.class);
                objDeserialize4.getClass();
                return (f9n) objDeserialize4;
        }
    }
}
