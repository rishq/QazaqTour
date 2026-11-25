package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y2i {
    public static final y2i CenterFill;
    public static final y2i CenterSymmetric;
    public static final y2i Left;
    public static final y2i Right;
    public static final /* synthetic */ y2i[] b;
    public static final /* synthetic */ yra c;

    static {
        y2i y2iVar = new y2i("Left", 0);
        Left = y2iVar;
        y2i y2iVar2 = new y2i("Right", 1);
        Right = y2iVar2;
        y2i y2iVar3 = new y2i("CenterSymmetric", 2);
        CenterSymmetric = y2iVar3;
        y2i y2iVar4 = new y2i("CenterFill", 3);
        CenterFill = y2iVar4;
        y2i[] y2iVarArr = {y2iVar, y2iVar2, y2iVar3, y2iVar4};
        b = y2iVarArr;
        c = new yra(y2iVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static y2i valueOf(String str) {
        return (y2i) Enum.valueOf(y2i.class, str);
    }

    public static y2i[] values() {
        return (y2i[]) b.clone();
    }
}
