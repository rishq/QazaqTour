package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l2v implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ Function1 f;
    public final /* synthetic */ kmd g;
    public final /* synthetic */ vmd h;
    public final /* synthetic */ long i;
    public final /* synthetic */ int j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ l2v(a0t a0tVar, String str, Function1 function1, Function0 function0, kmd kmdVar, vmd vmdVar, Function1 function2, long j, cpy cpyVar, int i) {
        this.k = a0tVar;
        this.c = str;
        this.d = function1;
        this.e = function0;
        this.g = kmdVar;
        this.h = vmdVar;
        this.f = function2;
        this.i = j;
        this.l = cpyVar;
        this.j = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.j;
        Object obj3 = this.l;
        Object obj4 = this.k;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                ((a0t) obj4).S(this.c, this.d, this.e, this.g, this.h, this.f, this.i, (cpy) obj3, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                s2j.v((jdu) obj4, this.c, this.d, this.e, (a3v) obj3, this.f, this.g, this.h, this.i, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ l2v(jdu jduVar, String str, Function1 function1, Function0 function0, a3v a3vVar, Function1 function2, kmd kmdVar, vmd vmdVar, long j, int i) {
        this.k = jduVar;
        this.c = str;
        this.d = function1;
        this.e = function0;
        this.l = a3vVar;
        this.f = function2;
        this.g = kmdVar;
        this.h = vmdVar;
        this.i = j;
        this.j = i;
    }
}
