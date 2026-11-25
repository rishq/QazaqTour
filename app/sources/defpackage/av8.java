package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.area.download.ui.alert.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class av8 extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ sb60 i;
    public final /* synthetic */ long j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av8(sb60 sb60Var, long j, boolean z, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.i = sb60Var;
        this.j = j;
        this.k = z;
        this.l = z2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new av8(this.i, this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((av8) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z2;
        sb60 sb60Var = this.i;
        dc8 dc8Var = (dc8) sb60Var.c;
        lc8 lc8Var = (lc8) sb60Var.d;
        ofy ofyVar = (ofy) sb60Var.e;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z3 = this.h;
        long j = this.j;
        if (!z3) {
            hzg.W(obj);
            tfj.b(ofyVar.a(), "DeleteAreaDownloadUseCase", d6e.i(j, "Deleting area download for area "), null, 12);
            if (this.k) {
                gx8 gx8Var = gx8.p;
                a8h a8hVarB = lc8Var.b(j);
                if (a8hVarB != null) {
                    fc8 fc8Var = a8hVarB.a;
                    boolean zEquals = fb20.G(fc8Var.g).equals(z02.a);
                    es00 es00Var = (es00) sb60Var.h;
                    if (zEquals) {
                        String str = fc8Var.b;
                        b bVar = (b) es00Var;
                        bVar.getClass();
                        str.getClass();
                        zfx.a.getClass();
                        mx8 mx8Var = mx8.a;
                        String string = bVar.a.getString(R.string.download_area_ui_alert_remove, str);
                        string.getClass();
                        bVar.b.a(v02.b, new b810(gx8Var, string, a810.Info, null, null, 242));
                    } else {
                        b bVar2 = (b) es00Var;
                        bVar2.getClass();
                        zfx.a.getClass();
                        mx8 mx8Var2 = mx8.a;
                        String string2 = bVar2.a.getString(R.string.download_area_ui_alert_cancel);
                        string2.getClass();
                        bVar2.b.a(t02.b, new b810(gx8Var, string2, a810.Info, null, null, 242));
                    }
                }
            }
            if (this.l) {
                tfj.b(ofyVar.a(), "DeleteAreaDownloadUseCase", d6e.i(j, "Deleting progress data for area "), null, 12);
                bvt bvtVar = lc8Var.a;
                ic8 ic8Var = new ic8(lc8Var, j);
                z = false;
                z2 = true;
                khg.x0(bvtVar, false, true, ic8Var);
            } else {
                z = false;
                z2 = true;
            }
            qpa qpaVar = (qpa) khg.x0(dc8Var.a, z2, z, new ub8(j, (byte) 8));
            if (qpaVar == null) {
                return Unit.a;
            }
            String str2 = qpaVar.c;
            this.h = z2;
            if (sb60Var.k(j, this, str2) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        tfj.b(ofyVar.a(), "DeleteAreaDownloadUseCase", d6e.i(j, "Deleting content data for area "), null, 12);
        khg.x0(dc8Var.a, false, true, new ub8(j, (byte) 20));
        khg.x0(dc8Var.a, false, true, new ub8(j, (byte) 21));
        return Unit.a;
    }
}
