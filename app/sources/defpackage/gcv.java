package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gcv {
    public static final gcv DISCONNECTED;
    public static final gcv LINKED;
    public static final gcv NONE;
    public static final /* synthetic */ gcv[] b;
    public static final /* synthetic */ yra c;

    static {
        gcv gcvVar = new gcv("LINKED", 0);
        LINKED = gcvVar;
        gcv gcvVar2 = new gcv("DISCONNECTED", 1);
        DISCONNECTED = gcvVar2;
        gcv gcvVar3 = new gcv("NONE", 2);
        NONE = gcvVar3;
        gcv[] gcvVarArr = {gcvVar, gcvVar2, gcvVar3};
        b = gcvVarArr;
        c = new yra(gcvVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static gcv valueOf(String str) {
        return (gcv) Enum.valueOf(gcv.class, str);
    }

    public static gcv[] values() {
        return (gcv[]) b.clone();
    }
}
