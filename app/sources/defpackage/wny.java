package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wny {
    public static final wny INDEX;
    public static final wny PERCENT;
    public static final /* synthetic */ wny[] b;

    static {
        wny wnyVar = new wny("PERCENT", 0);
        PERCENT = wnyVar;
        wny wnyVar2 = new wny("INDEX", 1);
        INDEX = wnyVar2;
        b = new wny[]{wnyVar, wnyVar2};
    }

    public static wny valueOf(String str) {
        return (wny) Enum.valueOf(wny.class, str);
    }

    public static wny[] values() {
        return (wny[]) b.clone();
    }
}
