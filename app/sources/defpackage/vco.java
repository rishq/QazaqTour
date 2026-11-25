package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vco {
    public static final vco DROP_WORK_REQUEST;
    public static final vco RUN_AS_NON_EXPEDITED_WORK_REQUEST;
    public static final /* synthetic */ vco[] b;

    static {
        vco vcoVar = new vco("RUN_AS_NON_EXPEDITED_WORK_REQUEST", 0);
        RUN_AS_NON_EXPEDITED_WORK_REQUEST = vcoVar;
        vco vcoVar2 = new vco("DROP_WORK_REQUEST", 1);
        DROP_WORK_REQUEST = vcoVar2;
        b = new vco[]{vcoVar, vcoVar2};
    }

    public static vco valueOf(String str) {
        return (vco) Enum.valueOf(vco.class, str);
    }

    public static vco[] values() {
        return (vco[]) b.clone();
    }
}
