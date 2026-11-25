package defpackage;

import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jsn extends xp implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jsn(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        byte b = 0;
        byte b2 = 1;
        Continuation continuation = null;
        switch (this.b) {
            case 0:
                htn htnVar = (htn) this.receiver;
                htnVar.getClass();
                ln1.f0(a930.G(htnVar), null, null, new ysn(htnVar, continuation, b2), 3);
                break;
            case 1:
                htn htnVar2 = (htn) this.receiver;
                htnVar2.getClass();
                ln1.f0(a930.G(htnVar2), null, null, new atn(htnVar2, continuation, b), 3);
                break;
            case 2:
                htn htnVar3 = (htn) this.receiver;
                htnVar3.getClass();
                ln1.f0(a930.G(htnVar3), null, null, new atn(htnVar3, continuation, b2), 3);
                break;
            case 3:
                emn emnVar = (emn) this.receiver;
                emnVar.getClass();
                ln1.f0(a930.G(emnVar), null, null, new amn(emnVar, continuation, b), 3);
                break;
            case 4:
                eto.b((eto) this.receiver);
                break;
            case 5:
                eto.b((eto) this.receiver);
                break;
            case 6:
                nip nipVar = (nip) this.receiver;
                nipVar.getClass();
                ln1.f0(a930.G(nipVar), null, null, new lip(nipVar, continuation, b), 3);
                break;
            case 7:
                ((dol) this.receiver).e();
                break;
            case 8:
                g5q g5qVar = (g5q) this.receiver;
                g5qVar.getClass();
                ln1.f0(a930.G(g5qVar), null, null, new d5q(g5qVar, continuation, b2), 3);
                break;
            case 9:
                g5q g5qVar2 = (g5q) this.receiver;
                g5qVar2.getClass();
                ln1.f0(a930.G(g5qVar2), null, null, new d5q(g5qVar2, continuation, b), 3);
                break;
            case 10:
                g5q g5qVar3 = (g5q) this.receiver;
                g5qVar3.getClass();
                ln1.f0(a930.G(g5qVar3), null, null, new yz0((Object) g5qVar3, continuation, (byte) 18), 3);
                break;
            case 11:
                p9q.H((RecordingDetailFragment) this.receiver, true);
                break;
            case 12:
                blv blvVar = (blv) this.receiver;
                e6x e6xVar = blvVar.o;
                e6x e6xVar2 = blvVar.m;
                do {
                    value = e6xVar2.getValue();
                    ((clv) value).getClass();
                } while (!e6xVar2.k(value, new clv(rkv.b)));
                ln1.f0(a930.G(blvVar), null, null, new ea(blvVar, continuation, (byte) 21), 3);
                break;
            default:
                y0x y0xVar = (y0x) this.receiver;
                y0xVar.getClass();
                ln1.f0(a930.G(y0xVar), null, null, new w0x(y0xVar, continuation, (byte) 2), 3);
                break;
        }
        return Unit.a;
    }
}
