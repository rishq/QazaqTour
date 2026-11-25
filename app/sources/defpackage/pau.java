package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pau {
    public static final pau Hike;
    public static final pau MountainBike;
    public static final pau OffroadDrive;
    public static final pau RoadBike;
    public static final pau ScenicDrive;
    public static final /* synthetic */ pau[] b;
    public static final /* synthetic */ yra c;

    static {
        pau pauVar = new pau("Hike", 0);
        Hike = pauVar;
        pau pauVar2 = new pau("RoadBike", 1);
        RoadBike = pauVar2;
        pau pauVar3 = new pau("MountainBike", 2);
        MountainBike = pauVar3;
        pau pauVar4 = new pau("ScenicDrive", 3);
        ScenicDrive = pauVar4;
        pau pauVar5 = new pau("OffroadDrive", 4);
        OffroadDrive = pauVar5;
        pau[] pauVarArr = {pauVar, pauVar2, pauVar3, pauVar4, pauVar5};
        b = pauVarArr;
        c = new yra(pauVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pau valueOf(String str) {
        return (pau) Enum.valueOf(pau.class, str);
    }

    public static pau[] values() {
        return (pau[]) b.clone();
    }
}
