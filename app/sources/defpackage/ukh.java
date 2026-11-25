package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ukh {
    public static final ukh ERROR;
    public static final ukh HIDDEN;
    public static final ukh WARNING;
    public static final /* synthetic */ ukh[] b;

    static {
        ukh ukhVar = new ukh("WARNING", 0);
        WARNING = ukhVar;
        ukh ukhVar2 = new ukh("ERROR", 1);
        ERROR = ukhVar2;
        ukh ukhVar3 = new ukh("HIDDEN", 2);
        HIDDEN = ukhVar3;
        b = new ukh[]{ukhVar, ukhVar2, ukhVar3};
    }

    public static ukh valueOf(String str) {
        return (ukh) Enum.valueOf(ukh.class, str);
    }

    public static ukh[] values() {
        return (ukh[]) b.clone();
    }
}
