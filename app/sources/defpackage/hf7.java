package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hf7 {
    public static final hf7 Default;
    public static final hf7 End;
    public static final hf7 OutAndBack;
    public static final hf7 Start;
    public static final /* synthetic */ hf7[] b;
    public static final /* synthetic */ yra c;

    static {
        hf7 hf7Var = new hf7("Start", 0);
        Start = hf7Var;
        hf7 hf7Var2 = new hf7("Default", 1);
        Default = hf7Var2;
        hf7 hf7Var3 = new hf7("End", 2);
        End = hf7Var3;
        hf7 hf7Var4 = new hf7("OutAndBack", 3);
        OutAndBack = hf7Var4;
        hf7[] hf7VarArr = {hf7Var, hf7Var2, hf7Var3, hf7Var4};
        b = hf7VarArr;
        c = new yra(hf7VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static hf7 valueOf(String str) {
        return (hf7) Enum.valueOf(hf7.class, str);
    }

    public static hf7[] values() {
        return (hf7[]) b.clone();
    }
}
