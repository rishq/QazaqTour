package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w2w {
    public static final w2w AssetCopied;
    public static final w2w Copied;
    public static final w2w Saved;
    public static final w2w ShareError;
    public static final /* synthetic */ w2w[] b;
    public static final /* synthetic */ yra c;

    static {
        w2w w2wVar = new w2w("Saved", 0);
        Saved = w2wVar;
        w2w w2wVar2 = new w2w("Copied", 1);
        Copied = w2wVar2;
        w2w w2wVar3 = new w2w("AssetCopied", 2);
        AssetCopied = w2wVar3;
        w2w w2wVar4 = new w2w("ShareError", 3);
        ShareError = w2wVar4;
        w2w[] w2wVarArr = {w2wVar, w2wVar2, w2wVar3, w2wVar4};
        b = w2wVarArr;
        c = new yra(w2wVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static w2w valueOf(String str) {
        return (w2w) Enum.valueOf(w2w.class, str);
    }

    public static w2w[] values() {
        return (w2w[]) b.clone();
    }
}
