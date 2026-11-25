package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iip implements lzq {
    public static final iip ParkPassportLatitude;
    public static final iip ParkPassportLongitude;
    public static final iip ParkPassportMockStampBookAssets;
    public static final /* synthetic */ iip[] b;
    public static final /* synthetic */ yra c;

    static {
        iip iipVar = new iip("ParkPassportLatitude", 0);
        ParkPassportLatitude = iipVar;
        iip iipVar2 = new iip("ParkPassportLongitude", 1);
        ParkPassportLongitude = iipVar2;
        iip iipVar3 = new iip("ParkPassportMockStampBookAssets", 2);
        ParkPassportMockStampBookAssets = iipVar3;
        iip[] iipVarArr = {iipVar, iipVar2, iipVar3};
        b = iipVarArr;
        c = new yra(iipVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static iip valueOf(String str) {
        return (iip) Enum.valueOf(iip.class, str);
    }

    public static iip[] values() {
        return (iip[]) b.clone();
    }

    @Override // defpackage.lzq
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }
}
