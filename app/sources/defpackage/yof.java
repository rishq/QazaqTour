package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yof {
    public static final yof Error;
    public static final yof Loading;
    public static final yof Success;
    public static final /* synthetic */ yof[] b;
    public static final /* synthetic */ yra c;

    static {
        yof yofVar = new yof("Loading", 0);
        Loading = yofVar;
        yof yofVar2 = new yof("Error", 1);
        Error = yofVar2;
        yof yofVar3 = new yof("Success", 2);
        Success = yofVar3;
        yof[] yofVarArr = {yofVar, yofVar2, yofVar3};
        b = yofVarArr;
        c = new yra(yofVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static yof valueOf(String str) {
        return (yof) Enum.valueOf(yof.class, str);
    }

    public static yof[] values() {
        return (yof[]) b.clone();
    }
}
