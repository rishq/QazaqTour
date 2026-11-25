package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class efw implements x3e {
    public static final efw INSTANCE;
    public static final /* synthetic */ efw[] b;

    static {
        efw efwVar = new efw("INSTANCE", 0);
        INSTANCE = efwVar;
        b = new efw[]{efwVar};
    }

    public static efw valueOf(String str) {
        return (efw) Enum.valueOf(efw.class, str);
    }

    public static efw[] values() {
        return (efw[]) b.clone();
    }

    @Override // defpackage.x3e
    public ipr apply(lgw lgwVar) {
        return new ngd(lgwVar, (byte) 2);
    }
}
