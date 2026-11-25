package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rgh {
    public static final rgh IN;
    public static final rgh INVARIANT;
    public static final rgh OUT;
    public static final /* synthetic */ rgh[] b;
    public static final /* synthetic */ yra c;

    static {
        rgh rghVar = new rgh("INVARIANT", 0);
        INVARIANT = rghVar;
        rgh rghVar2 = new rgh("IN", 1);
        IN = rghVar2;
        rgh rghVar3 = new rgh("OUT", 2);
        OUT = rghVar3;
        rgh[] rghVarArr = {rghVar, rghVar2, rghVar3};
        b = rghVarArr;
        c = new yra(rghVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rgh valueOf(String str) {
        return (rgh) Enum.valueOf(rgh.class, str);
    }

    public static rgh[] values() {
        return (rgh[]) b.clone();
    }
}
