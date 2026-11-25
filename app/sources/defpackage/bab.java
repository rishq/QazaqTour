package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bab {
    public static final bab Activity;
    public static final bab AllFilters;
    public static final bab Difficulty;
    public static final bab ElevationGain;
    public static final bab Features;
    public static final bab Length;
    public static final /* synthetic */ bab[] b;
    public static final /* synthetic */ yra c;

    static {
        bab babVar = new bab("AllFilters", 0);
        AllFilters = babVar;
        bab babVar2 = new bab("Difficulty", 1);
        Difficulty = babVar2;
        bab babVar3 = new bab("Length", 2);
        Length = babVar3;
        bab babVar4 = new bab("ElevationGain", 3);
        ElevationGain = babVar4;
        bab babVar5 = new bab("Activity", 4);
        Activity = babVar5;
        bab babVar6 = new bab("Features", 5);
        Features = babVar6;
        bab[] babVarArr = {babVar, babVar2, babVar3, babVar4, babVar5, babVar6};
        b = babVarArr;
        c = new yra(babVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static bab valueOf(String str) {
        return (bab) Enum.valueOf(bab.class, str);
    }

    public static bab[] values() {
        return (bab[]) b.clone();
    }
}
