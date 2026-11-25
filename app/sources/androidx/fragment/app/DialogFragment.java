package androidx.fragment.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import defpackage.ad9;
import defpackage.bd9;
import defpackage.fbu;
import defpackage.k530;
import defpackage.lr6;
import defpackage.pg5;
import defpackage.rr4;
import defpackage.v31;
import defpackage.wwd;
import defpackage.yc9;
import defpackage.zc9;
import defpackage.zvd;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class DialogFragment extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler b;
    public boolean k;
    public Dialog m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final v31 c = new v31(this, 4);
    public final yc9 d = new yc9(this);
    public final zc9 e = new zc9(this);
    public int f = 0;
    public int g = 0;
    public boolean h = true;
    public boolean i = true;
    public int j = -1;
    public final ad9 l = new ad9(this);
    public boolean q = false;

    public void T() {
        V(false, false);
    }

    public final void U() {
        V(true, false);
    }

    public final void V(boolean z, boolean z2) {
        if (this.o) {
            return;
        }
        this.o = true;
        this.p = false;
        Dialog dialog = this.m;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.m.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.b.getLooper()) {
                    onDismiss(this.m);
                } else {
                    this.b.post(this.c);
                }
            }
        }
        this.n = true;
        if (this.j >= 0) {
            y parentFragmentManager = getParentFragmentManager();
            int i = this.j;
            parentFragmentManager.getClass();
            if (i < 0) {
                k530.l(fbu.f(i, "Bad id: "));
                return;
            } else {
                parentFragmentManager.x(new wwd(parentFragmentManager, null, i, 1), z);
                this.j = -1;
                return;
            }
        }
        y parentFragmentManager2 = getParentFragmentManager();
        a aVarD = rr4.d(parentFragmentManager2, parentFragmentManager2);
        aVarD.p = true;
        aVarD.m(this);
        if (z) {
            aVarD.h(true, true);
        } else {
            aVarD.g();
        }
    }

    public int W() {
        return this.g;
    }

    public Dialog X(Bundle bundle) {
        if (y.P(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new pg5(requireContext(), W());
    }

    public final Dialog Y() {
        Dialog dialog = this.m;
        if (dialog != null) {
            return dialog;
        }
        lr6.l("DialogFragment ", this, " does not have a Dialog.");
        return null;
    }

    public final void Z(int i, int i2) {
        if (y.P(2)) {
            Log.d("FragmentManager", "Setting style and theme for DialogFragment " + this + " to " + i + ", " + i2);
        }
        this.f = i;
        if (i == 2 || i == 3) {
            this.g = R.style.Theme.Panel;
        }
        if (i2 != 0) {
            this.g = i2;
        }
    }

    public void a0(Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void b0(y yVar, String str) {
        this.o = false;
        this.p = true;
        a aVarD = rr4.d(yVar, yVar);
        aVarD.p = true;
        aVarD.j(0, this, str, 1);
        aVarD.g();
    }

    @Override // androidx.fragment.app.Fragment
    public final zvd createFragmentContainer() {
        return new bd9(this, super.createFragmentContainer());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        getViewLifecycleOwnerLiveData().f(this.l);
        if (this.p) {
            return;
        }
        this.o = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.b = new Handler();
        this.i = this.mContainerId == 0;
        if (bundle != null) {
            this.f = bundle.getInt("android:style", 0);
            this.g = bundle.getInt("android:theme", 0);
            this.h = bundle.getBoolean("android:cancelable", true);
            this.i = bundle.getBoolean("android:showsDialog", this.i);
            this.j = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Dialog dialog = this.m;
        if (dialog != null) {
            this.n = true;
            dialog.setOnDismissListener(null);
            this.m.dismiss();
            if (!this.o) {
                onDismiss(this.m);
            }
            this.m = null;
            this.q = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        if (!this.p && !this.o) {
            this.o = true;
        }
        getViewLifecycleOwnerLiveData().j(this.l);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.n) {
            return;
        }
        if (y.P(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        V(true, true);
    }

    @Override // androidx.fragment.app.Fragment
    public final LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        boolean z = this.i;
        if (z && !this.k) {
            if (z && !this.q) {
                try {
                    this.k = true;
                    Dialog dialogX = X(bundle);
                    this.m = dialogX;
                    if (this.i) {
                        a0(dialogX, this.f);
                        Context context = getContext();
                        if (context instanceof Activity) {
                            this.m.setOwnerActivity((Activity) context);
                        }
                        this.m.setCancelable(this.h);
                        this.m.setOnCancelListener(this.d);
                        this.m.setOnDismissListener(this.e);
                        this.q = true;
                    } else {
                        this.m = null;
                    }
                    this.k = false;
                } catch (Throwable th) {
                    this.k = false;
                    throw th;
                }
            }
            if (y.P(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.m;
            if (dialog != null) {
                return layoutInflaterOnGetLayoutInflater.cloneInContext(dialog.getContext());
            }
        } else if (y.P(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.i) {
                Log.d("FragmentManager", "mShowsDialog = false: ".concat(str));
                return layoutInflaterOnGetLayoutInflater;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: ".concat(str));
        }
        return layoutInflaterOnGetLayoutInflater;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Dialog dialog = this.m;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.f;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.g;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.h;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.i;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.j;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = this.m;
        if (dialog != null) {
            this.n = false;
            dialog.show();
            View decorView = this.m.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(com.alltrails.alltrails.R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(com.alltrails.alltrails.R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(com.alltrails.alltrails.R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Dialog dialog = this.m;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewStateRestored(Bundle bundle) {
        Bundle bundle2;
        super.onViewStateRestored(bundle);
        if (this.m == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.m.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.Fragment
    public final void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.performCreateView(layoutInflater, viewGroup, bundle);
        if (this.mView != null || this.m == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.m.onRestoreInstanceState(bundle2);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }
}
