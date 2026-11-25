package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i2t {
    public static final i2t Rei;
    public static final i2t Retention30;
    public static final /* synthetic */ i2t[] b;
    public static final /* synthetic */ yra c;

    static {
        i2t i2tVar = new i2t("Retention30", 0);
        Retention30 = i2tVar;
        i2t i2tVar2 = new i2t("Rei", 1);
        Rei = i2tVar2;
        i2t[] i2tVarArr = {i2tVar, i2tVar2};
        b = i2tVarArr;
        c = new yra(i2tVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static i2t valueOf(String str) {
        return (i2t) Enum.valueOf(i2t.class, str);
    }

    public static i2t[] values() {
        return (i2t[]) b.clone();
    }
}
