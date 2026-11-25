package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gkj {
    public static final gkj IsNotPlaced;
    public static final gkj IsPlacedInApproach;
    public static final gkj IsPlacedInLookahead;
    public static final /* synthetic */ gkj[] b;
    public static final /* synthetic */ yra c;

    static {
        gkj gkjVar = new gkj("IsPlacedInLookahead", 0);
        IsPlacedInLookahead = gkjVar;
        gkj gkjVar2 = new gkj("IsPlacedInApproach", 1);
        IsPlacedInApproach = gkjVar2;
        gkj gkjVar3 = new gkj("IsNotPlaced", 2);
        IsNotPlaced = gkjVar3;
        gkj[] gkjVarArr = {gkjVar, gkjVar2, gkjVar3};
        b = gkjVarArr;
        c = new yra(gkjVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static gkj valueOf(String str) {
        return (gkj) Enum.valueOf(gkj.class, str);
    }

    public static gkj[] values() {
        return (gkj[]) b.clone();
    }
}
