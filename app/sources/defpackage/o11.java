package defpackage;

import androidx.compose.foundation.gestures.FlingCancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o11 implements xyu {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public o11(z11 z11Var, c7w c7wVar) {
        this.a = (byte) 2;
        this.c = z11Var;
        this.b = c7wVar;
    }

    @Override // defpackage.xyu
    public final float a(float f) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                q11 q11Var = (q11) obj;
                float fG = q11Var.K.g(f);
                float fE = fG - q11Var.K.e();
                ((z11) obj2).a(fG, 0.0f);
                return fE;
            case 1:
                uzu uzuVar = (uzu) obj;
                if (Math.abs(f) == 0.0f || ((Boolean) uzuVar.h.invoke()).booleanValue()) {
                    return uzuVar.d(uzuVar.g(((szu) obj2).a(2, uzuVar.e(uzuVar.h(f)))));
                }
                throw new FlingCancellationException();
            default:
                ((z11) obj2).a(((c7w) obj).b.e() + f, 0.0f);
                return f;
        }
    }

    public /* synthetic */ o11(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
