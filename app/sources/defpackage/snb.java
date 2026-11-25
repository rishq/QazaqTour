package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class snb {
    public static final snb Easy;
    public static final snb Hard;
    public static final snb Moderate;
    public static final snb Strenuous;
    public static final /* synthetic */ snb[] b;
    public static final /* synthetic */ yra c;

    static {
        snb snbVar = new snb("Easy", 0);
        Easy = snbVar;
        snb snbVar2 = new snb("Moderate", 1);
        Moderate = snbVar2;
        snb snbVar3 = new snb("Hard", 2);
        Hard = snbVar3;
        snb snbVar4 = new snb("Strenuous", 3);
        Strenuous = snbVar4;
        snb[] snbVarArr = {snbVar, snbVar2, snbVar3, snbVar4};
        b = snbVarArr;
        c = new yra(snbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static snb valueOf(String str) {
        return (snb) Enum.valueOf(snb.class, str);
    }

    public static snb[] values() {
        return (snb[]) b.clone();
    }
}
