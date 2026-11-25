package defpackage;

import ch.qos.logback.core.net.SyslogConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uaj {
    public static final uaj HighAccuracy;
    public static final uaj LowPower;
    public static final /* synthetic */ uaj[] b;
    public static final /* synthetic */ yra c;

    static {
        uaj uajVar = new uaj("HighAccuracy", 0);
        HighAccuracy = uajVar;
        uaj uajVar2 = new uaj("LowPower", 1);
        LowPower = uajVar2;
        uaj[] uajVarArr = {uajVar, uajVar2};
        b = uajVarArr;
        c = new yra(uajVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static uaj valueOf(String str) {
        return (uaj) Enum.valueOf(uaj.class, str);
    }

    public static uaj[] values() {
        return (uaj[]) b.clone();
    }

    public final int toCompatQuality() {
        int i = taj.a[ordinal()];
        if (i == 1) {
            return 100;
        }
        if (i == 2) {
            return SyslogConstants.LOG_AUDIT;
        }
        k530.a();
        return 0;
    }

    public final int toGmsPriority() {
        int i = taj.a[ordinal()];
        if (i == 1) {
            return 100;
        }
        if (i == 2) {
            return SyslogConstants.LOG_AUDIT;
        }
        k530.a();
        return 0;
    }
}
