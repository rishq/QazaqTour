package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mjz {
    public static final mjz CardTapped;
    public static final mjz CtaTapped;
    public static final mjz Unknown;
    public static final /* synthetic */ mjz[] b;
    public static final /* synthetic */ yra c;

    static {
        mjz mjzVar = new mjz("Unknown", 0);
        Unknown = mjzVar;
        mjz mjzVar2 = new mjz("CardTapped", 1);
        CardTapped = mjzVar2;
        mjz mjzVar3 = new mjz("CtaTapped", 2);
        CtaTapped = mjzVar3;
        mjz[] mjzVarArr = {mjzVar, mjzVar2, mjzVar3};
        b = mjzVarArr;
        c = new yra(mjzVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static mjz valueOf(String str) {
        return (mjz) Enum.valueOf(mjz.class, str);
    }

    public static mjz[] values() {
        return (mjz[]) b.clone();
    }
}
