package defpackage;

import android.graphics.Bitmap;
import com.alltrails.alltrails.ui.sharing.ShareActivity;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gx1 implements add, i4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public gx1(Function2 function2) {
        this.b = (byte) 2;
        function2.getClass();
        this.c = function2;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) throws Exception {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                Object objC6 = ((ky1) obj2).C6((gqh) obj, continuation);
                return objC6 == vo6.COROUTINE_SUSPENDED ? objC6 : Unit.a;
            case 1:
                ((n72) obj2).l((l72) obj);
                Unit unit = Unit.a;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                return unit;
            case 2:
                return ((Function2) obj2).invoke(obj, continuation);
            case 3:
                ((Function1) obj2).invoke((Bitmap) obj);
                return Unit.a;
            case 4:
                Object objSend = ((qcw) obj2).c.send((p0p) obj, continuation);
                return objSend == vo6.COROUTINE_SUSPENDED ? objSend : Unit.a;
            case 5:
                bf20 bf20Var = (bf20) obj;
                r7s r7sVar = (r7s) obj2;
                tfj tfjVarA = r7sVar.l.a();
                bf20.a aVar = bf20.Companion;
                boolean zF = Intrinsics.f(bf20Var, aVar.getNONE());
                AtomicReference atomicReference = r7sVar.r;
                d7s d7sVar = (d7s) atomicReference.get();
                tfj.i(tfjVarA, "RecorderContentManager", "handleMapVerifierUpdate - isNone=" + zF + ", finalizedMapLocalId=" + (d7sVar != null ? Long.valueOf(d7sVar.a) : null), null, 12);
                hvp hvpVar = new hvp("RecorderContentManager", "handleMapVerifierUpdate");
                if (!Intrinsics.f(bf20Var, aVar.getNONE())) {
                    hvpVar.e("Processing verified map");
                    d7s d7sVar2 = (d7s) atomicReference.get();
                    if (d7sVar2 != null) {
                        long j = d7sVar2.a;
                        long j2 = d7sVar2.b;
                        boolean z = d7sVar2.c;
                        sgm sgmVar = d7sVar2.d;
                        t60 t60Var = d7sVar2.e;
                        boolean z2 = d7sVar2.g;
                        sgmVar.getClass();
                        d7s d7sVar3 = new d7s(j, j2, z, sgmVar, t60Var, bf20Var, z2);
                        atomicReference.set(d7sVar3);
                        r7sVar.n.g(d7sVar3);
                        hvpVar.e("Updated value emitted");
                    }
                }
                hvpVar.b("");
                return Unit.a;
            case 6:
                g3w g3wVar = (g3w) obj;
                ShareActivity shareActivity = (ShareActivity) obj2;
                int i = ShareActivity.I;
                mxt mxtVar = shareActivity.A;
                if (mxtVar != null) {
                    mxtVar.u(shareActivity, g3wVar, (ok00) shareActivity.C.getValue());
                    return Unit.a;
                }
                Intrinsics.l("shareUiEffectHandler");
                throw null;
            case 7:
                ((qbx) obj2).e.h(((Number) obj).intValue());
                return Unit.a;
            default:
                Set set = (Set) obj;
                vhi vhiVar = (vhi) obj2;
                vhiVar.getClass();
                set.getClass();
                vhiVar.h = set;
                vhiVar.l();
                return Unit.a;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.b) {
            case 0:
                if ((obj instanceof add) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            case 1:
                if ((obj instanceof add) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            case 2:
                if ((obj instanceof add) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            case 3:
                if ((obj instanceof add) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            case 4:
                if ((obj instanceof add) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            case 5:
                if ((obj instanceof add) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            case 6:
                if ((obj instanceof add) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            case 7:
                if ((obj instanceof add) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof add) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new v4e(2, (ky1) obj, ky1.class, "mergeImages", "mergeImages(Lcom/alltrails/ar/finder/ui/model/LandmarkShareableImageAttr;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            case 1:
                return new xp(2, (n72) obj, n72.class, "updateState", "updateState(Lcoil/compose/AsyncImagePainter$State;)V", 4);
            case 2:
                return (Function2) obj;
            case 3:
                return new v4e(2, (Function1) obj, hzg.class, "suspendConversion0", "suspendConversion0(Lkotlin/jvm/functions/Function1;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            case 4:
                return new v4e(2, (qcw) obj, qcw.class, "send", "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            case 5:
                return new xp(2, (r7s) obj, r7s.class, "handleMapVerifierUpdate", "handleMapVerifierUpdate(Lcom/alltrails/model/VerifiedMap;)V", 4);
            case 6:
                return new xp(2, (ShareActivity) obj, ShareActivity.class, "handleTrailShareEffect", "handleTrailShareEffect(Lcom/alltrails/infra/file/sharing/ui/model/ShareUiEffect;)V", 4);
            case 7:
                return new xp(2, (qbx) obj, qbx.class, "syncTargetToSettled", "syncTargetToSettled$infra_ui_story_carousel(I)V", 4);
            default:
                return new xp(2, (vhi) obj, vhi.class, "updateDownloadedTrailIds", "updateDownloadedTrailIds(Ljava/util/Set;)V", 4);
        }
    }

    public final int hashCode() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
        }
        return getFunctionDelegate().hashCode();
    }

    public /* synthetic */ gx1(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
