package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hbh {
    public static final hbh FALLBACK;
    public static final hbh FROM_CLASS_LOADER;
    public static final hbh FROM_DEPENDENCIES;
    public static final /* synthetic */ hbh[] b;

    static {
        hbh hbhVar = new hbh("FROM_DEPENDENCIES", 0);
        FROM_DEPENDENCIES = hbhVar;
        hbh hbhVar2 = new hbh("FROM_CLASS_LOADER", 1);
        FROM_CLASS_LOADER = hbhVar2;
        hbh hbhVar3 = new hbh("FALLBACK", 2);
        FALLBACK = hbhVar3;
        b = new hbh[]{hbhVar, hbhVar2, hbhVar3};
    }

    public static hbh valueOf(String str) {
        return (hbh) Enum.valueOf(hbh.class, str);
    }

    public static hbh[] values() {
        return (hbh[]) b.clone();
    }
}
