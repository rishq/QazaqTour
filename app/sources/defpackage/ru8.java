package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ru8 implements e05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ru8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.e05
    public final long a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                su8 su8Var = (su8) obj;
                long j = ((lut) su8Var.u.b).c;
                if (j != 16) {
                    return j;
                }
                gut gutVar = (gut) yg8.u(su8Var, kut.a);
                if (gutVar != null) {
                    long j2 = gutVar.a;
                    if (j2 != 16) {
                        return j2;
                    }
                }
                long j3 = ((vz4) yg8.u(su8Var, wa6.a)).a;
                return (((t05) yg8.u(su8Var, u05.a)).g() || ((double) uq50.R(j3)) >= 0.5d) ? j3 : vz4.e;
            default:
                return ((lut) obj).c;
        }
    }
}
