package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public enum uuv {
    URL("endpoint"),
    ENABLED("is_enabled"),
    DATASETID("dataset_id"),
    ACCESSKEY("access_key");

    public final String b;

    uuv(String str) {
        this.b = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static uuv[] valuesCustom() {
        return (uuv[]) Arrays.copyOf(values(), 4);
    }

    public final String getRawValue() {
        return this.b;
    }
}
