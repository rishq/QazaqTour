package defpackage;

import java.io.FileNotFoundException;
import java.io.Reader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class top extends yop {
    public final String e;
    public final String f;

    public top(String str, String str2, lp3 lp3Var) {
        this.e = str;
        this.f = str2;
        j(lp3Var);
    }

    @Override // defpackage.yop
    public final ecw b() {
        return ecw.f(this.e);
    }

    @Override // defpackage.yop
    public final Reader m() throws FileNotFoundException {
        throw new FileNotFoundException(this.f);
    }
}
