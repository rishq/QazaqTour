package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m3j {
    public static final m3j None;
    public static final m3j RasterTiles;
    public static final m3j VectorTiles;
    public static final /* synthetic */ m3j[] b;
    public static final /* synthetic */ yra c;

    static {
        m3j m3jVar = new m3j("None", 0);
        None = m3jVar;
        m3j m3jVar2 = new m3j("RasterTiles", 1);
        RasterTiles = m3jVar2;
        m3j m3jVar3 = new m3j("VectorTiles", 2);
        VectorTiles = m3jVar3;
        m3j[] m3jVarArr = {m3jVar, m3jVar2, m3jVar3};
        b = m3jVarArr;
        c = new yra(m3jVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static m3j valueOf(String str) {
        return (m3j) Enum.valueOf(m3j.class, str);
    }

    public static m3j[] values() {
        return (m3j[]) b.clone();
    }
}
