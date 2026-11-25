package com.bumptech.glide.manager;

import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import com.bumptech.glide.a;
import defpackage.hpk;
import defpackage.i8i;
import defpackage.kl40;
import defpackage.m7t;
import defpackage.n7t;
import defpackage.ta20;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class RequestManagerFragment extends Fragment {
    public final kl40 b;
    public final hpk c;
    public final HashSet d;
    public m7t e;
    public RequestManagerFragment f;

    public RequestManagerFragment() {
        kl40 kl40Var = new kl40();
        this.c = new hpk(this, (byte) 10);
        this.d = new HashSet();
        this.b = kl40Var;
    }

    @Override // android.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            RequestManagerFragment requestManagerFragment = this.f;
            if (requestManagerFragment != null) {
                requestManagerFragment.d.remove(this);
                this.f = null;
            }
            n7t n7tVar = a.a(activity).g;
            n7tVar.getClass();
            RequestManagerFragment requestManagerFragmentD = n7tVar.d(activity.getFragmentManager());
            this.f = requestManagerFragmentD;
            if (equals(requestManagerFragmentD)) {
                return;
            }
            this.f.d.add(this);
        } catch (IllegalStateException e) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e);
            }
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.b.a();
        RequestManagerFragment requestManagerFragment = this.f;
        if (requestManagerFragment != null) {
            requestManagerFragment.d.remove(this);
            this.f = null;
        }
    }

    @Override // android.app.Fragment
    public final void onDetach() {
        super.onDetach();
        RequestManagerFragment requestManagerFragment = this.f;
        if (requestManagerFragment != null) {
            requestManagerFragment.d.remove(this);
            this.f = null;
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        kl40 kl40Var = this.b;
        kl40Var.c = true;
        Iterator it = ta20.K((Set) kl40Var.b).iterator();
        while (it.hasNext()) {
            ((i8i) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        kl40 kl40Var = this.b;
        kl40Var.c = false;
        Iterator it = ta20.K((Set) kl40Var.b).iterator();
        while (it.hasNext()) {
            ((i8i) it.next()).onStop();
        }
    }

    @Override // android.app.Fragment
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{parent=");
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            parentFragment = null;
        }
        sb.append(parentFragment);
        sb.append("}");
        return sb.toString();
    }
}
