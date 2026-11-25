package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ci6 {
    public static final ci6 Backpack;
    public static final ci6 Bear;
    public static final ci6 Binoculars;
    public static final ci6 Butterfly;
    public static final ci6 Cairn;
    public static final ci6 Deer;
    public static final ci6 Flower;
    public static final ci6 Leaf;
    public static final ci6 None;
    public static final ci6 Sign;
    public static final ci6 Tent;
    public static final /* synthetic */ ci6[] b;
    public static final /* synthetic */ yra c;

    static {
        ci6 ci6Var = new ci6("Backpack", 0);
        Backpack = ci6Var;
        ci6 ci6Var2 = new ci6("Bear", 1);
        Bear = ci6Var2;
        ci6 ci6Var3 = new ci6("Binoculars", 2);
        Binoculars = ci6Var3;
        ci6 ci6Var4 = new ci6("Butterfly", 3);
        Butterfly = ci6Var4;
        ci6 ci6Var5 = new ci6("Cairn", 4);
        Cairn = ci6Var5;
        ci6 ci6Var6 = new ci6("Deer", 5);
        Deer = ci6Var6;
        ci6 ci6Var7 = new ci6("Flower", 6);
        Flower = ci6Var7;
        ci6 ci6Var8 = new ci6("Leaf", 7);
        Leaf = ci6Var8;
        ci6 ci6Var9 = new ci6("Sign", 8);
        Sign = ci6Var9;
        ci6 ci6Var10 = new ci6("Tent", 9);
        Tent = ci6Var10;
        ci6 ci6Var11 = new ci6("None", 10);
        None = ci6Var11;
        ci6[] ci6VarArr = {ci6Var, ci6Var2, ci6Var3, ci6Var4, ci6Var5, ci6Var6, ci6Var7, ci6Var8, ci6Var9, ci6Var10, ci6Var11};
        b = ci6VarArr;
        c = new yra(ci6VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ci6 valueOf(String str) {
        return (ci6) Enum.valueOf(ci6.class, str);
    }

    public static ci6[] values() {
        return (ci6[]) b.clone();
    }
}
