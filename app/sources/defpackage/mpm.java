package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mpm {
    public static final mpm Active;
    public static final mpm Loading;
    public static final mpm None;
    public static final mpm SegmentSwitch;
    public static final /* synthetic */ mpm[] b;
    public static final /* synthetic */ yra c;

    static {
        mpm mpmVar = new mpm("None", 0);
        None = mpmVar;
        mpm mpmVar2 = new mpm("Loading", 1);
        Loading = mpmVar2;
        mpm mpmVar3 = new mpm("Active", 2);
        Active = mpmVar3;
        mpm mpmVar4 = new mpm("SegmentSwitch", 3);
        SegmentSwitch = mpmVar4;
        mpm[] mpmVarArr = {mpmVar, mpmVar2, mpmVar3, mpmVar4};
        b = mpmVarArr;
        c = new yra(mpmVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static mpm valueOf(String str) {
        return (mpm) Enum.valueOf(mpm.class, str);
    }

    public static mpm[] values() {
        return (mpm[]) b.clone();
    }
}
