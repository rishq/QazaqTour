package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class dhj implements vgj {
    public final ugj a;

    public dhj(ugj ugjVar) {
        vbo vboVar = vbo.b;
        ugjVar.getClass();
        vboVar.getClass();
        this.a = ugjVar;
    }

    @Override // defpackage.vgj
    public final void a(String str, Long l, Long l2, yvv yvvVar, String str2, le2 le2Var) {
        wvv wvvVar;
        wej wejVarA = this.a.a();
        wejVarA.l(str.toString());
        wejVarA.p(l.longValue());
        wejVarA.h(l2.longValue());
        switch (zvv.a[yvvVar.ordinal()]) {
            case 1:
                wvvVar = wvv.UNDEFINED_SEVERITY_NUMBER;
                break;
            case 2:
                wvvVar = wvv.TRACE;
                break;
            case 3:
                wvvVar = wvv.TRACE2;
                break;
            case 4:
                wvvVar = wvv.TRACE3;
                break;
            case 5:
                wvvVar = wvv.TRACE4;
                break;
            case 6:
                wvvVar = wvv.DEBUG;
                break;
            case 7:
                wvvVar = wvv.DEBUG2;
                break;
            case 8:
                wvvVar = wvv.DEBUG3;
                break;
            case 9:
                wvvVar = wvv.DEBUG4;
                break;
            case 10:
                wvvVar = wvv.INFO;
                break;
            case 11:
                wvvVar = wvv.INFO2;
                break;
            case 12:
                wvvVar = wvv.INFO3;
                break;
            case 13:
                wvvVar = wvv.INFO4;
                break;
            case 14:
                wvvVar = wvv.WARN;
                break;
            case 15:
                wvvVar = wvv.WARN2;
                break;
            case 16:
                wvvVar = wvv.WARN3;
                break;
            case 17:
                wvvVar = wvv.WARN4;
                break;
            case 18:
                wvvVar = wvv.ERROR;
                break;
            case 19:
                wvvVar = wvv.ERROR2;
                break;
            case 20:
                wvvVar = wvv.ERROR3;
                break;
            case 21:
                wvvVar = wvv.ERROR4;
                break;
            case 22:
                wvvVar = wvv.FATAL;
                break;
            case 23:
                wvvVar = wvv.FATAL2;
                break;
            case 24:
                wvvVar = wvv.FATAL3;
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                wvvVar = wvv.FATAL4;
                break;
            default:
                k530.a();
                return;
        }
        wejVarA.q(wvvVar);
        if (str2 != null) {
            wejVarA.j(str2);
        }
        ld5 ld5Var = new ld5((byte) 0);
        le2Var.invoke(ld5Var);
        wejVarA.i(((lb1) ld5Var.b).j());
        wejVarA.k();
    }
}
