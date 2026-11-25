package defpackage;

import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bo1 {
    public static final bo1 CUSTOM_APP_EVENTS;
    public static final bo1 MOBILE_INSTALL_EVENT;
    public static final /* synthetic */ bo1[] b;

    static {
        bo1 bo1Var = new bo1("MOBILE_INSTALL_EVENT", 0);
        MOBILE_INSTALL_EVENT = bo1Var;
        bo1 bo1Var2 = new bo1("CUSTOM_APP_EVENTS", 1);
        CUSTOM_APP_EVENTS = bo1Var2;
        b = new bo1[]{bo1Var, bo1Var2};
    }

    public static bo1 valueOf(String str) {
        str.getClass();
        return (bo1) Enum.valueOf(bo1.class, str);
    }

    public static bo1[] values() {
        return (bo1[]) Arrays.copyOf(b, 2);
    }
}
