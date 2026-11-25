package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pgp extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pgp(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        switch (this.b) {
            case 0:
                ((e4p) this.receiver).h3();
                break;
            case 1:
                ((e4p) this.receiver).D4();
                break;
            case 2:
                ((e4p) this.receiver).h3();
                break;
            case 3:
                ((e4p) this.receiver).c1();
                break;
            case 4:
                ((e4p) this.receiver).a();
                break;
            case 5:
                ((e4p) this.receiver).k();
                break;
            case 6:
                ((e4p) this.receiver).a();
                break;
            case 7:
                ((e4p) this.receiver).a();
                break;
            case 8:
                ((e4p) this.receiver).y2();
                break;
            case 9:
                ((e4p) this.receiver).a();
                break;
            case 10:
                ((e4p) this.receiver).y2();
                break;
            case 11:
                ((e4p) this.receiver).F4();
                break;
            case 12:
                ((e4p) this.receiver).o0();
                break;
            case 13:
                ((e4p) this.receiver).I3();
                break;
            case 14:
                ((e4p) this.receiver).a1();
                break;
            case 15:
                ((e4p) this.receiver).S();
                break;
            case 16:
                ((e4p) this.receiver).I5();
                break;
            case 17:
                ((bqp) this.receiver).h.g();
                break;
            case 18:
                ((swp) this.receiver).n();
                break;
            case 19:
                qwp qwpVar = ((swp) this.receiver).f;
                if (qwpVar != null) {
                    qwpVar.k();
                }
                break;
            case 20:
                ((swp) this.receiver).o();
                break;
            case 21:
                qwp qwpVar2 = ((swp) this.receiver).f;
                if (qwpVar2 != null) {
                    qwpVar2.k();
                }
                break;
            case 22:
                ((swp) this.receiver).n();
                break;
            case 23:
                qwp qwpVar3 = ((swp) this.receiver).f;
                if (qwpVar3 != null) {
                    qwpVar3.k();
                }
                break;
            case 24:
                ((swp) this.receiver).o();
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                qwp qwpVar4 = ((swp) this.receiver).f;
                if (qwpVar4 != null) {
                    qwpVar4.k();
                }
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                e6x e6xVar = ((dzp) this.receiver).l;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, xw00.a((xw00) value, null, 0, 2)));
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((dzp) this.receiver).D6();
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((dzp) this.receiver).B6();
                break;
            default:
                ((dzp) this.receiver).C6();
                break;
        }
        return Unit.a;
    }
}
