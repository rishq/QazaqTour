package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zcm {
    public static final zcm MiniCardSwipe;
    public static final zcm None;
    public static final zcm Other;
    public static final zcm ScreenTap;
    public static final /* synthetic */ zcm[] b;
    public static final /* synthetic */ yra c;

    static {
        zcm zcmVar = new zcm("MiniCardSwipe", 0);
        MiniCardSwipe = zcmVar;
        zcm zcmVar2 = new zcm("ScreenTap", 1);
        ScreenTap = zcmVar2;
        zcm zcmVar3 = new zcm("Other", 2);
        Other = zcmVar3;
        zcm zcmVar4 = new zcm("None", 3);
        None = zcmVar4;
        zcm[] zcmVarArr = {zcmVar, zcmVar2, zcmVar3, zcmVar4};
        b = zcmVarArr;
        c = new yra(zcmVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static zcm valueOf(String str) {
        return (zcm) Enum.valueOf(zcm.class, str);
    }

    public static zcm[] values() {
        return (zcm[]) b.clone();
    }
}
