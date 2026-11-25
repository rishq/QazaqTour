package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class pv1 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;

    public /* synthetic */ pv1(long j, Function0 function0, o7l o7lVar, int i) {
        this.b = (byte) 0;
        this.d = j;
        this.c = function0;
        this.e = o7lVar;
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                Function0 function0 = (Function0) this.c;
                o7l o7lVar = (o7l) this.e;
                ((Integer) obj2).getClass();
                si3.d(p45.i0(this.f | 1), this.d, (rk5) obj, o7lVar, function0);
                break;
            case 1:
                Function0 function1 = (Function0) this.c;
                o7l o7lVar2 = (o7l) this.e;
                ((Integer) obj2).getClass();
                qyc.a(p45.i0(this.f | 1), this.d, (rk5) obj, o7lVar2, function1);
                break;
            default:
                ((Integer) obj2).intValue();
                kby.b((tby) this.c, this.d, (mmm) this.e, (rk5) obj, p45.i0(this.f | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ pv1(Object obj, long j, Object obj2, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = j;
        this.e = obj2;
        this.f = i;
    }
}
