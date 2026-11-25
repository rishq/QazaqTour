package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fra {
    public static final fra Observation;
    public static final /* synthetic */ fra[] b;
    public static final /* synthetic */ yra c;

    static {
        fra fraVar = new fra("Observation", 0);
        Observation = fraVar;
        fra[] fraVarArr = {fraVar};
        b = fraVarArr;
        c = new yra(fraVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static fra valueOf(String str) {
        return (fra) Enum.valueOf(fra.class, str);
    }

    public static fra[] values() {
        return (fra[]) b.clone();
    }

    public final long getId() {
        return 1L;
    }
}
