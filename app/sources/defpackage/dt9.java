package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dt9 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ dt9(o7l o7lVar, String str, boolean z, int i) {
        this.c = o7lVar;
        this.d = str;
        this.e = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        boolean z = this.e;
        String str = this.d;
        o7l o7lVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                sao.k(p45.i0(1), rk5Var, o7lVar, str, z);
                break;
            default:
                zfj.o(p45.i0(1), rk5Var, o7lVar, str, z);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ dt9(String str, boolean z, o7l o7lVar, int i) {
        this.d = str;
        this.e = z;
        this.c = o7lVar;
    }
}
