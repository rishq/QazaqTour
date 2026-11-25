package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ilz {
    public static final ilz Caution;
    public static final ilz Danger;
    public static final ilz Info;
    public static final ilz TrailClosure;
    public static final /* synthetic */ ilz[] b;
    public static final /* synthetic */ yra c;

    static {
        ilz ilzVar = new ilz("TrailClosure", 0);
        TrailClosure = ilzVar;
        ilz ilzVar2 = new ilz("Caution", 1);
        Caution = ilzVar2;
        ilz ilzVar3 = new ilz("Danger", 2);
        Danger = ilzVar3;
        ilz ilzVar4 = new ilz("Info", 3);
        Info = ilzVar4;
        ilz[] ilzVarArr = {ilzVar, ilzVar2, ilzVar3, ilzVar4};
        b = ilzVarArr;
        c = new yra(ilzVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ilz valueOf(String str) {
        return (ilz) Enum.valueOf(ilz.class, str);
    }

    public static ilz[] values() {
        return (ilz[]) b.clone();
    }
}
