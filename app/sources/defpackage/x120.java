package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x120 {
    public static final x120 Map;
    public static final x120 Recording;
    public static final x120 Trail;
    public static final /* synthetic */ x120[] b;
    public static final /* synthetic */ yra c;

    static {
        x120 x120Var = new x120("Map", 0);
        Map = x120Var;
        x120 x120Var2 = new x120("Trail", 1);
        Trail = x120Var2;
        x120 x120Var3 = new x120("Recording", 2);
        Recording = x120Var3;
        x120[] x120VarArr = {x120Var, x120Var2, x120Var3};
        b = x120VarArr;
        c = new yra(x120VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static x120 valueOf(String str) {
        return (x120) Enum.valueOf(x120.class, str);
    }

    public static x120[] values() {
        return (x120[]) b.clone();
    }
}
