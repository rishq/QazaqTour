package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r3r {
    public static final r3r DEFAULT;
    public static final r3r SHEET;
    public static final /* synthetic */ r3r[] b;
    public static final /* synthetic */ yra c;

    static {
        r3r r3rVar = new r3r("DEFAULT", 0);
        DEFAULT = r3rVar;
        r3r r3rVar2 = new r3r("SHEET", 1);
        SHEET = r3rVar2;
        r3r[] r3rVarArr = {r3rVar, r3rVar2};
        b = r3rVarArr;
        c = new yra(r3rVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static r3r valueOf(String str) {
        return (r3r) Enum.valueOf(r3r.class, str);
    }

    public static r3r[] values() {
        return (r3r[]) b.clone();
    }
}
