package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class tov {
    public static final rov Companion;
    public static final tov Hike;
    public static final tov MountainBike;
    public static final tov OffroadDrive;
    public static final tov RoadBike;
    public static final tov ScenicDrive;
    public static final xvh b;
    public static final /* synthetic */ tov[] c;
    public static final /* synthetic */ yra d;

    static {
        tov tovVar = new tov("Hike", 0);
        Hike = tovVar;
        tov tovVar2 = new tov("RoadBike", 1);
        RoadBike = tovVar2;
        tov tovVar3 = new tov("MountainBike", 2);
        MountainBike = tovVar3;
        tov tovVar4 = new tov("ScenicDrive", 3);
        ScenicDrive = tovVar4;
        tov tovVar5 = new tov("OffroadDrive", 4);
        OffroadDrive = tovVar5;
        tov[] tovVarArr = {tovVar, tovVar2, tovVar3, tovVar4, tovVar5};
        c = tovVarArr;
        d = new yra(tovVarArr);
        Companion = new rov();
        b = myh.a(f2i.PUBLICATION, new mcu((byte) 27));
    }

    public static wra getEntries() {
        return d;
    }

    public static tov valueOf(String str) {
        return (tov) Enum.valueOf(tov.class, str);
    }

    public static tov[] values() {
        return (tov[]) c.clone();
    }

    public final pau toDomain() {
        int i = sov.a[ordinal()];
        if (i == 1) {
            return pau.Hike;
        }
        if (i == 2) {
            return pau.RoadBike;
        }
        if (i == 3) {
            return pau.MountainBike;
        }
        if (i == 4) {
            return pau.ScenicDrive;
        }
        if (i == 5) {
            return pau.OffroadDrive;
        }
        k530.a();
        return null;
    }
}
