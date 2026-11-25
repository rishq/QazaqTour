package com.alltrails.model.stats;

import ch.qos.logback.core.CoreConstants;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import defpackage.o720;
import defpackage.p720;
import defpackage.x620;
import defpackage.y;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/alltrails/model/stats/MapStatsMapByYearDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lp720;", "<init>", "()V", "Lcom/google/gson/JsonElement;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/JsonDeserializationContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "deserialize", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lp720;", "Companion", "a", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MapStatsMapByYearDeserializer implements JsonDeserializer<p720> {
    private static final String TAG = "MapStatsMapByYearDeserializer";

    @Override // com.google.gson.JsonDeserializer
    public p720 deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        p720 p720Var = new p720();
        if (json != null && context != null) {
            for (Map.Entry<String, JsonElement> entry : json.getAsJsonObject().entrySet()) {
                if ("totals".equalsIgnoreCase(entry.getKey())) {
                    p720Var.setTotals((x620) context.deserialize(entry.getValue(), x620.class));
                } else {
                    try {
                        o720 o720Var = (o720) context.deserialize(entry.getValue(), o720.class);
                        HashMap<Integer, o720> mapStatsByMonth = p720Var.getMapStatsByMonth();
                        String key = entry.getKey();
                        key.getClass();
                        mapStatsByMonth.put(Integer.valueOf(Integer.parseInt(key)), o720Var);
                    } catch (Exception e) {
                        y.b(TAG, "Error parsing month data for month " + ((Object) entry.getKey()), e);
                    }
                }
            }
        }
        return p720Var;
    }
}
