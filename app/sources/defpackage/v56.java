package defpackage;

import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v56 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ w56 c;

    public /* synthetic */ v56(w56 w56Var, byte b) {
        this.b = b;
        this.c = w56Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        Object value7;
        byte b = this.b;
        byte b2 = 1;
        w56 w56Var = this.c;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                th.getClass();
                w56Var.B6();
                return qgn.u(new myi(th));
            case 1:
                qyi qyiVar = (qyi) obj;
                e6x e6xVar = w56Var.k;
                do {
                    value = e6xVar.getValue();
                    qyiVar.getClass();
                } while (!e6xVar.k(value, b66.a((b66) value, null, null, qyiVar, null, null, false, false, 123)));
                return Unit.a;
            case 2:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                w56Var.B6();
                return qgn.u(new myi(th2));
            case 3:
                qyi qyiVar2 = (qyi) obj;
                e6x e6xVar2 = w56Var.k;
                do {
                    value2 = e6xVar2.getValue();
                    qyiVar2.getClass();
                } while (!e6xVar2.k(value2, b66.a((b66) value2, null, null, null, qyiVar2, null, false, false, 119)));
                return Unit.a;
            case 4:
                ((Throwable) obj).getClass();
                w56Var.B6();
                return qgn.u(y9a.b);
            case 5:
                List list = (List) obj;
                e6x e6xVar3 = w56Var.k;
                do {
                    value3 = e6xVar3.getValue();
                    list.getClass();
                } while (!e6xVar3.k(value3, b66.a((b66) value3, list, null, null, null, null, false, false, 126)));
                return Unit.a;
            case 6:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                e6x e6xVar4 = w56Var.k;
                do {
                    value4 = e6xVar4.getValue();
                } while (!e6xVar4.k(value4, b66.a((b66) value4, null, null, null, null, null, false, !zBooleanValue, 63)));
                return Unit.a;
            case 7:
                Throwable th3 = (Throwable) obj;
                th3.getClass();
                w56Var.B6();
                return qgn.u(new myi(th3));
            case 8:
                qyi qyiVar3 = (qyi) obj;
                e6x e6xVar5 = w56Var.k;
                do {
                    value5 = e6xVar5.getValue();
                    qyiVar3.getClass();
                } while (!e6xVar5.k(value5, b66.a((b66) value5, null, qyiVar3, null, null, null, false, false, 125)));
                return Unit.a;
            case 9:
                Throwable th4 = (Throwable) obj;
                th4.getClass();
                y.b("ConnectionsViewModel", "refreshAndGetConnectionIntegrationUpdates failed", th4);
                w56Var.p.onError(th4);
                return Unit.a;
            case 10:
                z36 z36Var = (z36) obj;
                z36Var.getClass();
                w56Var.p.g(z36Var);
                return Unit.a;
            case 11:
                Throwable th5 = (Throwable) obj;
                th5.getClass();
                w56Var.B6();
                return qgn.u(new myi(th5));
            case 12:
                qyi qyiVar4 = (qyi) obj;
                e6x e6xVar6 = w56Var.k;
                do {
                    value6 = e6xVar6.getValue();
                    qyiVar4.getClass();
                } while (!e6xVar6.k(value6, b66.a((b66) value6, null, null, null, null, qyiVar4, false, false, 111)));
                return Unit.a;
            case 13:
                k36 k36Var = (k36) obj;
                k36Var.getClass();
                zz5 zz5Var = w56Var.f;
                zz5Var.getClass();
                zz5Var.b.b(new j55(k36Var.a, k36Var.b, k36Var.c, k36Var.d));
                return Unit.a;
            case 14:
                Throwable th6 = (Throwable) obj;
                th6.getClass();
                y.b("ConnectionsViewModel", "Problem loading connection sections", th6);
                w56Var.B6();
                return Unit.a;
            case 15:
                ((Pair) obj).getClass();
                o16 o16Var = w56Var.c;
                o16Var.f.g(z36.c);
                byte b3 = 0;
                ehn ehnVarW = new nhn(new nhn(o16Var.f, (byte) 1), (byte) 0).w(o16Var.d);
                o16Var.e();
                vnh vnhVarK0 = cn1.k0(ehnVarW, new v56(w56Var, (byte) 9), null, new v56(w56Var, (byte) 10), 2);
                al5 al5Var = w56Var.o;
                al5Var.getClass();
                al5Var.a(vnhVarK0);
                hpr hprVar = w56Var.p;
                byte b4 = 11;
                p36 p36Var = new p36(new r36((byte) 6), (byte) 11);
                hprVar.getClass();
                byte b5 = 7;
                byte b6 = 8;
                al5Var.a(ln1.D0(new nhn(new phn(new qin(new qin(new nhn(new qin(hprVar, p36Var, (byte) 0).B(iz4.j(new h16(a16.CONTACT_BOOK), new h16(a16.FACEBOOK))), (byte) 0), new p36(new v56(w56Var, (byte) 4), (byte) 12), (byte) 1), new p36(new r36(b5), (byte) 14), (byte) 0), new m00(new r36(b6), b4), cn1.f, cn1.e), (byte) 0), "ConnectionsViewModel", null, null, new v56(w56Var, (byte) 5), 6));
                tuc tucVar = w56Var.g;
                tucVar.getClass();
                al5Var.a(ln1.D0(new qin(new nhn(new nhn(new qin(hprVar, new k8c(new p1e(tucVar, b3), (byte) 19), (byte) 0), (byte) 0).F(new k8c(new p1e(tucVar, b2), (byte) 20)).B(new nyi()), (byte) 0), new p36(new v56(w56Var, b5), (byte) 15), (byte) 1), "ConnectionsViewModel", null, null, new v56(w56Var, b6), 6));
                tb60 tb60Var = w56Var.i;
                al5Var.a(ln1.D0(new qin(eo1.o(new qin(new qin(s9j.x((i710) tb60Var.d, new eig(false, (byte) 3), ((uhg) tb60Var.c).b()), new f84(new oi5((byte) 20), (byte) 15), (byte) 0), new f84(new oi5((byte) 21), (byte) 16), (byte) 0)).B(new nyi()), new p36(new v56(w56Var, b3), (byte) 9), (byte) 1), "ConnectionsViewModel", null, null, new v56(w56Var, b2), 6));
                unm unmVar = w56Var.h;
                al5Var.a(ln1.D0(new qin(eo1.o(new qin(s9j.x((i710) unmVar.d, new eig(false, (byte) 3), ((cdo) unmVar.c).e()), new s3x(new o0x((byte) 25), (byte) 10), (byte) 0)).B(new nyi()), new p36(new v56(w56Var, (byte) 2), (byte) 10), (byte) 1), "ConnectionsViewModel", null, null, new v56(w56Var, (byte) 3), 6));
                hpr hprVar2 = w56Var.q;
                p36 p36Var2 = new p36(new v56(w56Var, b4), (byte) 16);
                hprVar2.getClass();
                al5Var.a(ln1.D0(new qin(hprVar2, p36Var2, (byte) 1), "ConnectionsViewModel", null, null, new v56(w56Var, (byte) 12), 6));
                x93 x93Var = w56Var.r;
                p36 p36Var3 = new p36(new v56(w56Var, (byte) 16), (byte) 18);
                x93Var.getClass();
                al5Var.a(ln1.D0(new nhn(new qin(x93Var, p36Var3, (byte) 1), (byte) 0), "ConnectionsViewModel", null, null, new v56(w56Var, (byte) 17), 6));
                al5Var.a(ln1.D0(w56Var.j.d(), "ConnectionsViewModel", null, null, new v56(w56Var, (byte) 6), 6));
                return Unit.a;
            case 16:
                ((Throwable) obj).getClass();
                w56Var.B6();
                return qgn.u(Boolean.FALSE);
            default:
                Boolean bool = (Boolean) obj;
                e6x e6xVar7 = w56Var.k;
                do {
                    value7 = e6xVar7.getValue();
                    bool.getClass();
                } while (!e6xVar7.k(value7, b66.a((b66) value7, null, null, null, null, null, bool.booleanValue(), false, 95)));
                return Unit.a;
        }
    }
}
