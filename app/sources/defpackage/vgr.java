package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vgr {
    public static final vgr Completed;
    public static final vgr Distance;
    public static final vgr Elevation;
    public static final vgr MovingTime;
    public static final /* synthetic */ vgr[] b;
    public static final /* synthetic */ yra c;

    static {
        vgr vgrVar = new vgr("Distance", 0);
        Distance = vgrVar;
        vgr vgrVar2 = new vgr("Elevation", 1);
        Elevation = vgrVar2;
        vgr vgrVar3 = new vgr("Completed", 2);
        Completed = vgrVar3;
        vgr vgrVar4 = new vgr("MovingTime", 3);
        MovingTime = vgrVar4;
        vgr[] vgrVarArr = {vgrVar, vgrVar2, vgrVar3, vgrVar4};
        b = vgrVarArr;
        c = new yra(vgrVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static vgr valueOf(String str) {
        return (vgr) Enum.valueOf(vgr.class, str);
    }

    public static vgr[] values() {
        return (vgr[]) b.clone();
    }
}
