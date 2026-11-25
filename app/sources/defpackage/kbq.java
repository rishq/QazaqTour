package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kbq {
    public static final kbq Map;
    public static final kbq Trail;
    public static final /* synthetic */ kbq[] b;
    public static final /* synthetic */ yra c;

    static {
        kbq kbqVar = new kbq("Map", 0);
        Map = kbqVar;
        kbq kbqVar2 = new kbq("Trail", 1);
        Trail = kbqVar2;
        kbq[] kbqVarArr = {kbqVar, kbqVar2};
        b = kbqVarArr;
        c = new yra(kbqVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static kbq valueOf(String str) {
        return (kbq) Enum.valueOf(kbq.class, str);
    }

    public static kbq[] values() {
        return (kbq[]) b.clone();
    }
}
