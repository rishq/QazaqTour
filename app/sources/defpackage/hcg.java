package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hcg {
    public static final hcg ERROR_CONVERSION;
    public static final hcg SUCCESS;
    public static final hcg UNKNOWN;
    public static final /* synthetic */ hcg[] b;

    static {
        hcg hcgVar = new hcg("UNKNOWN", 0);
        UNKNOWN = hcgVar;
        hcg hcgVar2 = new hcg("SUCCESS", 1);
        SUCCESS = hcgVar2;
        hcg hcgVar3 = new hcg("ERROR_CONVERSION", 2);
        ERROR_CONVERSION = hcgVar3;
        b = new hcg[]{hcgVar, hcgVar2, hcgVar3};
    }

    public static hcg valueOf(String str) {
        return (hcg) Enum.valueOf(hcg.class, str);
    }

    public static hcg[] values() {
        return (hcg[]) b.clone();
    }
}
