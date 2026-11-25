package defpackage;

import android.view.View;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.explore.a;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.alltrails.ui.saved.SavedActivity;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.model.MapIdentifier;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uju extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ SavedActivity j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uju(Continuation continuation, SavedActivity savedActivity, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = savedActivity;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        SavedActivity savedActivity = this.j;
        switch (b) {
            case 0:
                uju ujuVar = new uju(continuation, savedActivity, (byte) 0);
                ujuVar.i = obj;
                return ujuVar;
            case 1:
                uju ujuVar2 = new uju(continuation, savedActivity, (byte) 1);
                ujuVar2.i = obj;
                return ujuVar2;
            default:
                uju ujuVar3 = new uju(continuation, savedActivity, (byte) 2);
                ujuVar3.i = obj;
                return ujuVar3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((uju) create(obj, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        SavedActivity savedActivity = this.j;
        switch (b) {
            case 0:
                Object obj2 = this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((xi9) obj2).a(savedActivity);
                return Unit.a;
            case 1:
                Object obj3 = this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                int i = SavedActivity.y1;
                qou qouVar = ((vou) obj3).a;
                if (qouVar != null) {
                    boolean z = qouVar instanceof oou;
                    SavedActivity savedActivity2 = this.j;
                    if (z) {
                        savedActivity2.startActivity(a.b(savedActivity2, ((oou) qouVar).a, 28));
                    } else if (qouVar instanceof nou) {
                        savedActivity2.startActivity(x2j.b0(((nou) qouVar).a, savedActivity2));
                    } else if (qouVar instanceof kou) {
                        savedActivity2.startActivity(b0f.D(((kou) qouVar).a, savedActivity2));
                    } else if (qouVar instanceof jou) {
                        int i2 = RecordingDetailActivity.B1;
                        jou jouVar = (jou) qouVar;
                        savedActivity2.startActivity(us5.d(savedActivity2, jcs.a(tcs.Companion, jouVar.b, jouVar.a), (1952 & 4) != 0 ? false : false, (1952 & 8) != 0 ? null : null, (1952 & 16) != 0 ? null : null, (1952 & 32) != 0 ? false : false, false, false, null, null, null));
                    } else if (qouVar instanceof lou) {
                        lou louVar = (lou) qouVar;
                        savedActivity2.b0(b40.c.m30constructorimpl(louVar.a), b40.a.m23constructorimpl(louVar.b));
                    } else if (qouVar instanceof mou) {
                        mou mouVar = (mou) qouVar;
                        long jM30constructorimpl = b40.c.m30constructorimpl(mouVar.a);
                        long jM23constructorimpl = b40.a.m23constructorimpl(mouVar.b);
                        if (jM30constructorimpl > 0) {
                            savedActivity2.E(jM30constructorimpl, sgm.MAP_CARD);
                        } else {
                            savedActivity2.F(jM23constructorimpl, sgm.MAP_CARD);
                        }
                    } else if (qouVar instanceof pou) {
                        j020 j020Var = ((pou) qouVar).a;
                        if (j020Var.h()) {
                            ((imu) savedActivity2.W()).c();
                        } else {
                            hmu hmuVarW = savedActivity2.W();
                            long jA = j020Var.a();
                            s9 s9Var = savedActivity2.s;
                            if (s9Var == null) {
                                Intrinsics.l("withCurrentUser");
                                throw null;
                            }
                            ws10 ws10Var = s9Var.a.k;
                            int i3 = SavedActivity.y1;
                            ws10Var.getClass();
                            ((imu) hmuVarW).d(ws10Var.r(j020Var.c()), jA, j020Var.b(), j020Var.e());
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            default:
                Object obj4 = this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                zru zruVar = (zru) obj4;
                int i4 = SavedActivity.y1;
                if (zruVar != null) {
                    if (zruVar instanceof wru) {
                        savedActivity.startActivity(a.b(savedActivity, ((wru) zruVar).a, 28));
                    } else if (zruVar instanceof uru) {
                        savedActivity.startActivity(x2j.b0(((uru) zruVar).a, savedActivity));
                    } else if (zruVar instanceof sru) {
                        y supportFragmentManager = savedActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        View viewFindViewById = savedActivity.findViewById(R.id.full_screen_layout);
                        viewFindViewById.getClass();
                        new zxm(supportFragmentManager, viewFindViewById).J(zji.b);
                    } else if (zruVar instanceof pru) {
                        savedActivity.startActivity(b0f.D(((pru) zruVar).a, savedActivity));
                    } else if (zruVar instanceof qru) {
                        qru qruVar = (qru) zruVar;
                        savedActivity.b0(qruVar.a, qruVar.b);
                    } else if (zruVar instanceof yru) {
                        yru yruVar = (yru) zruVar;
                        long j = yruVar.a;
                        long j2 = yruVar.b;
                        if (j > 0) {
                            savedActivity.E(j, sgm.MAP_CARD);
                        } else {
                            savedActivity.F(j2, sgm.MAP_CARD);
                        }
                    } else if (zruVar instanceof xru) {
                        xru xruVar = (xru) zruVar;
                        long j3 = xruVar.c;
                        Long lValueOf = j3 > 0 ? Long.valueOf(j3) : null;
                        long j4 = xruVar.b;
                        savedActivity.g(new MapIdentifier(lValueOf, j4 > 0 ? Long.valueOf(j4) : null, Long.valueOf(xruVar.a), null, 8, null));
                    } else if (zruVar instanceof tru) {
                        tru truVar = (tru) zruVar;
                        long j5 = truVar.b;
                        Long lValueOf2 = j5 > 0 ? Long.valueOf(j5) : null;
                        long j6 = truVar.a;
                        savedActivity.g(new MapIdentifier(lValueOf2, j6 > 0 ? Long.valueOf(j6) : null, null, null, 8, null));
                    } else if (zruVar instanceof vru) {
                        Object value = savedActivity.B.getValue();
                        value.getClass();
                        ((car) ((baw) value)).c(savedActivity, UpsellTrigger.Feature.Paywall.SavedDownloadsNullStateUpsellCta, null);
                    } else if (zruVar instanceof rru) {
                        gn.d(savedActivity);
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
        }
    }
}
