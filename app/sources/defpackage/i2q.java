package defpackage;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i2q implements Serializable {
    public final HashMap b;

    public i2q(HashMap map) {
        this.b = map;
    }

    private final Object readResolve() throws ObjectStreamException {
        return new j2q(this.b);
    }
}
