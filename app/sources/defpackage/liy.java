package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class liy implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ vlf c;
    public final /* synthetic */ cpy d;
    public final /* synthetic */ o7l e;
    public final /* synthetic */ ufx f;
    public final /* synthetic */ uhy g;
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Function1 j;
    public final /* synthetic */ tbi k;
    public final /* synthetic */ int l;
    public final /* synthetic */ short m;
    public final /* synthetic */ yiy n;
    public final /* synthetic */ Object o;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ liy(vlf vlfVar, cpy cpyVar, o7l o7lVar, uhy uhyVar, ufx ufxVar, viy viyVar, int i, int i2, Function1 function1, Boolean bool, tbi tbiVar, int i3, int i4) {
        this.c = vlfVar;
        this.d = cpyVar;
        this.e = o7lVar;
        this.g = uhyVar;
        this.f = ufxVar;
        this.n = viyVar;
        this.h = i;
        this.i = i2;
        this.j = function1;
        this.o = bool;
        this.k = tbiVar;
        this.l = i3;
        this.m = i4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.l;
        Object obj3 = this.o;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                this.c.J(this.d, this.e, this.g, this.f, (viy) this.n, this.h, this.i, this.j, (Boolean) obj3, this.k, (rk5) obj, iI0, this.m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                this.c.z(this.d, this.n, this.e, this.f, this.g, this.h, this.i, (Function2) obj3, this.j, this.k, (rk5) obj, iI1, this.m);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ liy(vlf vlfVar, cpy cpyVar, yiy yiyVar, o7l o7lVar, ufx ufxVar, uhy uhyVar, int i, int i2, Function2 function2, Function1 function1, tbi tbiVar, int i3, int i4) {
        this.c = vlfVar;
        this.d = cpyVar;
        this.n = yiyVar;
        this.e = o7lVar;
        this.f = ufxVar;
        this.g = uhyVar;
        this.h = i;
        this.i = i2;
        this.o = function2;
        this.j = function1;
        this.k = tbiVar;
        this.l = i3;
        this.m = i4;
    }
}
