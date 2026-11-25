package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ept {
    public static final ept Half;
    public static final ept Whole;
    public static final /* synthetic */ ept[] b;
    public static final /* synthetic */ yra c;

    static {
        ept eptVar = new ept("Whole", 0);
        Whole = eptVar;
        ept eptVar2 = new ept("Half", 1);
        Half = eptVar2;
        ept[] eptVarArr = {eptVar, eptVar2};
        b = eptVarArr;
        c = new yra(eptVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ept valueOf(String str) {
        return (ept) Enum.valueOf(ept.class, str);
    }

    public static ept[] values() {
        return (ept[]) b.clone();
    }
}
