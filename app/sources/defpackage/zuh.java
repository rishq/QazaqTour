package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zuh {
    public static final zuh InLayoutBlock;
    public static final zuh InMeasureBlock;
    public static final zuh NotUsed;
    public static final /* synthetic */ zuh[] b;
    public static final /* synthetic */ yra c;

    static {
        zuh zuhVar = new zuh("InMeasureBlock", 0);
        InMeasureBlock = zuhVar;
        zuh zuhVar2 = new zuh("InLayoutBlock", 1);
        InLayoutBlock = zuhVar2;
        zuh zuhVar3 = new zuh("NotUsed", 2);
        NotUsed = zuhVar3;
        zuh[] zuhVarArr = {zuhVar, zuhVar2, zuhVar3};
        b = zuhVarArr;
        c = new yra(zuhVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static zuh valueOf(String str) {
        return (zuh) Enum.valueOf(zuh.class, str);
    }

    public static zuh[] values() {
        return (zuh[]) b.clone();
    }
}
