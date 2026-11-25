package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fi {
    public static final fi Backpacking;
    public static final fi BikeTouring;
    public static final fi Camping;
    public static final fi Hiking;
    public static final fi MountainBiking;
    public static final fi OffRoadDriving;
    public static final fi RoadBiking;
    public static final fi Running;
    public static final fi ScenicDriving;
    public static final fi TrailRunning;
    public static final fi Walking;
    public static final /* synthetic */ fi[] b;
    public static final /* synthetic */ yra c;

    static {
        fi fiVar = new fi("Camping", 0);
        Camping = fiVar;
        fi fiVar2 = new fi("Hiking", 1);
        Hiking = fiVar2;
        fi fiVar3 = new fi("MountainBiking", 2);
        MountainBiking = fiVar3;
        fi fiVar4 = new fi("OffRoadDriving", 3);
        OffRoadDriving = fiVar4;
        fi fiVar5 = new fi("RoadBiking", 4);
        RoadBiking = fiVar5;
        fi fiVar6 = new fi("ScenicDriving", 5);
        ScenicDriving = fiVar6;
        fi fiVar7 = new fi("Walking", 6);
        Walking = fiVar7;
        fi fiVar8 = new fi("Backpacking", 7);
        Backpacking = fiVar8;
        fi fiVar9 = new fi("BikeTouring", 8);
        BikeTouring = fiVar9;
        fi fiVar10 = new fi("Running", 9);
        Running = fiVar10;
        fi fiVar11 = new fi("TrailRunning", 10);
        TrailRunning = fiVar11;
        fi[] fiVarArr = {fiVar, fiVar2, fiVar3, fiVar4, fiVar5, fiVar6, fiVar7, fiVar8, fiVar9, fiVar10, fiVar11};
        b = fiVarArr;
        c = new yra(fiVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static fi valueOf(String str) {
        return (fi) Enum.valueOf(fi.class, str);
    }

    public static fi[] values() {
        return (fi[]) b.clone();
    }
}
