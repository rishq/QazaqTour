package defpackage;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jy6 extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jy6(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        Object value2;
        byte b = 0;
        byte b2 = 3;
        Continuation continuation = null;
        switch (this.b) {
            case 0:
                uy6 uy6Var = (uy6) this.receiver;
                uy6Var.getClass();
                ln1.f0(a930.G(uy6Var), null, null, new ty6(uy6Var, continuation, b2), 3);
                break;
            case 1:
                uy6 uy6Var2 = (uy6) this.receiver;
                nx6 nx6Var = uy6Var2.c;
                e6x e6xVar = uy6Var2.j;
                vy6 vy6Var = (vy6) e6xVar.getValue();
                nx6Var.getClass();
                vy6Var.getClass();
                Long l = vy6Var.a;
                n3l n3lVar = vy6Var.b.b;
                wse wseVar = nx6Var.b;
                tfg tfgVar = vy6Var.g;
                wseVar.getClass();
                double dA = wse.a(tfgVar);
                if (l != null && n3lVar != null) {
                    nx6Var.a.b(new kw6(String.valueOf(l.longValue()), n3l.j(n3lVar.a), n3l.j(dA)));
                }
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, vy6.a((vy6) value, null, null, null, null, null, null, null, null, false, false, true, null, false, 7167)));
                break;
            case 2:
                ((uy6) this.receiver).C6();
                break;
            case 3:
                ((uy6) this.receiver).C6();
                break;
            case 4:
                uy6 uy6Var3 = (uy6) this.receiver;
                uy6Var3.getClass();
                ln1.f0(a930.G(uy6Var3), null, null, new ty6(uy6Var3, continuation, b), 3);
                break;
            case 5:
                uy6 uy6Var4 = (uy6) this.receiver;
                uy6Var4.getClass();
                ln1.f0(a930.G(uy6Var4), null, null, new ty6(uy6Var4, continuation, b), 3);
                break;
            case 6:
                uy6 uy6Var5 = (uy6) this.receiver;
                uy6Var5.getClass();
                ln1.f0(a930.G(uy6Var5), null, null, new ty6(uy6Var5, continuation, (byte) 2), 3);
                break;
            case 7:
                ((uy6) this.receiver).B6();
                break;
            case 8:
                ((uy6) this.receiver).B6();
                break;
            case 9:
                ((t77) this.receiver).g1();
                break;
            case 10:
                ((t77) this.receiver).g1();
                break;
            case 11:
                ((t77) this.receiver).o3();
                break;
            case 12:
                ((t77) this.receiver).U();
                break;
            case 13:
                ((t77) this.receiver).g1();
                break;
            case 14:
                ((t77) this.receiver).g1();
                break;
            case 15:
                ((t77) this.receiver).A0();
                break;
            case 16:
                ((t77) this.receiver).X0();
                break;
            case 17:
                ((t77) this.receiver).j3();
                break;
            case 18:
                e6x e6xVar2 = ((ka7) this.receiver).e.b;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, null));
                break;
            case 19:
                ((t77) this.receiver).u6();
                break;
            case 20:
                ((t77) this.receiver).t4();
                break;
            case 21:
                ka7 ka7Var = (ka7) this.receiver;
                h40 h40Var = ka7Var.H;
                d40 d40Var = (d40) ka7Var.d.f;
                n40 n40Var = d40Var != null ? d40Var.d : null;
                h40Var.getClass();
                mq50 mq50Var = ka7Var.f;
                mq50Var.getClass();
                hn3 hn3Var = (hn3) mq50Var.c;
                long j = h40Var.a;
                ri1 ri1Var = ri1.a;
                Context context = hn3Var.c;
                ri1Var.getClass();
                String strA = ri1.a(context);
                beg begVar = beg.c;
                String strC = ml6.C(j, strA, z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), 0);
                jg9 jg9VarB = ((pn3) mq50Var.d).b(j, n40Var);
                v2y v2yVar = (v2y) mq50Var.e;
                ((amg) v2yVar.getValue()).a(j, luv.b(new yag(strC, null)));
                ((amg) v2yVar.getValue()).a(j, luv.b(new yag(jg9VarB.b, jg9VarB.c)));
                break;
            case 22:
                ((t77) this.receiver).H5();
                break;
            case 23:
                ((t77) this.receiver).H5();
                break;
            case 24:
                ((t77) this.receiver).p5();
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((t77) this.receiver).m4();
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((t77) this.receiver).e();
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((t77) this.receiver).h();
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((t77) this.receiver).j();
                break;
            default:
                ((t77) this.receiver).g();
                break;
        }
        return Unit.a;
    }
}
