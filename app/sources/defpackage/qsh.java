package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qsh {
    public static final qsh Default;
    public static final /* synthetic */ qsh[] b;
    public static final /* synthetic */ yra c;

    static {
        qsh qshVar = new qsh("Default", 0);
        Default = qshVar;
        qsh[] qshVarArr = {qshVar};
        b = qshVarArr;
        c = new yra(qshVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static qsh valueOf(String str) {
        return (qsh) Enum.valueOf(qsh.class, str);
    }

    public static qsh[] values() {
        return (qsh[]) b.clone();
    }

    public final String getId() {
        return "mapbox-mapbox-satellite";
    }
}
