package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class eom {
    public static final eom HeaderLink;
    public static final eom Inline;
    public static final /* synthetic */ eom[] b;
    public static final /* synthetic */ yra c;

    static {
        eom eomVar = new eom("Inline", 0);
        Inline = eomVar;
        eom eomVar2 = new eom("HeaderLink", 1);
        HeaderLink = eomVar2;
        eom[] eomVarArr = {eomVar, eomVar2};
        b = eomVarArr;
        c = new yra(eomVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static eom valueOf(String str) {
        return (eom) Enum.valueOf(eom.class, str);
    }

    public static eom[] values() {
        return (eom[]) b.clone();
    }
}
