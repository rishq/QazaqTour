package defpackage;

import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lu10 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ UserDetailsFragment c;

    public /* synthetic */ lu10(UserDetailsFragment userDetailsFragment, byte b) {
        this.b = b;
        this.c = userDetailsFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        rv10 rv10Var;
        byte b = this.b;
        Continuation continuation = null;
        boolean z = false;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        UserDetailsFragment userDetailsFragment = this.c;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                aa9 aa9Var = userDetailsFragment.d;
                if (aa9Var != null) {
                    aa9.a(aa9Var, zBooleanValue);
                    return Unit.a;
                }
                Intrinsics.l("logOfflineNotificationShownUseCase");
                throw null;
            case 1:
                kmu kmuVar = UserDetailsFragment.z;
                ((View) obj).getClass();
                jx10 jx10VarB0 = userDetailsFragment.b0();
                long jA0 = userDetailsFragment.a0();
                boolean zF6 = jx10VarB0.F6();
                iv10 iv10Var = jx10VarB0.d;
                if (zF6) {
                    mb20 mb20Var = jx10VarB0.D6().D;
                    iv10Var.getClass();
                    rv10Var = new rv10(jA0, mb20Var, c == true ? 1 : 0);
                } else {
                    mb20 mb20Var2 = jx10VarB0.D6().D;
                    iv10Var.getClass();
                    rv10Var = new rv10(jA0, mb20Var2, z ? (byte) 1 : (byte) 0);
                }
                jx10VarB0.H.b(rv10Var);
                return Unit.a;
            case 2:
                Menu menu = (Menu) obj;
                kmu kmuVar2 = UserDetailsFragment.z;
                menu.getClass();
                kx10 kx10Var = (kx10) userDetailsFragment.b0().L.d();
                boolean z2 = kx10Var != null ? kx10Var.r : false;
                boolean z3 = !z2;
                MenuItem menuItemFindItem = menu.findItem(R.id.menu_report_block_user);
                if (menuItemFindItem != null) {
                    Context contextRequireContext = userDetailsFragment.requireContext();
                    contextRequireContext.getClass();
                    p9q.u(menuItemFindItem, contextRequireContext);
                    menuItemFindItem.setVisible(z3);
                }
                MenuItem menuItemFindItem2 = menu.findItem(R.id.menu_unblock_user);
                if (menuItemFindItem2 != null) {
                    Context contextRequireContext2 = userDetailsFragment.requireContext();
                    contextRequireContext2.getClass();
                    p9q.u(menuItemFindItem2, contextRequireContext2);
                    menuItemFindItem2.setVisible(z2);
                }
                kx10 kx10Var2 = (kx10) userDetailsFragment.b0().L.d();
                z = kx10Var2 != null ? kx10Var2.t : false;
                MenuItem menuItemFindItem3 = menu.findItem(R.id.menu_remove_follower);
                if (menuItemFindItem3 == null) {
                    return null;
                }
                menuItemFindItem3.setVisible(z);
                return Unit.a;
            case 3:
                kmu kmuVar3 = UserDetailsFragment.z;
                ((a0e) obj).getClass();
                fu10 fu10Var = userDetailsFragment.p;
                if (fu10Var != null) {
                    ArrayList arrayList = userDetailsFragment.V().u.i.i;
                    if (arrayList != null) {
                        arrayList.remove(fu10Var);
                    }
                    userDetailsFragment.p = null;
                }
                fu10 fu10Var2 = userDetailsFragment.q;
                if (fu10Var2 != null) {
                    ArrayList arrayList2 = userDetailsFragment.V().u.i.i;
                    if (arrayList2 != null) {
                        arrayList2.remove(fu10Var2);
                    }
                    userDetailsFragment.q = null;
                }
                return Unit.a;
            case 4:
                kmu kmuVar4 = UserDetailsFragment.z;
                ((View) obj).getClass();
                jx10 jx10VarB1 = userDetailsFragment.b0();
                if (jx10VarB1.D6().b) {
                    jx10VarB1.C6();
                    if (jx10VarB1.A.isConnected()) {
                        jx10VarB1.H.b(new nv10(jx10VarB1.d.h, (byte) 1));
                    }
                } else {
                    jx10VarB1.I6();
                }
                return Unit.a;
            case 5:
                kmu kmuVar5 = UserDetailsFragment.z;
                ((View) obj).getClass();
                jx10 jx10VarB2 = userDetailsFragment.b0();
                cl20 cl20Var = jx10VarB2.H;
                iv10 iv10Var2 = jx10VarB2.d;
                long j = jx10VarB2.D6().a;
                boolean z4 = jx10VarB2.D6().j == null;
                iv10Var2.getClass();
                cl20Var.b(new qv10(j, z4, z ? (byte) 1 : (byte) 0));
                return Unit.a;
            case 6:
                kmu kmuVar6 = UserDetailsFragment.z;
                ((View) obj).getClass();
                jx10 jx10VarB3 = userDetailsFragment.b0();
                cl20 cl20Var2 = jx10VarB3.H;
                iv10 iv10Var3 = jx10VarB3.d;
                long j2 = jx10VarB3.D6().a;
                boolean z5 = jx10VarB3.D6().j == null;
                iv10Var3.getClass();
                cl20Var2.b(new qv10(j2, z5, c2 == true ? 1 : 0));
                return Unit.a;
            case 7:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                kmu kmuVar7 = UserDetailsFragment.z;
                if (zBooleanValue2) {
                    yj yjVar = userDetailsFragment.s;
                    awp awpVar = userDetailsFragment.j;
                    if (awpVar == null) {
                        Intrinsics.l("cameraPermissionDelegate");
                        throw null;
                    }
                    yjVar.a(awpVar.b.getPermissionString(), null);
                }
                return Unit.a;
            case 8:
                kmu kmuVar8 = UserDetailsFragment.z;
                ((View) obj).getClass();
                jx10 jx10VarB4 = userDetailsFragment.b0();
                long jA1 = userDetailsFragment.a0();
                cl20 cl20Var3 = jx10VarB4.H;
                iv10 iv10Var4 = jx10VarB4.d;
                mb20 mb20Var3 = jx10VarB4.D6().D;
                iv10Var4.getClass();
                cl20Var3.b(new rv10(jA1, mb20Var3, c3 == true ? 1 : 0));
                return Unit.a;
            default:
                kmu kmuVar9 = UserDetailsFragment.z;
                jx10 jx10VarB5 = userDetailsFragment.b0();
                ln1.f0(jx10VarB5.t, null, null, new bw10(z ? (byte) 1 : (byte) 0, jx10VarB5, continuation), 3);
                return Unit.a;
        }
    }
}
