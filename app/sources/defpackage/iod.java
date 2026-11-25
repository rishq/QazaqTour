package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iod {
    public static final iod FOLLOWERS;
    public static final iod FOLLOWING;
    public static final iod MUTUAL_CONNECTIONS;
    public static final /* synthetic */ iod[] b;
    public static final /* synthetic */ yra c;

    static {
        iod iodVar = new iod("MUTUAL_CONNECTIONS", 0);
        MUTUAL_CONNECTIONS = iodVar;
        iod iodVar2 = new iod("FOLLOWERS", 1);
        FOLLOWERS = iodVar2;
        iod iodVar3 = new iod("FOLLOWING", 2);
        FOLLOWING = iodVar3;
        iod[] iodVarArr = {iodVar, iodVar2, iodVar3};
        b = iodVarArr;
        c = new yra(iodVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static iod valueOf(String str) {
        return (iod) Enum.valueOf(iod.class, str);
    }

    public static iod[] values() {
        return (iod[]) b.clone();
    }
}
