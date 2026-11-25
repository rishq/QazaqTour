package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fil {
    public static final fil Default;
    public static final fil PreventUserInput;
    public static final fil UserInput;
    public static final /* synthetic */ fil[] b;
    public static final /* synthetic */ yra c;

    static {
        fil filVar = new fil("Default", 0);
        Default = filVar;
        fil filVar2 = new fil("UserInput", 1);
        UserInput = filVar2;
        fil filVar3 = new fil("PreventUserInput", 2);
        PreventUserInput = filVar3;
        fil[] filVarArr = {filVar, filVar2, filVar3};
        b = filVarArr;
        c = new yra(filVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static fil valueOf(String str) {
        return (fil) Enum.valueOf(fil.class, str);
    }

    public static fil[] values() {
        return (fil[]) b.clone();
    }
}
