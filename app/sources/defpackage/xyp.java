package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.onboarding.ui.education.PlusEducationHubActivity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xyp extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xyp(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        Object value2;
        byte b = 0;
        hyz hyzVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.b) {
            case 0:
                ((dzp) this.receiver).E6();
                return Unit.a;
            case 1:
                dzp dzpVar = (dzp) this.receiver;
                g1s g1sVar = dzpVar.u;
                if (!dzpVar.i) {
                    izp izpVar = (izp) dzpVar.t.b.getValue();
                    c1q c1qVarR = ghj.R(izpVar, ((Boolean) g1sVar.b.getValue()).booleanValue());
                    if (!c1qVarR.equals(z0q.a)) {
                        if (c1qVarR instanceof a1q) {
                            hyzVar = hyz.Unknown;
                        } else {
                            if (!(c1qVarR instanceof b1q)) {
                                k530.a();
                                return null;
                            }
                            hyzVar = ((b1q) c1qVarR).b != null ? hyz.Both : hyz.FutureDate;
                        }
                    }
                    hyz hyzVar2 = hyzVar;
                    if (hyzVar2 != null) {
                        dzpVar.i = true;
                        qd4 qd4Var = dzpVar.f;
                        long j = dzpVar.h;
                        boolean zBooleanValue = ((Boolean) g1sVar.b.getValue()).booleanValue();
                        boolean zA0 = iaj.a0(izpVar);
                        qd4Var.getClass();
                        qd4Var.a.b(new iyz(zBooleanValue, hyzVar2, Boolean.valueOf(zA0), j));
                    }
                }
                return Unit.a;
            case 2:
                e6x e6xVar = ((dzp) this.receiver).l;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, xw00.a((xw00) value, null, 0, 2)));
                return Unit.a;
            case 3:
                ((dzp) this.receiver).D6();
                return Unit.a;
            case 4:
                ((dzp) this.receiver).B6();
                return Unit.a;
            case 5:
                j6q j6qVar = (j6q) this.receiver;
                j6qVar.getClass();
                j6qVar.a.a();
                return Unit.a;
            case 6:
                j6q j6qVar2 = (j6q) this.receiver;
                j6qVar2.getClass();
                j6qVar2.a.a();
                return Unit.a;
            case 7:
                j6q j6qVar3 = (j6q) this.receiver;
                j6qVar3.getClass();
                j6qVar3.a.a();
                return Unit.a;
            case 8:
                ((uwl) this.receiver).b();
                return Unit.a;
            case 9:
                e6x e6xVar2 = ((jbq) this.receiver).k;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, Integer.valueOf(((Number) value2).intValue() + 1)));
                return Unit.a;
            case 10:
                PlusEducationHubActivity plusEducationHubActivity = (PlusEducationHubActivity) this.receiver;
                int i = PlusEducationHubActivity.f;
                plusEducationHubActivity.finish();
                plusEducationHubActivity.overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                return Unit.a;
            case 11:
                ((skq) this.receiver).B6();
                return Unit.a;
            case 12:
                skq skqVar = (skq) this.receiver;
                skqVar.getClass();
                ln1.f0(a930.G(skqVar), null, null, new rkq(skqVar, objArr == true ? 1 : 0, b), 3);
                return Unit.a;
            case 13:
                ((ypq) this.receiver).a();
                return Unit.a;
            case 14:
                ((ypq) this.receiver).a();
                return Unit.a;
            case 15:
                z6r z6rVar = (z6r) this.receiver;
                cl20 cl20Var = z6rVar.k;
                z6rVar.c.getClass();
                cl20Var.b(u6r.a);
                return Unit.a;
            case 16:
                ((m9r) this.receiver).m.l(null);
                return Unit.a;
            case 17:
                ((m9r) this.receiver).m.l(null);
                return Unit.a;
            case 18:
                e6x e6xVar3 = ((m9r) this.receiver).o;
                Boolean bool = Boolean.FALSE;
                e6xVar3.getClass();
                e6xVar3.m(null, bool);
                return Unit.a;
            case 19:
                ((ContentListFragment) this.receiver).c0().H6();
                return Unit.a;
            case 20:
                return Integer.valueOf(((al3) this.receiver).a());
            case 21:
                ((nqw) ((xtx) this.receiver).a).setValue(Boolean.TRUE);
                return Unit.a;
            case 22:
                ((nqw) ((xtx) this.receiver).a).setValue(Boolean.FALSE);
                return Unit.a;
            case 23:
                dfs dfsVar = (dfs) this.receiver;
                dfsVar.getClass();
                ln1.f0(a930.G(dfsVar), null, null, new res(dfsVar, objArr2 == true ? 1 : 0, (byte) 4), 3);
                return Unit.a;
            case 24:
                ((dfs) this.receiver).u.g();
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((g5q) this.receiver).E6();
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                e6x e6xVar4 = ((g5q) this.receiver).o;
                e6xVar4.getClass();
                e6xVar4.m(null, m3q.a);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                e6x e6xVar5 = ((g5q) this.receiver).o;
                e6xVar5.getClass();
                e6xVar5.m(null, n3q.a);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                g5q g5qVar = (g5q) this.receiver;
                e6x e6xVar6 = g5qVar.i;
                boolean zIsEmpty = ((List) e6xVar6.getValue()).isEmpty();
                g5qVar.g.b(new a8y(g5qVar.B6(), zIsEmpty ? gp0.Empty : gp0.List));
                e6x e6xVar7 = g5qVar.k;
                Object q4qVar = zIsEmpty ? new q4q() : new t4q((List) e6xVar6.getValue());
                e6xVar7.getClass();
                e6xVar7.m(null, q4qVar);
                return Unit.a;
            default:
                g5q g5qVar2 = (g5q) this.receiver;
                g5qVar2.g.b(new t6y(g5qVar2.B6()));
                e6x e6xVar8 = g5qVar2.k;
                q4q q4qVar2 = new q4q();
                e6xVar8.getClass();
                e6xVar8.m(null, q4qVar2);
                return Unit.a;
        }
    }
}
