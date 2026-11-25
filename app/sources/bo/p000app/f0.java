package bo.p000app;

import com.braze.models.outgoing.BrazeProperties;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class f0 extends c6 {
    private final String f;

    public f0(String str, BrazeProperties brazeProperties, w1 w1Var) {
        super(brazeProperties, w1Var);
        this.f = str;
    }

    @Override // bo.p000app.s2
    public String d() {
        return "custom_event";
    }

    public String f() {
        return this.f;
    }
}
