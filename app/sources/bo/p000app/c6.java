package bo.p000app;

import com.braze.models.outgoing.BrazeProperties;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class c6 extends a6 implements u2 {
    private BrazeProperties e;

    public c6(BrazeProperties brazeProperties, w1 w1Var) {
        super(w1Var);
        this.e = brazeProperties;
    }

    @Override // bo.p000app.u2
    public BrazeProperties c() {
        return this.e;
    }
}
