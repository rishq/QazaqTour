package defpackage;

import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.user.CalorieInfoFragment;
import java.text.DateFormat;
import java.util.Calendar;
import java.util.Date;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rx3 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CalorieInfoFragment c;

    public /* synthetic */ rx3(CalorieInfoFragment calorieInfoFragment, byte b) {
        this.b = b;
        this.c = calorieInfoFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        y supportFragmentManager;
        byte b = this.b;
        CalorieInfoFragment calorieInfoFragment = this.c;
        switch (b) {
            case 0:
                wq10 wq10Var = (wq10) obj;
                if (wq10Var != null) {
                    wq10 wq10Var2 = calorieInfoFragment.p;
                    wq10Var.setCalorieInfo(wq10Var2 != null ? wq10Var2.getCalorieInfo() : null);
                } else {
                    DateFormat dateFormat = CalorieInfoFragment.q;
                }
                if (wq10Var != null) {
                    wq10Var.setMarkedForSync(true);
                    ba20 ba20Var = calorieInfoFragment.g;
                    if (ba20Var == null) {
                        Intrinsics.l("userWorker");
                        throw null;
                    }
                    ut3.l0(ln1.D0(ba20Var.i0(wq10Var).E(tvu.a).w(tvu.e), "CalorieInfoFragment", null, null, new rx3(calorieInfoFragment, (byte) 3), 6), calorieInfoFragment);
                }
                return Unit.a;
            case 1:
                wq10 wq10Var3 = (wq10) obj;
                DateFormat dateFormat2 = CalorieInfoFragment.q;
                wq10Var3.getClass();
                calorieInfoFragment.p = wq10Var3;
                calorieInfoFragment.a0(false);
                return Unit.a;
            case 2:
                Long l = (Long) obj;
                DateFormat dateFormat3 = CalorieInfoFragment.q;
                l.getClass();
                Calendar calendarBuild = new Calendar.Builder().setInstant(l.longValue()).build();
                calendarBuild.add(5, 1);
                Date time = calendarBuild.getTime();
                wq10 wq10Var4 = calorieInfoFragment.p;
                if (wq10Var4 != null) {
                    qx3 calorieInfo = wq10Var4.getCalorieInfo();
                    if (calorieInfo == null) {
                        calorieInfo = new qx3(null, null, null, null, null);
                    }
                    wq10Var4.setCalorieInfo(calorieInfo);
                    qx3 calorieInfo2 = wq10Var4.getCalorieInfo();
                    Date birthdayDate = calorieInfo2 != null ? calorieInfo2.getBirthdayDate() : null;
                    boolean z = birthdayDate == null || time.compareTo(birthdayDate) != 0;
                    qx3 calorieInfo3 = wq10Var4.getCalorieInfo();
                    if (calorieInfo3 != null) {
                        calorieInfo3.setBirthdayDate(time);
                    }
                    calorieInfoFragment.a0(z);
                }
                return Unit.a;
            default:
                pcz pczVar = calorieInfoFragment.f;
                if (pczVar == null) {
                    Intrinsics.l("trackRecorder");
                    throw null;
                }
                pczVar.H();
                if (((Boolean) calorieInfoFragment.i.getValue()).booleanValue()) {
                    q activity = calorieInfoFragment.getActivity();
                    if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                        supportFragmentManager.X();
                    }
                } else {
                    q activity2 = calorieInfoFragment.getActivity();
                    if (activity2 != null) {
                        activity2.finish();
                    }
                }
                return Unit.a;
        }
    }
}
