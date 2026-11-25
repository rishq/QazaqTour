package defpackage;

import android.content.Intent;
import android.os.Parcelable;
import android.provider.CalendarContract;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.explore.TrailDetailsActivity;
import com.alltrails.alltrails.ui.hiketogether.HikeTogetherEventActivity;
import com.alltrails.custom.route.details.ui.CustomRouteDetailsActivity;
import com.alltrails.custom.route.details.ui.model.CustomRouteDetailsArgs;
import io.ktor.http.LinkHeader;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jrf extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ HikeTogetherEventActivity j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jrf(HikeTogetherEventActivity hikeTogetherEventActivity, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = hikeTogetherEventActivity;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        HikeTogetherEventActivity hikeTogetherEventActivity = this.j;
        switch (b) {
            case 0:
                jrf jrfVar = new jrf(hikeTogetherEventActivity, continuation, (byte) 0);
                jrfVar.i = obj;
                return jrfVar;
            default:
                jrf jrfVar2 = new jrf(hikeTogetherEventActivity, continuation, (byte) 1);
                jrfVar2.i = obj;
                return jrfVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((jrf) create((trf) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((jrf) create((yr6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b7  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        long jG0;
        switch (this.h) {
            case 0:
                trf trfVar = (trf) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                int i = HikeTogetherEventActivity.t;
                boolean zF = Intrinsics.f(trfVar, nrf.a);
                HikeTogetherEventActivity hikeTogetherEventActivity = this.j;
                if (zF) {
                    hikeTogetherEventActivity.finish();
                } else if (Intrinsics.f(trfVar, prf.a)) {
                    gn.d(hikeTogetherEventActivity);
                    hikeTogetherEventActivity.finish();
                } else {
                    if (Intrinsics.f(trfVar, srf.a)) {
                        String strJ = hikeTogetherEventActivity.J();
                        if (strJ != null) {
                            d0f.V0(hikeTogetherEventActivity, null, null, null, new lie(hikeTogetherEventActivity).c(null, "", HikeTogetherEventActivity.K(strJ)), new bxe((byte) 25), new a7f((byte) 17), 14);
                        }
                    } else if (trfVar instanceof mrf) {
                        mrf mrfVar = (mrf) trfVar;
                        hrf hrfVar = mrfVar.a;
                        wu9 wu9Var = mrfVar.b;
                        long epochMilli = hrfVar.e.atTime(hrfVar.f).atZone(hrfVar.g).toInstant().toEpochMilli();
                        if (wu9Var == null) {
                            vu9 vu9Var = wu9.c;
                            jG0 = bb20.G0(2, cv9.HOURS);
                        } else {
                            if (!wu9.l(wu9Var.b)) {
                                wu9Var = null;
                            }
                            if (wu9Var != null) {
                                jG0 = wu9Var.b;
                            } else {
                                vu9 vu9Var2 = wu9.c;
                                jG0 = bb20.G0(2, cv9.HOURS);
                            }
                        }
                        Intent intentPutExtra = new Intent("android.intent.action.INSERT").setData(CalendarContract.Events.CONTENT_URI).putExtra(LinkHeader.Parameters.Title, hrfVar.b);
                        StringBuilder sb = new StringBuilder();
                        String str = hrfVar.h;
                        if (str != null) {
                            String str2 = StringsKt.T(str) ? null : str;
                            if (str2 != null) {
                                sb.append(hikeTogetherEventActivity.getString(R.string.hike_together_calendar_notes, str2));
                                sb.append("\n\n");
                            }
                        }
                        sb.append(hikeTogetherEventActivity.getString(R.string.hike_together_calendar_link, HikeTogetherEventActivity.K(hrfVar.a)));
                        hikeTogetherEventActivity.startActivity(intentPutExtra.putExtra("description", sb.toString()).putExtra("beginTime", epochMilli).putExtra("endTime", wu9.f(jG0) + epochMilli));
                    } else if (trfVar instanceof orf) {
                        fs6 fs6Var = (fs6) hikeTogetherEventActivity.s.getValue();
                        hrf hrfVar2 = ((orf) trfVar).a;
                        hrfVar2.getClass();
                        y1x y1xVar = fs6Var.j;
                        if (y1xVar != null) {
                            y1xVar.a(null);
                        }
                        fs6Var.j = null;
                        e6x e6xVar = fs6Var.f;
                        nsf nsfVar = new nsf(hrfVar2);
                        ZoneId zoneId = hrfVar2.g;
                        String str3 = hrfVar2.b;
                        LocalDate localDate = hrfVar2.e;
                        LocalTime localTime = hrfVar2.f;
                        String str4 = hrfVar2.h;
                        e6xVar.m(null, new hs6(nsfVar, null, zoneId, str3, localDate, localTime, str4 == null ? "" : str4, false));
                    } else if (trfVar instanceof rrf) {
                        long j = ((rrf) trfVar).a;
                        Intent intent = new Intent(hikeTogetherEventActivity, (Class<?>) TrailDetailsActivity.class);
                        intent.putExtra("TRAIL_REMOTE_ID", j);
                        intent.putExtra("TRAIL_ACTION", (Parcelable) null);
                        intent.putExtra("SHOW_CLOSE_NAV_ID", false);
                        intent.putExtra("TOOLTIP_ID", (String) null);
                        hikeTogetherEventActivity.startActivity(intent.addFlags(131072));
                    } else {
                        if (!(trfVar instanceof qrf)) {
                            k530.a();
                            return null;
                        }
                        qrf qrfVar = (qrf) trfVar;
                        long j2 = qrfVar.a;
                        long j3 = qrfVar.b;
                        qd0 qd0Var = qd0.Unknown;
                        v77 v77Var = v77.Default;
                        qd0Var.getClass();
                        v77Var.getClass();
                        Intent intent2 = new Intent(hikeTogetherEventActivity, (Class<?>) CustomRouteDetailsActivity.class);
                        intent2.putExtra("custom_route_details_args_key", new CustomRouteDetailsArgs(j2, j3, qd0Var, v77Var));
                        hikeTogetherEventActivity.startActivity(intent2.addFlags(131072));
                    }
                }
                return Unit.a;
            default:
                yr6 yr6Var = (yr6) this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (Intrinsics.f(yr6Var, xr6.a)) {
                    int i2 = HikeTogetherEventActivity.t;
                    this.j.H().D6(yrf.a);
                }
                return Unit.a;
        }
    }
}
