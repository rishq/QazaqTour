package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ugu {
    public static final ugu DROP;
    public static final ugu RECORD_AND_SAMPLE;
    public static final ugu RECORD_ONLY;
    public static final /* synthetic */ ugu[] b;

    static {
        ugu uguVar = new ugu("DROP", 0);
        DROP = uguVar;
        ugu uguVar2 = new ugu("RECORD_ONLY", 1);
        RECORD_ONLY = uguVar2;
        ugu uguVar3 = new ugu("RECORD_AND_SAMPLE", 2);
        RECORD_AND_SAMPLE = uguVar3;
        b = new ugu[]{uguVar, uguVar2, uguVar3};
    }

    public static ugu valueOf(String str) {
        return (ugu) Enum.valueOf(ugu.class, str);
    }

    public static ugu[] values() {
        return (ugu[]) b.clone();
    }
}
