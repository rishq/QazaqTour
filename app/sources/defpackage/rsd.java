package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class rsd implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ rsd(o7l o7lVar, String str, String str2, int i) {
        this.b = (byte) 1;
        this.c = o7lVar;
        this.d = str;
        this.e = str2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        o7l o7lVar = this.c;
        String str = this.e;
        String str2 = this.d;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                cb60.n(p45.i0(1), rk5Var, o7lVar, str2, str);
                break;
            case 1:
                e250.D(p45.i0(1), rk5Var, o7lVar, str2, str);
                break;
            case 2:
                keh.h(p45.i0(1), rk5Var, o7lVar, str2, str);
                break;
            default:
                egj.M(p45.i0(1), rk5Var, o7lVar, str2, str);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ rsd(String str, String str2, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.d = str;
        this.e = str2;
        this.c = o7lVar;
    }
}
