package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mp9 {
    public static final mp9 Collapsed;
    public static final mp9 Expanded;
    public static final /* synthetic */ mp9[] b;
    public static final /* synthetic */ yra c;

    static {
        mp9 mp9Var = new mp9("Collapsed", 0);
        Collapsed = mp9Var;
        mp9 mp9Var2 = new mp9("Expanded", 1);
        Expanded = mp9Var2;
        mp9[] mp9VarArr = {mp9Var, mp9Var2};
        b = mp9VarArr;
        c = new yra(mp9VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static mp9 valueOf(String str) {
        return (mp9) Enum.valueOf(mp9.class, str);
    }

    public static mp9[] values() {
        return (mp9[]) b.clone();
    }
}
