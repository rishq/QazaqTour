package com.alltrails.alltrails.ui.photo;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.BaseFragment;
import com.alltrails.alltrails.ui.util.HackyViewPager;
import defpackage.b63;
import defpackage.c63;
import defpackage.c6j;
import defpackage.ei;
import defpackage.h7z;
import defpackage.j530;
import defpackage.k530;
import defpackage.l530;
import defpackage.m530;
import defpackage.qpy;
import defpackage.wyo;
import defpackage.y;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BasePhotoFragment extends BaseFragment {
    public Animation f;
    public Animation g;
    public View h;
    public ei i;
    public int j = -2;
    public wyo k;

    public abstract void b0();

    public final void c0(boolean z) {
        qpy l530Var;
        View view = this.h;
        if (view != null) {
            Window window = getActivity().getWindow();
            c6j c6jVar = new c6j(view);
            int i = Build.VERSION.SDK_INT;
            if (i >= 35) {
                l530Var = new m530(window, c6jVar);
            } else {
                l530Var = i >= 30 ? new l530(window, c6jVar) : new j530(window, c6jVar);
            }
            l530Var.h();
            if (z) {
                l530Var.b();
            } else {
                l530Var.i();
            }
        }
        if (z) {
            Y().setVisibility(8);
        } else {
            Y().setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0(wyo wyoVar) {
        this.k = wyoVar;
        if (wyoVar != 0 && (wyoVar instanceof c63)) {
            ((c63) wyoVar).a(this);
        }
        ((HackyViewPager) this.i.c).setAdapter(this.k);
        HackyViewPager hackyViewPager = (HackyViewPager) this.i.c;
        b63 b63Var = new b63(this);
        ArrayList arrayList = hackyViewPager.R;
        if (arrayList == null) {
            arrayList = new ArrayList();
            hackyViewPager.R = arrayList;
        }
        arrayList.add(b63Var);
        if (this.j == -2 || ((HackyViewPager) this.i.c).getChildCount() <= 0) {
            return;
        }
        ((HackyViewPager) this.i.c).setCurrentItem(this.j);
        this.j = -2;
    }

    public void e0() {
        int iD = this.k.d();
        if (iD > 0) {
            Y().setTitle(String.format("%d/%d", Integer.valueOf(((HackyViewPager) this.i.c).getCurrentItem() + 1), Integer.valueOf(iD)));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.h = getActivity().getWindow().getDecorView();
        this.f = AnimationUtils.loadAnimation(getActivity(), R.anim.slide_up_out);
        this.g = AnimationUtils.loadAnimation(getActivity(), R.anim.slide_down_in);
        this.j = bundle != null ? bundle.getInt("KEY_PHOTO_PAGER_POSITION", -2) : -2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        q activity = getActivity();
        if (activity != null) {
            try {
                activity.setResult(i2);
            } catch (Exception e) {
                y.b("BaseFragment", "Unable to accept", e);
            }
        }
        b0();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_photo_detail, viewGroup, false);
        HackyViewPager hackyViewPager = (HackyViewPager) h7z.a(viewInflate, R.id.photo_detail_pager);
        if (hackyViewPager == null) {
            k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.photo_detail_pager)));
            return null;
        }
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        this.i = new ei(linearLayout, hackyViewPager, (byte) 3);
        return linearLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.i = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ei eiVar = this.i;
        if (eiVar != null) {
            int currentItem = ((HackyViewPager) eiVar.c).getCurrentItem();
            this.j = currentItem;
            bundle.putInt("KEY_PHOTO_PAGER_POSITION", currentItem);
        }
    }

    public void a0(int i) {
    }
}
