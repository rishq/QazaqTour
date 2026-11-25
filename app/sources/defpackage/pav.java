package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pav {
    public static final pav Inherit;
    public static final pav SecureOff;
    public static final pav SecureOn;
    public static final /* synthetic */ pav[] b;
    public static final /* synthetic */ yra c;

    static {
        pav pavVar = new pav("Inherit", 0);
        Inherit = pavVar;
        pav pavVar2 = new pav("SecureOn", 1);
        SecureOn = pavVar2;
        pav pavVar3 = new pav("SecureOff", 2);
        SecureOff = pavVar3;
        pav[] pavVarArr = {pavVar, pavVar2, pavVar3};
        b = pavVarArr;
        c = new yra(pavVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pav valueOf(String str) {
        return (pav) Enum.valueOf(pav.class, str);
    }

    public static pav[] values() {
        return (pav[]) b.clone();
    }
}
