package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class svu {
    public static final svu DEVICE_CHARGING;
    public static final svu DEVICE_IDLE;
    public static final svu NETWORK_UNMETERED;
    public static final /* synthetic */ svu[] b;

    static {
        svu svuVar = new svu("NETWORK_UNMETERED", 0);
        NETWORK_UNMETERED = svuVar;
        svu svuVar2 = new svu("DEVICE_IDLE", 1);
        DEVICE_IDLE = svuVar2;
        svu svuVar3 = new svu("DEVICE_CHARGING", 2);
        DEVICE_CHARGING = svuVar3;
        b = new svu[]{svuVar, svuVar2, svuVar3};
    }

    public static svu valueOf(String str) {
        return (svu) Enum.valueOf(svu.class, str);
    }

    public static svu[] values() {
        return (svu[]) b.clone();
    }
}
