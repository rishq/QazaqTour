package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public enum pz40 {
    VOID(Void.class, null),
    INT(Integer.class, 0),
    LONG(Long.class, 0L),
    FLOAT(Float.class, Float.valueOf(0.0f)),
    DOUBLE(Double.class, Double.valueOf(0.0d)),
    BOOLEAN(Boolean.class, Boolean.FALSE),
    STRING(String.class, ""),
    BYTE_STRING(re40.class, re40.c),
    ENUM(Integer.class, null),
    MESSAGE(Object.class, null);

    public final Class b;
    public final Object c;

    pz40(Class cls, Serializable serializable) {
        this.b = cls;
        this.c = serializable;
    }

    public final Class zza() {
        return this.b;
    }
}
