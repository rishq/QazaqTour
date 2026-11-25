package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class sdl implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ o7l f;

    public /* synthetic */ sdl(Function0 function0, String str, Function0 function1, o7l o7lVar, int i) {
        this.b = (byte) 1;
        this.c = function0;
        this.d = str;
        this.e = function1;
        this.f = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                e9j.i(p45.i0(1), (rk5) obj, this.f, this.d, this.c, this.e);
                break;
            case 1:
                ((Integer) obj2).getClass();
                chj.k(p45.i0(1), (rk5) obj, this.f, this.d, this.c, this.e);
                break;
            default:
                ((Integer) obj2).getClass();
                e9j.q(p45.i0(1), (rk5) obj, this.f, this.d, this.c, this.e);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ sdl(String str, Function0 function0, Function0 function1, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.d = str;
        this.c = function0;
        this.e = function1;
        this.f = o7lVar;
    }
}
