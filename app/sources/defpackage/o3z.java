package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o3z {
    public static final o3z ClosedTooltip;
    public static final o3z CtaClicked;
    public static final o3z TooltipFeatureClicked;
    public static final /* synthetic */ o3z[] b;
    public static final /* synthetic */ yra c;

    static {
        o3z o3zVar = new o3z("ClosedTooltip", 0);
        ClosedTooltip = o3zVar;
        o3z o3zVar2 = new o3z("CtaClicked", 1);
        CtaClicked = o3zVar2;
        o3z o3zVar3 = new o3z("TooltipFeatureClicked", 2);
        TooltipFeatureClicked = o3zVar3;
        o3z[] o3zVarArr = {o3zVar, o3zVar2, o3zVar3};
        b = o3zVarArr;
        c = new yra(o3zVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static o3z valueOf(String str) {
        return (o3z) Enum.valueOf(o3z.class, str);
    }

    public static o3z[] values() {
        return (o3z[]) b.clone();
    }
}
