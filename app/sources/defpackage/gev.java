package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gev implements ydv {
    public final Map b;

    public gev(Map map) {
        this.b = map;
    }

    @Override // defpackage.ydv
    public final Object a(String str) {
        return this.b.get(str);
    }
}
