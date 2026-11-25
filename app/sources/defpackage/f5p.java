package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f5p extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f5p(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        byte b = 1;
        byte b2 = 0;
        Continuation continuation = null;
        switch (this.b) {
            case 0:
                ((ty) this.receiver).j.g();
                break;
            case 1:
                p7p p7pVar = (p7p) this.receiver;
                p7pVar.k.b(new kcp(yo0.ParkListView, null, null, String.valueOf(p7pVar.b)));
                ln1.f0(p7pVar.g, null, null, new o7p(p7pVar, continuation, b2), 3);
                break;
            case 2:
                ((p7p) this.receiver).a();
                break;
            case 3:
                p7p p7pVar2 = (p7p) this.receiver;
                p7pVar2.e.K2(new qyn(p7pVar2, (byte) 7));
                break;
            case 4:
                p7p p7pVar3 = (p7p) this.receiver;
                p7pVar3.d.I4(new m7p(p7pVar3, (byte) 4));
                ln1.f0(p7pVar3.g, null, null, new o7p(p7pVar3, continuation, b), 3);
                break;
            case 5:
                ((p7p) this.receiver).b();
                break;
            case 6:
                ((p7p) this.receiver).b();
                break;
            case 7:
                ((p7p) this.receiver).a();
                break;
            case 8:
                vap vapVar = (vap) this.receiver;
                vapVar.h.b(new kcp(yo0.ParkEducationalSheet, Double.valueOf(((ntk) vapVar.o.getValue()).a), Long.valueOf(((Number) vapVar.p.getValue()).intValue()), String.valueOf(((Number) vapVar.m.getValue()).longValue())));
                ln1.f0(a930.G(vapVar), null, null, new tap(vapVar, continuation, b), 3);
                break;
            case 9:
                e6x e6xVar = ((vap) this.receiver).r;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, xap.a((xap) value, qap.NONE, null, false, 111)));
                break;
            case 10:
                ((n1g) this.receiver).h.g();
                break;
            case 11:
                ((e4p) this.receiver).a();
                break;
            case 12:
                ((e4p) this.receiver).a();
                break;
            case 13:
                ((e4p) this.receiver).a();
                break;
            case 14:
                ((e4p) this.receiver).a();
                break;
            case 15:
                ((e4p) this.receiver).a();
                break;
            case 16:
                ((e4p) this.receiver).a();
                break;
            case 17:
                ((e4p) this.receiver).a();
                break;
            case 18:
                ((e4p) this.receiver).h3();
                break;
            case 19:
                ((e4p) this.receiver).D4();
                break;
            case 20:
                ((e4p) this.receiver).D4();
                break;
            case 21:
                ((e4p) this.receiver).h3();
                break;
            case 22:
                ((e4p) this.receiver).D4();
                break;
            case 23:
                ((e4p) this.receiver).h3();
                break;
            case 24:
                ((e4p) this.receiver).D4();
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((e4p) this.receiver).D4();
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((e4p) this.receiver).D4();
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((e4p) this.receiver).h3();
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((e4p) this.receiver).D4();
                break;
            default:
                ((e4p) this.receiver).D4();
                break;
        }
        return Unit.a;
    }
}
