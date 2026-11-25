package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g2 implements f2 {
    public abstract i2 a(i2 i2Var);

    @Override // defpackage.f2
    public final i2 c(i2 i2Var, String str) {
        try {
            return a(i2Var);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e2) {
            yll.n("Unexpected exception", e2);
            return null;
        }
    }
}
