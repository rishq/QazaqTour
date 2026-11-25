package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gaw {
    public static final gaw DISABLED;
    public static final gaw ENABLED;
    public static final gaw LOADING;
    public static final /* synthetic */ gaw[] b;
    public static final /* synthetic */ yra c;

    static {
        gaw gawVar = new gaw("DISABLED", 0);
        DISABLED = gawVar;
        gaw gawVar2 = new gaw("ENABLED", 1);
        ENABLED = gawVar2;
        gaw gawVar3 = new gaw("LOADING", 2);
        LOADING = gawVar3;
        gaw[] gawVarArr = {gawVar, gawVar2, gawVar3};
        b = gawVarArr;
        c = new yra(gawVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static gaw valueOf(String str) {
        return (gaw) Enum.valueOf(gaw.class, str);
    }

    public static gaw[] values() {
        return (gaw[]) b.clone();
    }
}
