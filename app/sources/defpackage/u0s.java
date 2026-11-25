package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class u0s implements t0s {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ u0s(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.vb2
    public final void B(String str, List list) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                str.getClass();
                list.getClass();
                ((j1v) obj).a(iwg.a(ra2.BOOLEAN_ARRAY, str), list);
                break;
            default:
                str.getClass();
                list.getClass();
                ((yej) obj).B(str, list);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void D(String str, List list) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                str.getClass();
                list.getClass();
                ((j1v) obj).a(iwg.a(ra2.STRING_ARRAY, str), list);
                break;
            default:
                str.getClass();
                list.getClass();
                ((yej) obj).D(str, list);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void F(String str, List list) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                str.getClass();
                list.getClass();
                ((j1v) obj).a(iwg.a(ra2.LONG_ARRAY, str), list);
                break;
            default:
                str.getClass();
                list.getClass();
                ((yej) obj).F(str, list);
                break;
        }
    }

    @Override // defpackage.t0s
    public final String G() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((j1v) obj).e;
            default:
                return ((yej) obj).G();
        }
    }

    @Override // defpackage.t0s
    public final auw a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mt2 mt2Var = ((j1v) obj).c;
                mt2Var.getClass();
                return new buw(mt2Var);
            default:
                return ((yej) obj).a();
        }
    }

    @Override // defpackage.t0s
    public final Long b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return Long.valueOf(((j1v) obj).b);
            default:
                return ((yej) obj).b();
        }
    }

    @Override // defpackage.la2
    public final Map getAttributes() {
        o42 o42VarH;
        switch (this.a) {
            case 0:
                j1v j1vVar = (j1v) this.b;
                synchronized (j1vVar.g) {
                    try {
                        qb2 qb2Var = j1vVar.h;
                        o42VarH = (qb2Var == null || qb2Var.isEmpty()) ? o42.e : j1vVar.h.h();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                o42VarH.getClass();
                return l3j.B(o42VarH);
            default:
                return ((yej) this.b).getAttributes();
        }
    }

    @Override // defpackage.t0s
    public final Object getBody() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                nc20 nc20Var = ((j1v) obj).f;
                if (nc20Var != null) {
                    return nc20Var.a;
                }
                return null;
            default:
                return ((yej) obj).getBody();
        }
    }

    @Override // defpackage.t0s
    public final yvv i() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wvv wvvVar = ((j1v) obj).d;
                wvvVar.getClass();
                switch (zvv.b[wvvVar.ordinal()]) {
                    case 1:
                        return yvv.UNKNOWN;
                    case 2:
                        return yvv.TRACE;
                    case 3:
                        return yvv.TRACE2;
                    case 4:
                        return yvv.TRACE3;
                    case 5:
                        return yvv.TRACE4;
                    case 6:
                        return yvv.DEBUG;
                    case 7:
                        return yvv.DEBUG2;
                    case 8:
                        return yvv.DEBUG3;
                    case 9:
                        return yvv.DEBUG4;
                    case 10:
                        return yvv.INFO;
                    case 11:
                        return yvv.INFO2;
                    case 12:
                        return yvv.INFO3;
                    case 13:
                        return yvv.INFO4;
                    case 14:
                        return yvv.WARN;
                    case 15:
                        return yvv.WARN2;
                    case 16:
                        return yvv.WARN3;
                    case 17:
                        return yvv.WARN4;
                    case 18:
                        return yvv.ERROR;
                    case 19:
                        return yvv.ERROR2;
                    case 20:
                        return yvv.ERROR3;
                    case 21:
                        return yvv.ERROR4;
                    case 22:
                        return yvv.FATAL;
                    case 23:
                        return yvv.FATAL2;
                    case 24:
                        return yvv.FATAL3;
                    case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                        return yvv.FATAL4;
                    default:
                        k530.a();
                        return null;
                }
            default:
                return ((yej) obj).i();
        }
    }

    @Override // defpackage.vb2
    public final void k(double d, String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                str.getClass();
                ((j1v) obj).a(iwg.a(ra2.DOUBLE, str), Double.valueOf(d));
                break;
            default:
                str.getClass();
                ((yej) obj).k(d, str);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void l(String str, ArrayList arrayList) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                str.getClass();
                ((j1v) obj).a(iwg.a(ra2.DOUBLE_ARRAY, str), arrayList);
                break;
            default:
                str.getClass();
                ((yej) obj).l(str, arrayList);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void p(String str, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                str.getClass();
                ((j1v) obj).a(iwg.a(ra2.BOOLEAN, str), Boolean.valueOf(z));
                break;
            default:
                str.getClass();
                ((yej) obj).p(str, z);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void s(String str, String str2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                str.getClass();
                str2.getClass();
                ((j1v) obj).a(iwg.a(ra2.STRING, str), str2);
                break;
            default:
                str.getClass();
                str2.getClass();
                ((yej) obj).s(str, str2);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void u(long j, String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                str.getClass();
                ((j1v) obj).a(iwg.a(ra2.LONG, str), Long.valueOf(j));
                break;
            default:
                str.getClass();
                ((yej) obj).u(j, str);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void x(String str, byte[] bArr) {
        switch (this.a) {
            case 0:
                str.getClass();
                break;
            default:
                str.getClass();
                ((yej) this.b).x(str, bArr);
                break;
        }
    }

    @Override // defpackage.vb2
    public final void z(String str, kh1 kh1Var) {
        switch (this.a) {
            case 0:
                str.getClass();
                z0v.N(this, str, kh1Var);
                break;
            default:
                str.getClass();
                ((yej) this.b).z(str, kh1Var);
                break;
        }
    }
}
