package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class oet implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ String c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ int e;

    public /* synthetic */ oet(int i, String str, o7l o7lVar, int i2) {
        this.e = i;
        this.c = str;
        this.d = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        o7l o7lVar = this.d;
        String str = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                c8j.h(i, str, o7lVar, rk5Var, p45.i0(1));
                break;
            default:
                egj.d(p45.i0(i | 1), rk5Var, o7lVar, str);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ oet(String str, o7l o7lVar, int i) {
        this.c = str;
        this.d = o7lVar;
        this.e = i;
    }
}
