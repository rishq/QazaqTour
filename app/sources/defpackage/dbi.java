package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dbi {
    public static final dbi Detail;
    public static final dbi Final;
    public static final /* synthetic */ dbi[] b;
    public static final /* synthetic */ yra c;

    static {
        dbi dbiVar = new dbi("Detail", 0);
        Detail = dbiVar;
        dbi dbiVar2 = new dbi("Final", 1);
        Final = dbiVar2;
        dbi[] dbiVarArr = {dbiVar, dbiVar2};
        b = dbiVarArr;
        c = new yra(dbiVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static dbi valueOf(String str) {
        return (dbi) Enum.valueOf(dbi.class, str);
    }

    public static dbi[] values() {
        return (dbi[]) b.clone();
    }
}
