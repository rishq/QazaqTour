package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k9z {
    public static final k9z CustomRoute;
    public static final k9z Trail;
    public static final /* synthetic */ k9z[] b;
    public static final /* synthetic */ yra c;

    static {
        k9z k9zVar = new k9z("CustomRoute", 0);
        CustomRoute = k9zVar;
        k9z k9zVar2 = new k9z("Trail", 1);
        Trail = k9zVar2;
        k9z[] k9zVarArr = {k9zVar, k9zVar2};
        b = k9zVarArr;
        c = new yra(k9zVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static k9z valueOf(String str) {
        return (k9z) Enum.valueOf(k9z.class, str);
    }

    public static k9z[] values() {
        return (k9z[]) b.clone();
    }
}
