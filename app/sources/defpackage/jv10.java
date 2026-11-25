package defpackage;

import android.content.Context;
import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;
import com.alltrails.infra.permissions.android.PermissionPrePromptDialog;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.snackbar.Snackbar$SnackbarLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jv10 extends p2e {
    public static final jv10 b = new jv10(0);
    public static final jv10 c = new jv10(1);
    public static final jv10 d = new jv10(2);
    public static final jv10 e = new jv10(3);
    public static final jv10 f = new jv10(4);
    public final /* synthetic */ byte a;

    public /* synthetic */ jv10(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        byte b2 = 1;
        switch (this.a) {
            case 0:
                UserDetailsFragment userDetailsFragment = (UserDetailsFragment) fragment;
                userDetailsFragment.getClass();
                lu10 lu10Var = new lu10(userDetailsFragment, (byte) 7);
                new xh("PermissionPrePromptDialog", userDetailsFragment, new gsn((byte) 29), new sxn(1, PermissionPrePromptDialog.u, xwp.class, "newInstance", "newInstance(Lcom/alltrails/alltrails/permissions/RationaleDialogContent$PrePromptContent;)Lcom/alltrails/infra/permissions/android/PermissionPrePromptDialog;", 0, (byte) 28), new dep(lu10Var, (byte) 1)).I(new uyr(R.string.permission_prompt_allow_camera_title, R.string.permission_prompt_allow_camera_description, R.drawable.illustration_denali_binoculars, R.string.permission_prompt_allow_camera_cta, R.string.permission_prompt_allow_camera_not_now_cta));
                break;
            case 1:
                UserDetailsFragment userDetailsFragment2 = (UserDetailsFragment) fragment;
                userDetailsFragment2.getClass();
                q qVarRequireActivity = userDetailsFragment2.requireActivity();
                qVarRequireActivity.getClass();
                gn.g(qVarRequireActivity, mm0.ProfileGlobalNullState, null, null, 122);
                break;
            case 2:
                UserDetailsFragment userDetailsFragment3 = (UserDetailsFragment) fragment;
                userDetailsFragment3.getClass();
                w7.a(userDetailsFragment3, new eu10(userDetailsFragment3, (byte) 8));
                break;
            case 3:
                UserDetailsFragment userDetailsFragment4 = (UserDetailsFragment) fragment;
                userDetailsFragment4.getClass();
                p9q.H(userDetailsFragment4, false);
                break;
            case 4:
                UserDetailsFragment userDetailsFragment5 = (UserDetailsFragment) fragment;
                userDetailsFragment5.getClass();
                Integer numValueOf = Integer.valueOf(R.string.error_occurred_retry_later);
                Context contextRequireContext = userDetailsFragment5.requireContext();
                contextRequireContext.getClass();
                ComposeView composeView = new ComposeView(contextRequireContext, null, 6);
                composeView.setId(View.generateViewId());
                composeView.setViewCompositionStrategy(w2l.v);
                composeView.setContent(new gh5(true, -1177237378, new l14(numValueOf, b2)));
                gow gowVarO = gow.o(userDetailsFragment5.V().d, "", 0);
                BottomNavigationView bottomNavigationView = (BottomNavigationView) userDetailsFragment5.requireActivity().findViewById(R.id.bottom_navigation_view);
                if (bottomNavigationView != null) {
                    gowVarO.j(bottomNavigationView);
                }
                l73 l73Var = gowVarO.c;
                l73Var.getClass();
                Snackbar$SnackbarLayout snackbar$SnackbarLayout = (Snackbar$SnackbarLayout) l73Var;
                snackbar$SnackbarLayout.setPadding(0, 0, 0, 0);
                mx8 mx8Var = zfx.a;
                d19 d19Var = d19.d;
                Context context = snackbar$SnackbarLayout.getContext();
                context.getClass();
                snackbar$SnackbarLayout.setBackgroundColor(d19Var.b.a(context));
                snackbar$SnackbarLayout.addView(composeView, 0);
                gowVarO.k();
                break;
            default:
                UserDetailsFragment userDetailsFragment6 = (UserDetailsFragment) fragment;
                userDetailsFragment6.getClass();
                e6x e6xVar = userDetailsFragment6.r;
                Boolean bool = Boolean.TRUE;
                e6xVar.getClass();
                e6xVar.m(null, bool);
                break;
        }
    }
}
