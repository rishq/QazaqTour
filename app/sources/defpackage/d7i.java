package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d7i {
    public static final d7i DEBUG;
    public static final d7i ERROR;
    public static final d7i INFO;
    public static final d7i VERBOSE;
    public static final d7i WARN;
    public static final /* synthetic */ d7i[] b;

    static {
        d7i d7iVar = new d7i("VERBOSE", 0);
        VERBOSE = d7iVar;
        d7i d7iVar2 = new d7i("DEBUG", 1);
        DEBUG = d7iVar2;
        d7i d7iVar3 = new d7i("INFO", 2);
        INFO = d7iVar3;
        d7i d7iVar4 = new d7i("WARN", 3);
        WARN = d7iVar4;
        d7i d7iVar5 = new d7i("ERROR", 4);
        ERROR = d7iVar5;
        b = new d7i[]{d7iVar, d7iVar2, d7iVar3, d7iVar4, d7iVar5};
    }

    public static d7i valueOf(String str) {
        return (d7i) Enum.valueOf(d7i.class, str);
    }

    public static d7i[] values() {
        return (d7i[]) b.clone();
    }
}
