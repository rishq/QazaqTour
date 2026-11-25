package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bsb {
    public static final bsb Easy;
    public static final bsb Hard;
    public static final bsb Moderate;
    public static final bsb Strenuous;
    public static final /* synthetic */ bsb[] b;
    public static final /* synthetic */ yra c;

    static {
        bsb bsbVar = new bsb("Easy", 0);
        Easy = bsbVar;
        bsb bsbVar2 = new bsb("Moderate", 1);
        Moderate = bsbVar2;
        bsb bsbVar3 = new bsb("Hard", 2);
        Hard = bsbVar3;
        bsb bsbVar4 = new bsb("Strenuous", 3);
        Strenuous = bsbVar4;
        bsb[] bsbVarArr = {bsbVar, bsbVar2, bsbVar3, bsbVar4};
        b = bsbVarArr;
        c = new yra(bsbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static bsb valueOf(String str) {
        return (bsb) Enum.valueOf(bsb.class, str);
    }

    public static bsb[] values() {
        return (bsb[]) b.clone();
    }
}
