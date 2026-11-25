package defpackage;

import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vop extends xop {
    public final wop g;
    public final String h;

    public vop(URL url, lp3 lp3Var, String str, wop wopVar) {
        super(url);
        this.g = wopVar;
        this.h = str;
        j(lp3Var);
    }

    @Override // defpackage.xop, defpackage.yop
    public final ecw b() {
        return ecw.e(this.e, this.h);
    }

    @Override // defpackage.xop, defpackage.yop
    public final os5 p(String str) {
        return this.g.p(str);
    }
}
