package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cwy {
    public static final cwy OpenDownloads;
    public static final /* synthetic */ cwy[] b;
    public static final /* synthetic */ yra c;

    static {
        cwy cwyVar = new cwy("OpenDownloads", 0);
        OpenDownloads = cwyVar;
        cwy[] cwyVarArr = {cwyVar};
        b = cwyVarArr;
        c = new yra(cwyVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static cwy valueOf(String str) {
        return (cwy) Enum.valueOf(cwy.class, str);
    }

    public static cwy[] values() {
        return (cwy[]) b.clone();
    }
}
