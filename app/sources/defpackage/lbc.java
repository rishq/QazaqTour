package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lbc extends hgu {
    public final HashMap f = new HashMap();

    @Override // defpackage.hgu
    public final egu d(Object obj) {
        return (egu) this.f.get(obj);
    }

    @Override // defpackage.hgu
    public final Object f(Object obj) {
        Object objF = super.f(obj);
        this.f.remove(obj);
        return objF;
    }
}
