package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lk00 {
    public static final lk00 AssetCopied;
    public static final lk00 Copied;
    public static final lk00 Saved;
    public static final lk00 ShareError;
    public static final /* synthetic */ lk00[] b;
    public static final /* synthetic */ yra c;

    static {
        lk00 lk00Var = new lk00("Saved", 0);
        Saved = lk00Var;
        lk00 lk00Var2 = new lk00("Copied", 1);
        Copied = lk00Var2;
        lk00 lk00Var3 = new lk00("AssetCopied", 2);
        AssetCopied = lk00Var3;
        lk00 lk00Var4 = new lk00("ShareError", 3);
        ShareError = lk00Var4;
        lk00[] lk00VarArr = {lk00Var, lk00Var2, lk00Var3, lk00Var4};
        b = lk00VarArr;
        c = new yra(lk00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static lk00 valueOf(String str) {
        return (lk00) Enum.valueOf(lk00.class, str);
    }

    public static lk00[] values() {
        return (lk00[]) b.clone();
    }
}
