package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r4k {
    public static final r4k Other;
    public static final r4k Source;
    public static final r4k Tile;
    public static final /* synthetic */ r4k[] b;
    public static final /* synthetic */ yra c;

    static {
        r4k r4kVar = new r4k("Source", 0);
        Source = r4kVar;
        r4k r4kVar2 = new r4k("Tile", 1);
        Tile = r4kVar2;
        r4k r4kVar3 = new r4k("Other", 2);
        Other = r4kVar3;
        r4k[] r4kVarArr = {r4kVar, r4kVar2, r4kVar3};
        b = r4kVarArr;
        c = new yra(r4kVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static r4k valueOf(String str) {
        return (r4k) Enum.valueOf(r4k.class, str);
    }

    public static r4k[] values() {
        return (r4k[]) b.clone();
    }
}
