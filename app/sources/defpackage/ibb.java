package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ibb {
    public static final ibb Full;
    public static final ibb Mini;
    public static final ibb Unknown;
    public static final /* synthetic */ ibb[] b;
    public static final /* synthetic */ yra c;

    static {
        ibb ibbVar = new ibb("Full", 0);
        Full = ibbVar;
        ibb ibbVar2 = new ibb("Mini", 1);
        Mini = ibbVar2;
        ibb ibbVar3 = new ibb("Unknown", 2);
        Unknown = ibbVar3;
        ibb[] ibbVarArr = {ibbVar, ibbVar2, ibbVar3};
        b = ibbVarArr;
        c = new yra(ibbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ibb valueOf(String str) {
        return (ibb) Enum.valueOf(ibb.class, str);
    }

    public static ibb[] values() {
        return (ibb[]) b.clone();
    }
}
