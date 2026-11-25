package defpackage;

import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d0t {
    public static final d0t OPERATION_SUCCESS;
    public static final d0t SERVICE_ERROR;
    public static final d0t SERVICE_NOT_AVAILABLE;
    public static final /* synthetic */ d0t[] b;

    static {
        d0t d0tVar = new d0t("OPERATION_SUCCESS", 0);
        OPERATION_SUCCESS = d0tVar;
        d0t d0tVar2 = new d0t("SERVICE_NOT_AVAILABLE", 1);
        SERVICE_NOT_AVAILABLE = d0tVar2;
        d0t d0tVar3 = new d0t("SERVICE_ERROR", 2);
        SERVICE_ERROR = d0tVar3;
        b = new d0t[]{d0tVar, d0tVar2, d0tVar3};
    }

    public static d0t valueOf(String str) {
        str.getClass();
        return (d0t) Enum.valueOf(d0t.class, str);
    }

    public static d0t[] values() {
        return (d0t[]) Arrays.copyOf(b, 3);
    }
}
