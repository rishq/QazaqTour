package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kl4 {
    public static final kl4 MultiSelect;
    public static final kl4 SingleSelect;
    public static final /* synthetic */ kl4[] b;
    public static final /* synthetic */ yra c;

    static {
        kl4 kl4Var = new kl4("SingleSelect", 0);
        SingleSelect = kl4Var;
        kl4 kl4Var2 = new kl4("MultiSelect", 1);
        MultiSelect = kl4Var2;
        kl4[] kl4VarArr = {kl4Var, kl4Var2};
        b = kl4VarArr;
        c = new yra(kl4VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static kl4 valueOf(String str) {
        return (kl4) Enum.valueOf(kl4.class, str);
    }

    public static kl4[] values() {
        return (kl4[]) b.clone();
    }
}
