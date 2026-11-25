package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z0e implements ko1 {
    public static final z0e Navigate;
    public static final z0e SaveLists;
    public static final /* synthetic */ z0e[] b;
    public static final /* synthetic */ yra c;

    static {
        z0e z0eVar = new z0e("Navigate", 0);
        Navigate = z0eVar;
        z0e z0eVar2 = new z0e("SaveLists", 1);
        SaveLists = z0eVar2;
        z0e[] z0eVarArr = {z0eVar, z0eVar2};
        b = z0eVarArr;
        c = new yra(z0eVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static z0e valueOf(String str) {
        return (z0e) Enum.valueOf(z0e.class, str);
    }

    public static z0e[] values() {
        return (z0e[]) b.clone();
    }
}
