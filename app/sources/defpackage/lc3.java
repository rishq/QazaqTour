package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lc3 extends avd {
    public final /* synthetic */ byte b = 2;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc3(q2o q2oVar, ym3 ym3Var) {
        super(ym3Var);
        this.c = q2oVar;
    }

    @Override // defpackage.avd, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.b) {
            case 1:
                ((us3) this.c).b.close();
                super.close();
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // defpackage.avd, defpackage.tsw
    public long read(fm3 fm3Var, long j) throws Exception {
        switch (this.b) {
            case 0:
                try {
                    return super.read(fm3Var, j);
                } catch (Exception e) {
                    this.c = e;
                    throw e;
                }
            case 1:
            default:
                return super.read(fm3Var, j);
            case 2:
                try {
                    return super.read(fm3Var, j);
                } catch (IOException e2) {
                    ((q2o) this.c).d = e2;
                    throw e2;
                }
        }
    }

    public /* synthetic */ lc3(tsw tswVar) {
        super(tswVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc3(tsw tswVar, us3 us3Var) {
        super(tswVar);
        this.c = us3Var;
    }
}
