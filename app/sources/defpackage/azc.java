package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class azc {
    public static final azc Activity;
    public static final azc All;
    public static final azc Difficulty;
    public static final azc ElevationGain;
    public static final azc Features;
    public static final azc Length;
    public static final /* synthetic */ azc[] b;
    public static final /* synthetic */ yra c;

    static {
        azc azcVar = new azc("All", 0);
        All = azcVar;
        azc azcVar2 = new azc("Difficulty", 1);
        Difficulty = azcVar2;
        azc azcVar3 = new azc("Length", 2);
        Length = azcVar3;
        azc azcVar4 = new azc("ElevationGain", 3);
        ElevationGain = azcVar4;
        azc azcVar5 = new azc("Activity", 4);
        Activity = azcVar5;
        azc azcVar6 = new azc("Features", 5);
        Features = azcVar6;
        azc[] azcVarArr = {azcVar, azcVar2, azcVar3, azcVar4, azcVar5, azcVar6};
        b = azcVarArr;
        c = new yra(azcVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static azc valueOf(String str) {
        return (azc) Enum.valueOf(azc.class, str);
    }

    public static azc[] values() {
        return (azc[]) b.clone();
    }
}
