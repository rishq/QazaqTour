package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fqo {
    public static final fqo Heatmap;
    public static final fqo PrecipitationIntensity;
    public static final fqo SnowDepth;
    public static final fqo SurfaceType;
    public static final fqo Temperature;
    public static final /* synthetic */ fqo[] b;
    public static final /* synthetic */ yra c;

    static {
        fqo fqoVar = new fqo("Temperature", 0);
        Temperature = fqoVar;
        fqo fqoVar2 = new fqo("PrecipitationIntensity", 1);
        PrecipitationIntensity = fqoVar2;
        fqo fqoVar3 = new fqo("SnowDepth", 2);
        SnowDepth = fqoVar3;
        fqo fqoVar4 = new fqo("Heatmap", 3);
        Heatmap = fqoVar4;
        fqo fqoVar5 = new fqo("SurfaceType", 4);
        SurfaceType = fqoVar5;
        fqo[] fqoVarArr = {fqoVar, fqoVar2, fqoVar3, fqoVar4, fqoVar5};
        b = fqoVarArr;
        c = new yra(fqoVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static fqo valueOf(String str) {
        return (fqo) Enum.valueOf(fqo.class, str);
    }

    public static fqo[] values() {
        return (fqo[]) b.clone();
    }
}
