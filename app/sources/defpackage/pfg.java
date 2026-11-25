package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pfg implements Serializable {
    public final Object[] b;

    public pfg(Object[] objArr) {
        this.b = objArr;
    }

    public Object readResolve() {
        return sfg.v(this.b);
    }
}
