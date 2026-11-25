package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public enum il6 {
    USER_DATA("user_data"),
    APP_DATA("app_data"),
    CUSTOM_DATA("custom_data"),
    CUSTOM_EVENTS("custom_events");

    public final String b;

    il6(String str) {
        this.b = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static il6[] valuesCustom() {
        return (il6[]) Arrays.copyOf(values(), 4);
    }

    public final String getRawValue() {
        return this.b;
    }
}
