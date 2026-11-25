package defpackage;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gw3 implements Serializable {
    public static final gw3 b = new gw3();

    private Object readResolve() throws ObjectStreamException {
        return b;
    }
}
