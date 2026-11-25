package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sl9 {
    public static final sl9 Cancel;
    public static final sl9 Drag;
    public static final sl9 Timeout;
    public static final sl9 Up;
    public static final /* synthetic */ sl9[] b;
    public static final /* synthetic */ yra c;

    static {
        sl9 sl9Var = new sl9("Up", 0);
        Up = sl9Var;
        sl9 sl9Var2 = new sl9("Drag", 1);
        Drag = sl9Var2;
        sl9 sl9Var3 = new sl9("Timeout", 2);
        Timeout = sl9Var3;
        sl9 sl9Var4 = new sl9("Cancel", 3);
        Cancel = sl9Var4;
        sl9[] sl9VarArr = {sl9Var, sl9Var2, sl9Var3, sl9Var4};
        b = sl9VarArr;
        c = new yra(sl9VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static sl9 valueOf(String str) {
        return (sl9) Enum.valueOf(sl9.class, str);
    }

    public static sl9[] values() {
        return (sl9[]) b.clone();
    }
}
