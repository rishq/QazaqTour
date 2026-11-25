package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l0p implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ h0p c;
    public final /* synthetic */ int d;

    public /* synthetic */ l0p(h0p h0pVar, int i, byte b) {
        this.b = b;
        this.c = h0pVar;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        int i = this.d;
        h0p h0pVar = this.c;
        rdt rdtVar = (rdt) obj;
        switch (b) {
            case 0:
                rdtVar.getClass();
                rdtVar.v(1.0f - Math.abs(isi.M(h0pVar, i)));
                break;
            case 1:
                rdtVar.getClass();
                float fM = isi.M(h0pVar, i);
                rdtVar.B(Math.abs(fM) * (-250.0f));
                rdtVar.C(Math.abs(fM) * 100.0f);
                break;
            case 2:
                rdtVar.getClass();
                float fM2 = isi.M(h0pVar, i);
                float fAbs = ((1.0f - Math.abs(fM2)) * 0.049999952f) + 1.0f;
                rdtVar.B(Float.intBitsToFloat((int) (rdtVar.s >> 32)) * fM2);
                rdtVar.s(fAbs);
                rdtVar.v(fAbs);
                rdtVar.c(1.0f - Math.abs(fM2));
                break;
            case 3:
                rdtVar.getClass();
                float fM3 = isi.M(h0pVar, i);
                rdtVar.B(Float.intBitsToFloat((int) (rdtVar.s >> 32)) * fM3);
                rdtVar.c(1.0f - Math.abs(fM3));
                break;
            default:
                rdtVar.getClass();
                float fAbs2 = ((1.0f - Math.abs(isi.M(h0pVar, i))) * 0.19999999f) + 0.8f;
                rdtVar.s(fAbs2);
                rdtVar.v(fAbs2);
                break;
        }
        return Unit.a;
    }
}
