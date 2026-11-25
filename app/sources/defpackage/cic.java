package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cic {
    public static final cic DYNAMIC_RANGE;
    public static final cic FPS_RANGE;
    public static final cic IMAGE_FORMAT;
    public static final cic VIDEO_STABILIZATION;
    public static final /* synthetic */ cic[] b;
    public static final /* synthetic */ yra c;

    static {
        cic cicVar = new cic("DYNAMIC_RANGE", 0);
        DYNAMIC_RANGE = cicVar;
        cic cicVar2 = new cic("FPS_RANGE", 1);
        FPS_RANGE = cicVar2;
        cic cicVar3 = new cic("VIDEO_STABILIZATION", 2);
        VIDEO_STABILIZATION = cicVar3;
        cic cicVar4 = new cic("IMAGE_FORMAT", 3);
        IMAGE_FORMAT = cicVar4;
        cic[] cicVarArr = {cicVar, cicVar2, cicVar3, cicVar4};
        b = cicVarArr;
        c = new yra(cicVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static cic valueOf(String str) {
        return (cic) Enum.valueOf(cic.class, str);
    }

    public static cic[] values() {
        return (cic[]) b.clone();
    }
}
