package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i87 {
    public static final i87 Conditions;
    public static final i87 Pois;
    public static final i87 StaticMap;
    public static final i87 Summary;
    public static final i87 Unknown;
    public static final i87 Waypoints;
    public static final /* synthetic */ i87[] b;
    public static final /* synthetic */ yra c;

    static {
        i87 i87Var = new i87("Conditions", 0);
        Conditions = i87Var;
        i87 i87Var2 = new i87("Pois", 1);
        Pois = i87Var2;
        i87 i87Var3 = new i87("StaticMap", 2);
        StaticMap = i87Var3;
        i87 i87Var4 = new i87("Summary", 3);
        Summary = i87Var4;
        i87 i87Var5 = new i87("Waypoints", 4);
        Waypoints = i87Var5;
        i87 i87Var6 = new i87("Unknown", 5);
        Unknown = i87Var6;
        i87[] i87VarArr = {i87Var, i87Var2, i87Var3, i87Var4, i87Var5, i87Var6};
        b = i87VarArr;
        c = new yra(i87VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static i87 valueOf(String str) {
        return (i87) Enum.valueOf(i87.class, str);
    }

    public static i87[] values() {
        return (i87[]) b.clone();
    }
}
