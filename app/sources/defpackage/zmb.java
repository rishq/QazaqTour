package defpackage;

import com.qazaqtour.explore.header.ui.ExploreHeaderViewState;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zmb implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ExploreHeaderViewState c;
    public final /* synthetic */ eeb d;
    public final /* synthetic */ tfg e;
    public final /* synthetic */ tfg f;
    public final /* synthetic */ o7l g;
    public final /* synthetic */ int h;

    public /* synthetic */ zmb(ExploreHeaderViewState exploreHeaderViewState, eeb eebVar, tfg tfgVar, tfg tfgVar2, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = exploreHeaderViewState;
        this.d = eebVar;
        this.e = tfgVar;
        this.f = tfgVar2;
        this.g = o7lVar;
        this.h = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                oie.k(this.c, this.d, this.e, this.f, this.g, (rk5) obj, p45.i0(this.h | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                oie.r(this.c, this.d, this.e, this.f, this.g, (rk5) obj, p45.i0(this.h | 1));
                break;
        }
        return Unit.a;
    }
}
