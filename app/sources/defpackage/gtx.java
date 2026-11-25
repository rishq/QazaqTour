package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gtx {
    public static final gtx JPEG;
    public static final gtx JPEG_R;
    public static final gtx PRIV;
    public static final gtx RAW;
    public static final gtx YUV;
    public static final /* synthetic */ gtx[] b;
    public static final /* synthetic */ yra c;

    static {
        gtx gtxVar = new gtx("PRIV", 0);
        PRIV = gtxVar;
        gtx gtxVar2 = new gtx("YUV", 1);
        YUV = gtxVar2;
        gtx gtxVar3 = new gtx("JPEG", 2);
        JPEG = gtxVar3;
        gtx gtxVar4 = new gtx("JPEG_R", 3);
        JPEG_R = gtxVar4;
        gtx gtxVar5 = new gtx("RAW", 4);
        RAW = gtxVar5;
        gtx[] gtxVarArr = {gtxVar, gtxVar2, gtxVar3, gtxVar4, gtxVar5};
        b = gtxVarArr;
        c = new yra(gtxVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static gtx valueOf(String str) {
        return (gtx) Enum.valueOf(gtx.class, str);
    }

    public static gtx[] values() {
        return (gtx[]) b.clone();
    }
}
