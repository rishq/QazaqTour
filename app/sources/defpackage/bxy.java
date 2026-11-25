package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bxy {
    public static final bxy Indeterminate;
    public static final bxy Off;
    public static final bxy On;
    public static final /* synthetic */ bxy[] b;
    public static final /* synthetic */ yra c;

    static {
        bxy bxyVar = new bxy("On", 0);
        On = bxyVar;
        bxy bxyVar2 = new bxy("Off", 1);
        Off = bxyVar2;
        bxy bxyVar3 = new bxy("Indeterminate", 2);
        Indeterminate = bxyVar3;
        bxy[] bxyVarArr = {bxyVar, bxyVar2, bxyVar3};
        b = bxyVarArr;
        c = new yra(bxyVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static bxy valueOf(String str) {
        return (bxy) Enum.valueOf(bxy.class, str);
    }

    public static bxy[] values() {
        return (bxy[]) b.clone();
    }
}
