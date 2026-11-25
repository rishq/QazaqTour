package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ywt {
    public static final ywt Error;
    public static final ywt Unknown;
    public static final /* synthetic */ ywt[] b;
    public static final /* synthetic */ yra c;

    static {
        ywt ywtVar = new ywt("Error", 0);
        Error = ywtVar;
        ywt ywtVar2 = new ywt("Unknown", 1);
        Unknown = ywtVar2;
        ywt[] ywtVarArr = {ywtVar, ywtVar2};
        b = ywtVarArr;
        c = new yra(ywtVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ywt valueOf(String str) {
        return (ywt) Enum.valueOf(ywt.class, str);
    }

    public static ywt[] values() {
        return (ywt[]) b.clone();
    }
}
