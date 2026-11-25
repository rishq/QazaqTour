package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vx20 {
    public static final vx20 AirQualityExtremelyPoor;
    public static final vx20 AirQualityPoor;
    public static final vx20 AirQualityVeryPoor;
    public static final vx20 HeatAdvisory;
    public static final vx20 HeatExcessiveWarning;
    public static final vx20 HeatExcessiveWatch;
    public static final vx20 MosquitoHigh;
    public static final vx20 MosquitoModerate;
    public static final vx20 MosquitoVeryHigh;
    public static final vx20 RainExtreme;
    public static final vx20 RainSevere;
    public static final vx20 SnowExtreme;
    public static final vx20 ThunderstormsSevere;
    public static final vx20 WindExtreme;
    public static final vx20 WindHigh;
    public static final vx20 WindSevere;
    public static final /* synthetic */ vx20[] b;
    public static final /* synthetic */ yra c;

    static {
        vx20 vx20Var = new vx20("MosquitoModerate", 0);
        MosquitoModerate = vx20Var;
        vx20 vx20Var2 = new vx20("MosquitoHigh", 1);
        MosquitoHigh = vx20Var2;
        vx20 vx20Var3 = new vx20("MosquitoVeryHigh", 2);
        MosquitoVeryHigh = vx20Var3;
        vx20 vx20Var4 = new vx20("AirQualityPoor", 3);
        AirQualityPoor = vx20Var4;
        vx20 vx20Var5 = new vx20("AirQualityVeryPoor", 4);
        AirQualityVeryPoor = vx20Var5;
        vx20 vx20Var6 = new vx20("AirQualityExtremelyPoor", 5);
        AirQualityExtremelyPoor = vx20Var6;
        vx20 vx20Var7 = new vx20("HeatExcessiveWarning", 6);
        HeatExcessiveWarning = vx20Var7;
        vx20 vx20Var8 = new vx20("HeatExcessiveWatch", 7);
        HeatExcessiveWatch = vx20Var8;
        vx20 vx20Var9 = new vx20("HeatAdvisory", 8);
        HeatAdvisory = vx20Var9;
        vx20 vx20Var10 = new vx20("RainSevere", 9);
        RainSevere = vx20Var10;
        vx20 vx20Var11 = new vx20("RainExtreme", 10);
        RainExtreme = vx20Var11;
        vx20 vx20Var12 = new vx20("SnowExtreme", 11);
        SnowExtreme = vx20Var12;
        vx20 vx20Var13 = new vx20("WindHigh", 12);
        WindHigh = vx20Var13;
        vx20 vx20Var14 = new vx20("WindSevere", 13);
        WindSevere = vx20Var14;
        vx20 vx20Var15 = new vx20("WindExtreme", 14);
        WindExtreme = vx20Var15;
        vx20 vx20Var16 = new vx20("ThunderstormsSevere", 15);
        ThunderstormsSevere = vx20Var16;
        vx20[] vx20VarArr = {vx20Var, vx20Var2, vx20Var3, vx20Var4, vx20Var5, vx20Var6, vx20Var7, vx20Var8, vx20Var9, vx20Var10, vx20Var11, vx20Var12, vx20Var13, vx20Var14, vx20Var15, vx20Var16};
        b = vx20VarArr;
        c = new yra(vx20VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static vx20 valueOf(String str) {
        return (vx20) Enum.valueOf(vx20.class, str);
    }

    public static vx20[] values() {
        return (vx20[]) b.clone();
    }
}
