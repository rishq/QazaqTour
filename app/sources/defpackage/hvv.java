package defpackage;

import org.slf4j.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hvv {
    public static final hvv CHAT_WITH_SUPPORT;
    public static final hvv CONNECTED_DEVICE;
    public static final hvv DELETE_ACCOUNT;
    public static final hvv PAYMENT_METHOD;
    public static final hvv PRIVACY;
    public static final hvv ROOT;
    public static final hvv SUBSCRIPTION_MANAGEMENT;
    public static final /* synthetic */ hvv[] b;
    public static final /* synthetic */ yra c;

    static {
        hvv hvvVar = new hvv(Logger.ROOT_LOGGER_NAME, 0);
        ROOT = hvvVar;
        hvv hvvVar2 = new hvv("PRIVACY", 1);
        PRIVACY = hvvVar2;
        hvv hvvVar3 = new hvv("DELETE_ACCOUNT", 2);
        DELETE_ACCOUNT = hvvVar3;
        hvv hvvVar4 = new hvv("SUBSCRIPTION_MANAGEMENT", 3);
        SUBSCRIPTION_MANAGEMENT = hvvVar4;
        hvv hvvVar5 = new hvv("PAYMENT_METHOD", 4);
        PAYMENT_METHOD = hvvVar5;
        hvv hvvVar6 = new hvv("CONNECTED_DEVICE", 5);
        CONNECTED_DEVICE = hvvVar6;
        hvv hvvVar7 = new hvv("CHAT_WITH_SUPPORT", 6);
        CHAT_WITH_SUPPORT = hvvVar7;
        hvv[] hvvVarArr = {hvvVar, hvvVar2, hvvVar3, hvvVar4, hvvVar5, hvvVar6, hvvVar7};
        b = hvvVarArr;
        c = new yra(hvvVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static hvv valueOf(String str) {
        return (hvv) Enum.valueOf(hvv.class, str);
    }

    public static hvv[] values() {
        return (hvv[]) b.clone();
    }
}
