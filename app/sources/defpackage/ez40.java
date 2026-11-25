package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ez40 implements fz40 {
    public final Map a;

    public ez40(Map map) {
        this.a = map;
    }

    @Override // defpackage.fz40
    public final ng50 a(int i, String str) {
        return (ng50) this.a.get(str);
    }
}
