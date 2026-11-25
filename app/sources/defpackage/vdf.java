package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class vdf implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ o7l e;

    public /* synthetic */ vdf(o7l o7lVar, String str, Function0 function0, int i) {
        this.b = (byte) 0;
        this.e = o7lVar;
        this.c = str;
        this.d = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        o7l o7lVar = this.e;
        Function0 function0 = this.d;
        String str = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                wv7.p(p45.i0(7), rk5Var, o7lVar, str, function0);
                break;
            case 1:
                str.a(p45.i0(1), rk5Var, o7lVar, str, function0);
                break;
            case 2:
                e9j.p(p45.i0(1), rk5Var, o7lVar, str, function0);
                break;
            default:
                cv00.a(p45.i0(1), rk5Var, o7lVar, str, function0);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ vdf(String str, o7l o7lVar, Function0 function0, int i) {
        this.b = (byte) 2;
        this.c = str;
        this.e = o7lVar;
        this.d = function0;
    }

    public /* synthetic */ vdf(String str, Function0 function0, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = str;
        this.d = function0;
        this.e = o7lVar;
    }
}
