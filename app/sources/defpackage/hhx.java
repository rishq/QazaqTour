package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hhx {
    public static final hhx Measure;
    public static final hhx Placement;
    public static final /* synthetic */ hhx[] b;
    public static final /* synthetic */ yra c;

    static {
        hhx hhxVar = new hhx("Measure", 0);
        Measure = hhxVar;
        hhx hhxVar2 = new hhx("Placement", 1);
        Placement = hhxVar2;
        hhx[] hhxVarArr = {hhxVar, hhxVar2};
        b = hhxVarArr;
        c = new yra(hhxVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static hhx valueOf(String str) {
        return (hhx) Enum.valueOf(hhx.class, str);
    }

    public static hhx[] values() {
        return (hhx[]) b.clone();
    }
}
