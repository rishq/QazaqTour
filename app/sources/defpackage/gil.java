package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gil {
    public static final gil Default;
    public static final gil PreventUserInput;
    public static final gil UserInput;
    public static final /* synthetic */ gil[] b;
    public static final /* synthetic */ yra c;

    static {
        gil gilVar = new gil("Default", 0);
        Default = gilVar;
        gil gilVar2 = new gil("UserInput", 1);
        UserInput = gilVar2;
        gil gilVar3 = new gil("PreventUserInput", 2);
        PreventUserInput = gilVar3;
        gil[] gilVarArr = {gilVar, gilVar2, gilVar3};
        b = gilVarArr;
        c = new yra(gilVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static gil valueOf(String str) {
        return (gil) Enum.valueOf(gil.class, str);
    }

    public static gil[] values() {
        return (gil[]) b.clone();
    }
}
