package defpackage;

import android.database.SQLException;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ru5 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ru5(Object obj, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        rhl rhlVarI;
        byte b = this.b;
        boolean z = true;
        Object obj = this.d;
        boolean z2 = this.c;
        switch (b) {
            case 0:
                uhl uhlVar = (uhl) obj;
                if (!z2) {
                    uhlVar.setValue(Boolean.TRUE);
                }
                return Unit.a;
            case 1:
                m26 m26Var = (m26) obj;
                String str = z2 ? "reader" : "writer";
                StringBuilder sb = new StringBuilder();
                sb.append("Timed out attempting to acquire a " + str + " connection.");
                sb.append("\n\nWriter pool:\n");
                m26Var.c.d(sb);
                sb.append("Reader pool:");
                sb.append('\n');
                m26Var.b.d(sb);
                try {
                    szi.a0(5, sb.toString());
                    throw null;
                } catch (SQLException e) {
                    e.printStackTrace();
                    return Unit.a;
                }
            case 2:
                t61 t61Var = (t61) obj;
                if (z2 && (rhlVarI = t61Var.i()) != null) {
                    ((m4w) rhlVarI).a(Unit.a);
                }
                return Unit.a;
            case 3:
                zhl zhlVar = (zhl) obj;
                return Boolean.valueOf(zhlVar.p0() && ((Boolean) ((nqw) zhlVar.d).getValue()).booleanValue() == z2);
            case 4:
                ypr yprVar = (ypr) obj;
                if (!z2 && yprVar.e.g() <= 0.5f) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 5:
                vbd vbdVar = ivu.K;
                return evu.b((ssa) obj, z2);
            default:
                UserDetailsFragment userDetailsFragment = (UserDetailsFragment) obj;
                kmu kmuVar = UserDetailsFragment.z;
                if (z2) {
                    q qVarRequireActivity = userDetailsFragment.requireActivity();
                    qVarRequireActivity.getClass();
                    p0n.k(qVarRequireActivity);
                } else {
                    yj yjVar = userDetailsFragment.s;
                    awp awpVar = userDetailsFragment.j;
                    if (awpVar == null) {
                        Intrinsics.l("cameraPermissionDelegate");
                        throw null;
                    }
                    yjVar.a(awpVar.b.getPermissionString(), null);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ ru5(boolean z, Object obj, byte b) {
        this.b = b;
        this.c = z;
        this.d = obj;
    }
}
