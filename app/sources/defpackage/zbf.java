package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zbf {
    public static final zbf Cover;
    public static final zbf Main;
    public static final zbf Recommendations;
    public static final zbf Sections;
    public static final zbf Trails;
    public static final /* synthetic */ zbf[] b;
    public static final /* synthetic */ yra c;

    static {
        zbf zbfVar = new zbf("Cover", 0);
        Cover = zbfVar;
        zbf zbfVar2 = new zbf("Main", 1);
        Main = zbfVar2;
        zbf zbfVar3 = new zbf("Sections", 2);
        Sections = zbfVar3;
        zbf zbfVar4 = new zbf("Trails", 3);
        Trails = zbfVar4;
        zbf zbfVar5 = new zbf("Recommendations", 4);
        Recommendations = zbfVar5;
        zbf[] zbfVarArr = {zbfVar, zbfVar2, zbfVar3, zbfVar4, zbfVar5};
        b = zbfVarArr;
        c = new yra(zbfVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static zbf valueOf(String str) {
        return (zbf) Enum.valueOf(zbf.class, str);
    }

    public static zbf[] values() {
        return (zbf[]) b.clone();
    }

    public final String toAnalyticsValue() {
        int i = ybf.a[ordinal()];
        if (i == 1) {
            return "cover";
        }
        if (i == 2) {
            return "main";
        }
        if (i == 3) {
            return "guide_sections";
        }
        if (i == 4) {
            return "guide_trails";
        }
        if (i == 5) {
            return "recommendations";
        }
        k530.a();
        return null;
    }
}
