package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface wd20 {
    boolean b();

    long c(af1 af1Var, af1 af1Var2, af1 af1Var3);

    default af1 m(af1 af1Var, af1 af1Var2, af1 af1Var3) {
        return o(c(af1Var, af1Var2, af1Var3), af1Var, af1Var2, af1Var3);
    }

    af1 o(long j, af1 af1Var, af1 af1Var2, af1 af1Var3);

    af1 u(long j, af1 af1Var, af1 af1Var2, af1 af1Var3);
}
