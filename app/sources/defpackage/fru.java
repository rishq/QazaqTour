package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fru extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fru(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        tsu tsuVar;
        Continuation continuation = null;
        byte b = 1;
        switch (this.b) {
            case 0:
                ((jru) this.receiver).a();
                return Unit.a;
            case 1:
                ((jru) this.receiver).a();
                return Unit.a;
            case 2:
                ((jru) this.receiver).a();
                return Unit.a;
            case 3:
                ((jru) this.receiver).a();
                return Unit.a;
            case 4:
                ((jru) this.receiver).a();
                return Unit.a;
            case 5:
                ((jru) this.receiver).a();
                return Unit.a;
            case 6:
                ((jru) this.receiver).a();
                return Unit.a;
            case 7:
                ((jru) this.receiver).a();
                return Unit.a;
            case 8:
                ((jru) this.receiver).a();
                return Unit.a;
            case 9:
                ((jru) this.receiver).a();
                return Unit.a;
            case 10:
                osu osuVar = (osu) ((pqu) this.receiver);
                osuVar.s = true;
                unm unmVar = osuVar.n;
                unmVar.getClass();
                ((hz0) unmVar.c).b(new mo9(mh0.Map));
                dl20 dl20Var = osuVar.d;
                dl20Var.getClass();
                qxa qxaVar = dl20Var.c;
                sru sruVar = sru.a;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(sruVar);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) sruVar, continuation, (byte) 29), 3);
                return Unit.a;
            case 11:
                osu osuVar2 = (osu) ((pqu) this.receiver);
                b6x b6xVar = osuVar2.c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    tsuVar = (tsu) b6xVar.U4();
                    tsuVar.getClass();
                    osuVar2.h.getClass();
                } while (!e6xVar.k(value, usu.c(tsuVar)));
                return Unit.a;
            case 12:
                osu osuVar3 = (osu) ((pqu) this.receiver);
                osuVar3.getClass();
                ln1.f0(a930.G(osuVar3), null, null, new nsu(b, osuVar3, continuation), 3);
                return Unit.a;
            case 13:
                osu osuVar4 = (osu) ((pqu) this.receiver);
                osuVar4.getClass();
                ln1.f0(a930.G(osuVar4), null, null, new nsu((byte) 2, osuVar4, continuation), 3);
                return Unit.a;
            case 14:
                return Integer.valueOf(((ivu) this.receiver).getHeight());
            case 15:
                hwu hwuVar = (hwu) this.receiver;
                vy2 vy2Var = hwuVar.d;
                vy2Var.a.submit(new fwu(hwuVar, b)).getClass();
                return Unit.a;
            case 16:
                ((qsv) ((isv) this.receiver)).h();
                return Unit.a;
            case 17:
                return ((stg) this.receiver).c();
            case 18:
                hwu hwuVar2 = (hwu) ((dwu) this.receiver);
                if (!hwuVar2.m.getAndSet(true)) {
                    vy2 vy2Var2 = hwuVar2.d;
                    vy2Var2.a.submit(new fwu(hwuVar2, b)).getClass();
                }
                return Unit.a;
            case 19:
                ((i2v) this.receiver).M1();
                return Unit.a;
            case 20:
                ((i2v) this.receiver).M1();
                return Unit.a;
            case 21:
                ((i2v) this.receiver).C5();
                return Unit.a;
            case 22:
                ((m1i) this.receiver).f();
                return Unit.a;
            case 23:
                ((m1i) this.receiver).f();
                return Unit.a;
            case 24:
                ((m1i) this.receiver).f();
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((m1i) this.receiver).f();
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((lf7) this.receiver).x2();
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((lf7) this.receiver).k1();
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((vjv) this.receiver).B6();
                return Unit.a;
            default:
                ((vjv) this.receiver).B6();
                return Unit.a;
        }
    }
}
