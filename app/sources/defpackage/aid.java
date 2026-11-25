package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class aid implements r96 {
    public static final aid INSTANCE;
    public static final /* synthetic */ aid[] b;

    static {
        aid aidVar = new aid("INSTANCE", 0);
        INSTANCE = aidVar;
        b = new aid[]{aidVar};
    }

    public static aid valueOf(String str) {
        return (aid) Enum.valueOf(aid.class, str);
    }

    public static aid[] values() {
        return (aid[]) b.clone();
    }

    @Override // defpackage.r96
    public void accept(bix bixVar) throws Exception {
        bixVar.request(Long.MAX_VALUE);
    }
}
