package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public enum di60 {
    VOID(Void.class),
    INT(Integer.class),
    LONG(Long.class),
    FLOAT(Float.class),
    DOUBLE(Double.class),
    BOOLEAN(Boolean.class),
    STRING(String.class),
    BYTE_STRING(bh60.class),
    ENUM(Integer.class),
    MESSAGE(Object.class);

    public final Class b;

    static {
        xg60 xg60Var = bh60.c;
    }

    di60(Class cls) {
        this.b = cls;
    }

    public final Class zza() {
        return this.b;
    }
}
