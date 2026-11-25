package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.settings.facebookconnection.FacebookConnectionFragment;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r8c extends vb3 {
    public final d8c e;
    public final w7c f;

    public r8c(d8c d8cVar, w7c w7cVar) {
        super(d8cVar.a);
        this.e = d8cVar;
        this.f = w7cVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        xii xiiVar = (xii) dj20Var;
        xiiVar.getClass();
        xiiVar.t.setText(xiiVar.d.getContext().getString(R.string.facebook_login_friends_last_sync, this.e.b));
        final byte b = 0;
        xiiVar.s.setOnClickListener(new View.OnClickListener(this) { // from class: q8c
            public final /* synthetic */ r8c c;

            {
                this.c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                r8c r8cVar = this.c;
                switch (b2) {
                    case 0:
                        FacebookConnectionFragment facebookConnectionFragment = r8cVar.f.b.a;
                        facebookConnectionFragment.b0(R.string.facebook_unlink_confirmation_message, new u7c(facebookConnectionFragment, (byte) 1));
                        break;
                    default:
                        FacebookConnectionFragment facebookConnectionFragment2 = r8cVar.f.b.a;
                        zz5 zz5Var = facebookConnectionFragment2.a0().e;
                        ye0 ye0Var = ye0.Facebook;
                        we0 we0Var = we0.FacebookSettings;
                        ye0Var.getClass();
                        we0Var.getClass();
                        zz5Var.getClass();
                        zz5Var.b.b(new w55(ye0Var, we0Var));
                        facebookConnectionFragment2.a0().C6(facebookConnectionFragment2);
                        break;
                }
            }
        });
        final byte b2 = 1;
        xiiVar.u.setOnClickListener(new View.OnClickListener(this) { // from class: q8c
            public final /* synthetic */ r8c c;

            {
                this.c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                r8c r8cVar = this.c;
                switch (b3) {
                    case 0:
                        FacebookConnectionFragment facebookConnectionFragment = r8cVar.f.b.a;
                        facebookConnectionFragment.b0(R.string.facebook_unlink_confirmation_message, new u7c(facebookConnectionFragment, (byte) 1));
                        break;
                    default:
                        FacebookConnectionFragment facebookConnectionFragment2 = r8cVar.f.b.a;
                        zz5 zz5Var = facebookConnectionFragment2.a0().e;
                        ye0 ye0Var = ye0.Facebook;
                        we0 we0Var = we0.FacebookSettings;
                        ye0Var.getClass();
                        we0Var.getClass();
                        zz5Var.getClass();
                        zz5Var.b.b(new w55(ye0Var, we0Var));
                        facebookConnectionFragment2.a0().C6(facebookConnectionFragment2);
                        break;
                }
            }
        });
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.list_item_facebook_friends_linked;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        r8c r8cVar = ub3Var instanceof r8c ? (r8c) ub3Var : null;
        return Intrinsics.f(r8cVar != null ? r8cVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = xii.v;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        xii xiiVar = (xii) ek20.c(null, view, R.layout.list_item_facebook_friends_linked);
        l8i viewLifecycleOwner = this.f.a.getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        s7j.U(xiiVar, viewLifecycleOwner);
        return xiiVar;
    }
}
