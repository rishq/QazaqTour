package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface yd20 extends zd20 {
    @Override // defpackage.wd20
    default long c(af1 af1Var, af1 af1Var2, af1 af1Var3) {
        return ((long) (k() + j())) * 1000000;
    }

    int j();

    int k();
}
