package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zwu extends axu {
    public final String c;
    public final Map d;

    public zwu(Object obj, String str) {
        super(l4a.c, "state-".concat(str));
        this.c = str;
        this.d = d6e.w("emb.state.initial_value", obj.toString());
    }

    @Override // defpackage.axu
    public final Map b() {
        return this.d;
    }
}
