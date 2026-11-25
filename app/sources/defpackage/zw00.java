package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zw00 {
    public static final zw00 DogFriendly;
    public static final zw00 EpicViews;
    public static final zw00 HiddenGems;
    public static final zw00 KidFriendly;
    public static final zw00 PopularTrails;
    public static final /* synthetic */ zw00[] b;
    public static final /* synthetic */ yra c;

    static {
        zw00 zw00Var = new zw00("DogFriendly", 0);
        DogFriendly = zw00Var;
        zw00 zw00Var2 = new zw00("KidFriendly", 1);
        KidFriendly = zw00Var2;
        zw00 zw00Var3 = new zw00("PopularTrails", 2);
        PopularTrails = zw00Var3;
        zw00 zw00Var4 = new zw00("HiddenGems", 3);
        HiddenGems = zw00Var4;
        zw00 zw00Var5 = new zw00("EpicViews", 4);
        EpicViews = zw00Var5;
        zw00[] zw00VarArr = {zw00Var, zw00Var2, zw00Var3, zw00Var4, zw00Var5};
        b = zw00VarArr;
        c = new yra(zw00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static zw00 valueOf(String str) {
        return (zw00) Enum.valueOf(zw00.class, str);
    }

    public static zw00[] values() {
        return (zw00[]) b.clone();
    }
}
