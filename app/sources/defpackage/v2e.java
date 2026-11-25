package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class v2e implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ cpy e;
    public final /* synthetic */ cpy f;
    public final /* synthetic */ cpy g;
    public final /* synthetic */ ufx h;
    public final /* synthetic */ long i;
    public final /* synthetic */ ufx j;
    public final /* synthetic */ int k;
    public final /* synthetic */ short l;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ v2e(Function0 function0, o7l o7lVar, cpy cpyVar, cpy cpyVar2, cpy cpyVar3, ufx ufxVar, long j, ufx ufxVar2, int i, int i2, byte b) {
        this.b = b;
        this.c = function0;
        this.d = o7lVar;
        this.e = cpyVar;
        this.f = cpyVar2;
        this.g = cpyVar3;
        this.h = ufxVar;
        this.i = j;
        this.j = ufxVar2;
        this.k = i;
        this.l = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                dl5.m(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, (rk5) obj, p45.i0(this.k | 1), this.l);
                break;
            default:
                ((Integer) obj2).getClass();
                dl5.t(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, (rk5) obj, p45.i0(this.k | 1), this.l);
                break;
        }
        return Unit.a;
    }
}
