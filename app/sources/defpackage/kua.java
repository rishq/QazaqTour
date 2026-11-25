package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kua {
    public static final kua EndTimeUpdateFailed;
    public static final kua LinkExpired;
    public static final kua Offline;
    public static final kua TurnOffFailed;
    public static final /* synthetic */ kua[] b;
    public static final /* synthetic */ yra c;

    static {
        kua kuaVar = new kua("TurnOffFailed", 0);
        TurnOffFailed = kuaVar;
        kua kuaVar2 = new kua("LinkExpired", 1);
        LinkExpired = kuaVar2;
        kua kuaVar3 = new kua("EndTimeUpdateFailed", 2);
        EndTimeUpdateFailed = kuaVar3;
        kua kuaVar4 = new kua("Offline", 3);
        Offline = kuaVar4;
        kua[] kuaVarArr = {kuaVar, kuaVar2, kuaVar3, kuaVar4};
        b = kuaVarArr;
        c = new yra(kuaVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static kua valueOf(String str) {
        return (kua) Enum.valueOf(kua.class, str);
    }

    public static kua[] values() {
        return (kua[]) b.clone();
    }
}
