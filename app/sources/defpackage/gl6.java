package defpackage;

import com.appsflyer.AdRevenueScheme;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public enum gl6 {
    VALUE_TO_SUM("value"),
    EVENT_TIME("event_time"),
    EVENT_NAME("event_name"),
    CONTENT_IDS("content_ids"),
    CONTENTS("contents"),
    CONTENT_TYPE("content_type"),
    DESCRIPTION("description"),
    LEVEL("level"),
    MAX_RATING_VALUE("max_rating_value"),
    NUM_ITEMS("num_items"),
    PAYMENT_INFO_AVAILABLE("payment_info_available"),
    REGISTRATION_METHOD("registration_method"),
    SEARCH_STRING("search_string"),
    SUCCESS("success"),
    ORDER_ID("order_id"),
    AD_TYPE(AdRevenueScheme.AD_TYPE),
    CURRENCY("currency");

    public final String b;

    gl6(String str) {
        this.b = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static gl6[] valuesCustom() {
        return (gl6[]) Arrays.copyOf(values(), 17);
    }

    public final String getRawValue() {
        return this.b;
    }
}
