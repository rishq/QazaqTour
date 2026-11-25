package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rvh {
    public static final rvh Horizontal;
    public static final rvh Vertical;
    public static final /* synthetic */ rvh[] b;
    public static final /* synthetic */ yra c;

    static {
        rvh rvhVar = new rvh("Horizontal", 0);
        Horizontal = rvhVar;
        rvh rvhVar2 = new rvh("Vertical", 1);
        Vertical = rvhVar2;
        rvh[] rvhVarArr = {rvhVar, rvhVar2};
        b = rvhVarArr;
        c = new yra(rvhVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rvh valueOf(String str) {
        return (rvh) Enum.valueOf(rvh.class, str);
    }

    public static rvh[] values() {
        return (rvh[]) b.clone();
    }
}
