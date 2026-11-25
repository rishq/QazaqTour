package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ru7 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ru7(o7l o7lVar, Function0 function0, int i, int i2) {
        this.b = (byte) 0;
        this.d = o7lVar;
        this.c = function0;
        this.e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                nie.g(p45.i0(1), this.e, rk5Var, this.d, this.c);
                break;
            case 1:
                cd2.m(p45.i0(this.e | 1), rk5Var, this.d, this.c);
                break;
            case 2:
                swi.h(p45.i0(this.e | 1), rk5Var, this.d, this.c);
                break;
            case 3:
                t2j.v(p45.i0(this.e | 1), rk5Var, this.d, this.c);
                break;
            default:
                f6j.w(p45.i0(this.e | 1), rk5Var, this.d, this.c);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ru7(Function0 function0, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = function0;
        this.d = o7lVar;
        this.e = i;
    }
}
