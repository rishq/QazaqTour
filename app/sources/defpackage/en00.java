package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class en00 {
    public static final en00 AirQualityExtremelyPoor;
    public static final en00 AirQualityPoor;
    public static final en00 AirQualityVeryPoor;
    public static final en00 HeatAdvisory;
    public static final en00 HeatExcessiveWarning;
    public static final en00 HeatExcessiveWatch;
    public static final en00 MosquitoHigh;
    public static final en00 MosquitoModerate;
    public static final en00 MosquitoVeryHigh;
    public static final en00 RainExtreme;
    public static final en00 RainSevere;
    public static final en00 SnowExtreme;
    public static final en00 ThunderstormsSevere;
    public static final en00 WindExtreme;
    public static final en00 WindHigh;
    public static final en00 WindSevere;
    public static final /* synthetic */ en00[] b;
    public static final /* synthetic */ yra c;

    static {
        en00 en00Var = new en00("MosquitoModerate", 0);
        MosquitoModerate = en00Var;
        en00 en00Var2 = new en00("MosquitoHigh", 1);
        MosquitoHigh = en00Var2;
        en00 en00Var3 = new en00("MosquitoVeryHigh", 2);
        MosquitoVeryHigh = en00Var3;
        en00 en00Var4 = new en00("AirQualityPoor", 3);
        AirQualityPoor = en00Var4;
        en00 en00Var5 = new en00("AirQualityVeryPoor", 4);
        AirQualityVeryPoor = en00Var5;
        en00 en00Var6 = new en00("AirQualityExtremelyPoor", 5);
        AirQualityExtremelyPoor = en00Var6;
        en00 en00Var7 = new en00("HeatExcessiveWarning", 6);
        HeatExcessiveWarning = en00Var7;
        en00 en00Var8 = new en00("HeatExcessiveWatch", 7);
        HeatExcessiveWatch = en00Var8;
        en00 en00Var9 = new en00("HeatAdvisory", 8);
        HeatAdvisory = en00Var9;
        en00 en00Var10 = new en00("RainSevere", 9);
        RainSevere = en00Var10;
        en00 en00Var11 = new en00("RainExtreme", 10);
        RainExtreme = en00Var11;
        en00 en00Var12 = new en00("SnowExtreme", 11);
        SnowExtreme = en00Var12;
        en00 en00Var13 = new en00("WindHigh", 12);
        WindHigh = en00Var13;
        en00 en00Var14 = new en00("WindSevere", 13);
        WindSevere = en00Var14;
        en00 en00Var15 = new en00("WindExtreme", 14);
        WindExtreme = en00Var15;
        en00 en00Var16 = new en00("ThunderstormsSevere", 15);
        ThunderstormsSevere = en00Var16;
        en00[] en00VarArr = {en00Var, en00Var2, en00Var3, en00Var4, en00Var5, en00Var6, en00Var7, en00Var8, en00Var9, en00Var10, en00Var11, en00Var12, en00Var13, en00Var14, en00Var15, en00Var16};
        b = en00VarArr;
        c = new yra(en00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static en00 valueOf(String str) {
        return (en00) Enum.valueOf(en00.class, str);
    }

    public static en00[] values() {
        return (en00[]) b.clone();
    }
}
