package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsActivity;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsFragment;
import com.qazaqtour.qazaqtour.ui.settings.notifications.NotificationSettingsFragment;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mvv {
    public final QazaqTourSettingsActivity a;
    public final y b;
    public final arh c;
    public final z340 d;

    public mvv(QazaqTourSettingsActivity qazaqtourSettingsActivity, y yVar, arh arhVar, z340 z340Var) {
        yVar.getClass();
        this.a = qazaqtourSettingsActivity;
        this.b = yVar;
        this.c = arhVar;
        this.d = z340Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        lvv lvvVar;
        Object objA;
        if (yk6Var instanceof lvv) {
            lvvVar = (lvv) yk6Var;
            int i = lvvVar.j;
            if ((i & Level.ALL_INT) != 0) {
                lvvVar.j = i - Level.ALL_INT;
            } else {
                lvvVar = new lvv(this, yk6Var);
            }
        } else {
            lvvVar = new lvv(this, yk6Var);
        }
        Object obj = lvvVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = lvvVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            WeakReference weakReference = new WeakReference(this.a);
            lvvVar.j = 1;
            objA = this.c.a(weakReference, lvvVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        if (objA instanceof fct) {
            y.c("EmailPreferences", "Unable to navigate to email preferences: " + gct.b(objA), true);
        }
        return Unit.a;
    }

    public final void b(ltl ltlVar) {
        Fragment fragmentM;
        ier ierVar = ltlVar.b;
        switch (ierVar == null ? -1 : kvv.a[ierVar.ordinal()]) {
            case -1:
                ss4 ss4Var = QazaqTourSettingsFragment.J1;
                hvv hvvVar = hvv.ROOT;
                ss4Var.getClass();
                fragmentM = ss4.M(hvvVar);
                break;
            case 0:
            default:
                k530.a();
                return;
            case 1:
                ss4 ss4Var2 = QazaqTourSettingsFragment.J1;
                hvv hvvVar2 = hvv.PRIVACY;
                ss4Var2.getClass();
                fragmentM = ss4.M(hvvVar2);
                break;
            case 2:
                ss4 ss4Var3 = QazaqTourSettingsFragment.J1;
                hvv hvvVar3 = hvv.CONNECTED_DEVICE;
                ss4Var3.getClass();
                fragmentM = ss4.M(hvvVar3);
                break;
            case 3:
                ss4 ss4Var4 = QazaqTourSettingsFragment.J1;
                hvv hvvVar4 = hvv.SUBSCRIPTION_MANAGEMENT;
                ss4Var4.getClass();
                fragmentM = ss4.M(hvvVar4);
                break;
            case 4:
                ss4 ss4Var5 = QazaqTourSettingsFragment.J1;
                hvv hvvVar5 = hvv.PAYMENT_METHOD;
                ss4Var5.getClass();
                fragmentM = ss4.M(hvvVar5);
                break;
            case 5:
                ss4 ss4Var6 = QazaqTourSettingsFragment.J1;
                hvv hvvVar6 = hvv.CHAT_WITH_SUPPORT;
                ss4Var6.getClass();
                fragmentM = ss4.M(hvvVar6);
                break;
            case 6:
                ss4 ss4Var7 = QazaqTourSettingsFragment.J1;
                hvv hvvVar7 = hvv.DELETE_ACCOUNT;
                ss4Var7.getClass();
                fragmentM = ss4.M(hvvVar7);
                break;
            case 7:
                NotificationSettingsFragment.g.getClass();
                fragmentM = new NotificationSettingsFragment();
                break;
        }
        y yVar = this.b;
        yVar.getClass();
        a aVar = new a(yVar);
        aVar.n(R.id.full_screen_layout, fragmentM, "QazaqTourSettingsFragment");
        aVar.g();
    }

    public final void c() {
        y yVar = this.b;
        if (yVar.K() == 0) {
            ss4 ss4Var = QazaqTourSettingsFragment.J1;
            hvv hvvVar = hvv.ROOT;
            ss4Var.getClass();
            QazaqTourSettingsFragment qazaqtourSettingsFragmentM = ss4.M(hvvVar);
            a aVar = new a(yVar);
            aVar.n(R.id.full_screen_layout, qazaqtourSettingsFragmentM, "QazaqTourSettingsFragment");
            aVar.g();
        }
    }

    public final void d(Fragment fragment, String str) {
        y yVar = this.b;
        yVar.getClass();
        a aVar = new a(yVar);
        aVar.d(str);
        aVar.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
        aVar.n(R.id.full_screen_layout, fragment, str);
        aVar.g();
    }

    public final void e(int i) {
        QazaqTourSettingsActivity qazaqtourSettingsActivity = this.a;
        xb supportActionBar = qazaqtourSettingsActivity.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.z(qazaqtourSettingsActivity.getString(i));
        }
    }
}
