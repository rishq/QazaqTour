package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wg9 {
    public static final wg9 DIRECTION_CHEVRON;
    public static final /* synthetic */ wg9[] b;
    public static final /* synthetic */ yra c;

    static {
        wg9 wg9Var = new wg9("DIRECTION_CHEVRON", 0);
        DIRECTION_CHEVRON = wg9Var;
        wg9[] wg9VarArr = {wg9Var};
        b = wg9VarArr;
        c = new yra(wg9VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static wg9 valueOf(String str) {
        return (wg9) Enum.valueOf(wg9.class, str);
    }

    public static wg9[] values() {
        return (wg9[]) b.clone();
    }

    public final String fullId(rtj rtjVar) {
        rtjVar.getClass();
        return d6e.m(rtjVar.getMapTypePrefix(), ".direction_chevron");
    }

    public final String getId() {
        return "direction_chevron";
    }
}
