package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pgz {
    public static final pgz ACTIVITIES;
    public static final /* synthetic */ pgz[] b;
    public static final /* synthetic */ yra c;

    static {
        pgz pgzVar = new pgz("ACTIVITIES", 0);
        ACTIVITIES = pgzVar;
        pgz[] pgzVarArr = {pgzVar};
        b = pgzVarArr;
        c = new yra(pgzVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pgz valueOf(String str) {
        return (pgz) Enum.valueOf(pgz.class, str);
    }

    public static pgz[] values() {
        return (pgz[]) b.clone();
    }
}
