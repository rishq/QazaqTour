package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class omz implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ byte f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ omz(byte b, int i, int i2, Object obj, Object obj2) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = i;
        this.f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                Function0 function0 = (Function0) this.c;
                o7l o7lVar = (o7l) this.d;
                ((Integer) obj2).getClass();
                shj.G(p45.i0(this.e | 1), this.f, (rk5) obj, o7lVar, function0);
                break;
            case 1:
                Function0 function1 = (Function0) this.c;
                o7l o7lVar2 = (o7l) this.d;
                ((Integer) obj2).getClass();
                mri.r(p45.i0(this.e | 1), this.f, (rk5) obj, o7lVar2, function1);
                break;
            default:
                ((Integer) obj2).getClass();
                yg8.e((u8g) this.c, (m8g) this.d, (rk5) obj, p45.i0(this.e | 1), this.f);
                break;
        }
        return Unit.a;
    }
}
