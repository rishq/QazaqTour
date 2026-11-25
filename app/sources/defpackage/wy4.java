package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wy4 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ cpy c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ String f;
    public final /* synthetic */ int g;

    public /* synthetic */ wy4(cpy cpyVar, Function0 function0, boolean z, String str, int i) {
        this.c = cpyVar;
        this.d = function0;
        this.e = z;
        this.f = str;
        this.g = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                zvz.w(p45.i0(i | 1), (rk5) obj, this.c, this.f, this.d, this.e);
                break;
            default:
                ((Integer) obj2).getClass();
                mri.b(p45.i0(i | 1), (rk5) obj, this.c, this.f, this.d, this.e);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ wy4(String str, Function0 function0, boolean z, cpy cpyVar, int i) {
        this.f = str;
        this.d = function0;
        this.e = z;
        this.c = cpyVar;
        this.g = i;
    }
}
