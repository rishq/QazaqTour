package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bz6 extends e78 {
    public final ez d;

    public bz6(ez ezVar) {
        this.d = ezVar;
    }

    @Override // defpackage.e78
    public final int f(int i, int i2, huh huhVar, jdq jdqVar, int i3) {
        int iZ = jdqVar.Z(this.d.a);
        if (iZ == Integer.MIN_VALUE) {
            return 0;
        }
        int i4 = i3 - iZ;
        return huhVar == huh.Rtl ? (i - i2) - i4 : i4;
    }

    @Override // defpackage.e78
    public final Integer j(jdq jdqVar) {
        return Integer.valueOf(jdqVar.Z(this.d.a));
    }
}
