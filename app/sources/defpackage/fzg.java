package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fzg {
    public static final fzg Height;
    public static final fzg Width;
    public static final /* synthetic */ fzg[] b;
    public static final /* synthetic */ yra c;

    static {
        fzg fzgVar = new fzg("Width", 0);
        Width = fzgVar;
        fzg fzgVar2 = new fzg("Height", 1);
        Height = fzgVar2;
        fzg[] fzgVarArr = {fzgVar, fzgVar2};
        b = fzgVarArr;
        c = new yra(fzgVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static fzg valueOf(String str) {
        return (fzg) Enum.valueOf(fzg.class, str);
    }

    public static fzg[] values() {
        return (fzg[]) b.clone();
    }
}
