package defpackage;

import com.qazaqtour.trails.gallery.ui.interop.TrailGalleryFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u700 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ TrailGalleryFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u700(TrailGalleryFragment trailGalleryFragment, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = trailGalleryFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        TrailGalleryFragment trailGalleryFragment = this.j;
        switch (b) {
            case 0:
                return new u700(trailGalleryFragment, continuation, (byte) 0);
            case 1:
                return new u700(trailGalleryFragment, continuation, (byte) 1);
            case 2:
                return new u700(trailGalleryFragment, continuation, (byte) 2);
            default:
                return new u700(trailGalleryFragment, continuation, (byte) 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((u700) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        byte b2 = 0;
        TrailGalleryFragment trailGalleryFragment = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    lce lceVar = trailGalleryFragment.d;
                    if (lceVar == null) {
                        Intrinsics.l("galleryUiEventBridge");
                        throw null;
                    }
                    m4w m4wVar = lceVar.b;
                    t700 t700Var = new t700(trailGalleryFragment, (byte) 0);
                    this.i = true;
                    if (m4w.m(m4wVar, t700Var, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    k7i k7iVar = k7i.RESUMED;
                    u700 u700Var = new u700(trailGalleryFragment, continuation, b2);
                    this.i = true;
                    if (e78.Q(trailGalleryFragment, k7iVar, u700Var, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    nbe nbeVar = trailGalleryFragment.c;
                    if (nbeVar == null) {
                        Intrinsics.l("galleryToolbarUiEventBridge");
                        throw null;
                    }
                    m4w m4wVar2 = nbeVar.b;
                    t700 t700Var2 = new t700(trailGalleryFragment, (byte) 1);
                    this.i = true;
                    if (m4w.m(m4wVar2, t700Var2, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    k7i k7iVar2 = k7i.RESUMED;
                    u700 u700Var2 = new u700(trailGalleryFragment, continuation, (byte) 2);
                    this.i = true;
                    if (e78.Q(trailGalleryFragment, k7iVar2, u700Var2, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
