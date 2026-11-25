package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rpa {
    public static final rpa PublicLandPartner;
    public static final /* synthetic */ rpa[] b;
    public static final /* synthetic */ yra c;

    static {
        rpa rpaVar = new rpa("PublicLandPartner", 0);
        PublicLandPartner = rpaVar;
        rpa[] rpaVarArr = {rpaVar};
        b = rpaVarArr;
        c = new yra(rpaVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rpa valueOf(String str) {
        return (rpa) Enum.valueOf(rpa.class, str);
    }

    public static rpa[] values() {
        return (rpa[]) b.clone();
    }
}
