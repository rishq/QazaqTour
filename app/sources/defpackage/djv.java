package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class djv extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ djv(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        Object value2;
        Object value3;
        byte b = this.b;
        vkv vkvVar = vkv.a;
        skv skvVar = skv.b;
        Continuation continuation = null;
        switch (b) {
            case 0:
                ((vjv) this.receiver).B6();
                return Unit.a;
            case 1:
                vjv vjvVar = (vjv) this.receiver;
                tfj.b(vjvVar.e, "SendToCorosViewModel", "Coros auth error", null, 12);
                vjv.F6(vjvVar);
                return Unit.a;
            case 2:
                e6x e6xVar = ((blv) this.receiver).m;
                do {
                    value = e6xVar.getValue();
                    ((clv) value).getClass();
                } while (!e6xVar.k(value, new clv(skvVar)));
                return Unit.a;
            case 3:
                e6x e6xVar2 = ((blv) this.receiver).m;
                do {
                    value2 = e6xVar2.getValue();
                    ((clv) value2).getClass();
                } while (!e6xVar2.k(value2, new clv(skvVar)));
                return Unit.a;
            case 4:
                e6x e6xVar3 = ((blv) this.receiver).m;
                do {
                    value3 = e6xVar3.getValue();
                    ((clv) value3).getClass();
                } while (!e6xVar3.k(value3, new clv(skvVar)));
                return Unit.a;
            case 5:
                blv blvVar = (blv) this.receiver;
                blvVar.i.b(p2y.DeviceIntegrationChanged, a.c(i1y.ME));
                blvVar.k.b(vkvVar);
                blvVar.D6();
                return Unit.a;
            case 6:
                blv blvVar2 = (blv) this.receiver;
                blvVar2.i.b(p2y.DeviceIntegrationChanged, a.c(i1y.ME));
                blvVar2.k.b(vkvVar);
                blvVar2.D6();
                return Unit.a;
            case 7:
                return Integer.valueOf(((qsv) this.receiver).f());
            case 8:
                return Integer.valueOf(((qsv) this.receiver).g());
            case 9:
                return Integer.valueOf(((qsv) this.receiver).f());
            case 10:
                return Integer.valueOf(((qsv) this.receiver).g());
            case 11:
                return Integer.valueOf(((qsv) this.receiver).f());
            case 12:
                return Integer.valueOf(((qsv) this.receiver).g());
            case 13:
                return Integer.valueOf(((qsv) this.receiver).f());
            case 14:
                return Integer.valueOf(((qsv) this.receiver).g());
            case 15:
                return Integer.valueOf(((qsv) this.receiver).f());
            case 16:
                return Integer.valueOf(((qsv) this.receiver).g());
            case 17:
                return Integer.valueOf(((qsv) this.receiver).f());
            case 18:
                return Integer.valueOf(((qsv) this.receiver).g());
            case 19:
                ((azv) this.receiver).W5();
                return Unit.a;
            case 20:
                ((azv) this.receiver).E();
                return Unit.a;
            case 21:
                ((azv) this.receiver).b2();
                return Unit.a;
            case 22:
                ((azv) this.receiver).W3();
                return Unit.a;
            case 23:
                ((azv) this.receiver).A2();
                return Unit.a;
            case 24:
                ((azv) this.receiver).W4();
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((d4w) this.receiver).b.b(new iyv(null, 3));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                la5 la5Var = (la5) this.receiver;
                ((AtomicBoolean) la5Var.m.h).set(true);
                dl20 dl20Var = la5Var.d;
                dl20Var.getClass();
                qxa qxaVar = dl20Var.c;
                da5 da5Var = da5.a;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(da5Var);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) da5Var, continuation, (byte) 29), 3);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((emw) this.receiver).a();
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((emw) this.receiver).b();
                return Unit.a;
            default:
                ((lf7) this.receiver).t();
                return Unit.a;
        }
    }
}
