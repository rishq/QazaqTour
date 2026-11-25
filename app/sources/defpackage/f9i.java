package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f9i {
    public static final f9i BINARY;
    public static final f9i SOURCE;
    public static final /* synthetic */ f9i[] b;

    static {
        f9i f9iVar = new f9i("SOURCE", 0);
        SOURCE = f9iVar;
        f9i f9iVar2 = new f9i("BINARY", 1);
        BINARY = f9iVar2;
        b = new f9i[]{f9iVar, f9iVar2};
    }

    public static f9i valueOf(String str) {
        return (f9i) Enum.valueOf(f9i.class, str);
    }

    public static f9i[] values() {
        return (f9i[]) b.clone();
    }
}
