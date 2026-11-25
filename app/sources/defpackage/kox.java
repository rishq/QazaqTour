package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface kox {
    void o(byte[] bArr, int i, int i2, jox joxVar, q96 q96Var);

    default wnx r(byte[] bArr, int i, int i2) {
        nfg nfgVarS = sfg.s();
        o(bArr, 0, i2, jox.c, new s3x(nfgVarS, (byte) 9));
        return new v17(nfgVarS.g());
    }

    default void reset() {
    }
}
