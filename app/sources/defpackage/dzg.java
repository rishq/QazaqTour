package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class dzg extends n7l implements suh {
    public final /* synthetic */ byte p;

    @Override // defpackage.suh
    public int A0(ckj ckjVar, znk znkVar, int i) {
        switch (this.p) {
            case 0:
                break;
        }
        return znkVar.B(i);
    }

    @Override // defpackage.suh
    public int G(ckj ckjVar, znk znkVar, int i) {
        switch (this.p) {
            case 0:
                break;
        }
        return znkVar.c(i);
    }

    @Override // defpackage.suh
    public int O(ckj ckjVar, znk znkVar, int i) {
        switch (this.p) {
            case 0:
                break;
        }
        return znkVar.G(i);
    }

    @Override // defpackage.suh
    public nok c(ook ookVar, znk znkVar, long j) {
        long jC1 = c1(znkVar, j);
        if (d1()) {
            jC1 = e96.e(j, jC1);
        }
        jdq jdqVarS = znkVar.S(jC1);
        return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new n62(jdqVarS, (byte) 3));
    }

    public abstract long c1(znk znkVar, long j);

    public abstract boolean d1();

    @Override // defpackage.suh
    public int g(ckj ckjVar, znk znkVar, int i) {
        switch (this.p) {
            case 0:
                break;
        }
        return znkVar.M(i);
    }
}
