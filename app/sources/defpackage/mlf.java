package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mlf {
    public static final mlf GRANTED;
    public static final mlf NOT_AVAILABLE;
    public static final mlf NOT_GRANTED;
    public static final mlf PARTIALLY_GRANTED;
    public static final /* synthetic */ mlf[] b;
    public static final /* synthetic */ yra c;

    static {
        mlf mlfVar = new mlf("GRANTED", 0);
        GRANTED = mlfVar;
        mlf mlfVar2 = new mlf("PARTIALLY_GRANTED", 1);
        PARTIALLY_GRANTED = mlfVar2;
        mlf mlfVar3 = new mlf("NOT_GRANTED", 2);
        NOT_GRANTED = mlfVar3;
        mlf mlfVar4 = new mlf("NOT_AVAILABLE", 3);
        NOT_AVAILABLE = mlfVar4;
        mlf[] mlfVarArr = {mlfVar, mlfVar2, mlfVar3, mlfVar4};
        b = mlfVarArr;
        c = new yra(mlfVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static mlf valueOf(String str) {
        return (mlf) Enum.valueOf(mlf.class, str);
    }

    public static mlf[] values() {
        return (mlf[]) b.clone();
    }
}
