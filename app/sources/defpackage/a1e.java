package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a1e implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ int e;

    public /* synthetic */ a1e(int i, int i2, o7l o7lVar) {
        this.b = (byte) 2;
        l29 l29Var = l29.d;
        this.c = i;
        this.d = o7lVar;
        this.e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        o7l o7lVar = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                si3.i(i2, i, p45.i0(1), (rk5) obj, o7lVar);
                break;
            case 1:
                ((Integer) obj2).getClass();
                fos.r(i2, p45.i0(i | 1), (rk5) obj, o7lVar);
                break;
            case 2:
                l29 l29Var = l29.d;
                ((Integer) obj2).getClass();
                c8j.n(i2, p45.i0(i | 1), (rk5) obj, o7lVar);
                break;
            default:
                ((Integer) obj2).getClass();
                shj.l(i2, p45.i0(i | 1), (rk5) obj, o7lVar);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ a1e(int i, int i2, int i3, o7l o7lVar) {
        this.b = (byte) 0;
        this.c = i;
        this.e = i2;
        this.d = o7lVar;
    }

    public /* synthetic */ a1e(byte b, int i, int i2, o7l o7lVar) {
        this.b = b;
        this.c = i;
        this.d = o7lVar;
        this.e = i2;
    }
}
