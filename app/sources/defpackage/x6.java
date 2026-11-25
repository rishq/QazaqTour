package defpackage;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x6 implements Serializable {
    public final String b;
    public final String c;

    public x6(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    private final Object readResolve() throws ObjectStreamException {
        return new y6(this.b, this.c);
    }
}
