package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zcq implements lzq {
    public static final zcq CollapsedOffsetX;
    public static final zcq CollapsedOffsetY;
    public static final zcq TextWithinPillOffsetX;
    public static final zcq TextWithinPillOffsetY;
    public static final zcq TrailPinTargetsEnabled;
    public static final zcq TrailingStatePillOffsetX;
    public static final zcq TrailingStatePillOffsetY;
    public static final zcq WholePillOffsetX;
    public static final zcq WholePillOffsetY;
    public static final /* synthetic */ zcq[] b;
    public static final /* synthetic */ yra c;

    static {
        zcq zcqVar = new zcq("TrailPinTargetsEnabled", 0);
        TrailPinTargetsEnabled = zcqVar;
        zcq zcqVar2 = new zcq("CollapsedOffsetX", 1);
        CollapsedOffsetX = zcqVar2;
        zcq zcqVar3 = new zcq("CollapsedOffsetY", 2);
        CollapsedOffsetY = zcqVar3;
        zcq zcqVar4 = new zcq("WholePillOffsetX", 3);
        WholePillOffsetX = zcqVar4;
        zcq zcqVar5 = new zcq("WholePillOffsetY", 4);
        WholePillOffsetY = zcqVar5;
        zcq zcqVar6 = new zcq("TextWithinPillOffsetX", 5);
        TextWithinPillOffsetX = zcqVar6;
        zcq zcqVar7 = new zcq("TextWithinPillOffsetY", 6);
        TextWithinPillOffsetY = zcqVar7;
        zcq zcqVar8 = new zcq("TrailingStatePillOffsetX", 7);
        TrailingStatePillOffsetX = zcqVar8;
        zcq zcqVar9 = new zcq("TrailingStatePillOffsetY", 8);
        TrailingStatePillOffsetY = zcqVar9;
        zcq[] zcqVarArr = {zcqVar, zcqVar2, zcqVar3, zcqVar4, zcqVar5, zcqVar6, zcqVar7, zcqVar8, zcqVar9};
        b = zcqVarArr;
        c = new yra(zcqVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static zcq valueOf(String str) {
        return (zcq) Enum.valueOf(zcq.class, str);
    }

    public static zcq[] values() {
        return (zcq[]) b.clone();
    }

    @Override // defpackage.lzq
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }
}
