package androidx.preference;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;
import defpackage.a0r;
import defpackage.avr;
import defpackage.k530;
import defpackage.ox;
import defpackage.qzq;
import defpackage.szq;
import defpackage.vd;
import defpackage.zzq;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PreferenceFragmentCompat extends Fragment {
    public zzq c;
    public RecyclerView d;
    public boolean e;
    public boolean f;
    public final qzq b = new qzq(this);
    public int g = R.layout.preference_list_fragment;
    public final ox h = new ox(this, Looper.getMainLooper(), 3);
    public final vd i = new vd(this, 18);

    public final Preference T(String str) {
        PreferenceScreen preferenceScreen;
        zzq zzqVar = this.c;
        if (zzqVar == null || (preferenceScreen = (PreferenceScreen) zzqVar.g) == null) {
            return null;
        }
        return preferenceScreen.z(str);
    }

    public abstract void U(String str);

    public void V(PreferenceScreen preferenceScreen) {
        zzq zzqVar = this.c;
        PreferenceScreen preferenceScreen2 = (PreferenceScreen) zzqVar.g;
        if (preferenceScreen != preferenceScreen2) {
            if (preferenceScreen2 != null) {
                preferenceScreen2.n();
            }
            zzqVar.g = preferenceScreen;
            this.e = true;
            if (this.f) {
                ox oxVar = this.h;
                if (oxVar.hasMessages(1)) {
                    return;
                }
                oxVar.obtainMessage(1).sendToTarget();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TypedValue typedValue = new TypedValue();
        requireContext().getTheme().resolveAttribute(R.attr.preferenceTheme, typedValue, true);
        int i = typedValue.resourceId;
        if (i == 0) {
            i = R.style.PreferenceThemeOverlay;
        }
        requireContext().getTheme().applyStyle(i, false);
        zzq zzqVar = new zzq(requireContext());
        this.c = zzqVar;
        zzqVar.j = this;
        U(getArguments() != null ? getArguments().getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT") : null);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView;
        TypedArray typedArrayObtainStyledAttributes = requireContext().obtainStyledAttributes(null, avr.h, R.attr.preferenceFragmentCompatStyle, 0);
        this.g = typedArrayObtainStyledAttributes.getResourceId(0, this.g);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(3, true);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(requireContext());
        View viewInflate = layoutInflaterCloneInContext.inflate(this.g, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(android.R.id.list_container);
        if (!(viewFindViewById instanceof ViewGroup)) {
            k530.f("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        if (!requireContext().getPackageManager().hasSystemFeature("android.hardware.type.automotive") || (recyclerView = (RecyclerView) viewGroup2.findViewById(R.id.recycler_view)) == null) {
            recyclerView = (RecyclerView) layoutInflaterCloneInContext.inflate(R.layout.preference_recyclerview, viewGroup2, false);
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            recyclerView.setAccessibilityDelegateCompat(new a0r(recyclerView));
        }
        this.d = recyclerView;
        qzq qzqVar = this.b;
        recyclerView.i(qzqVar);
        if (drawable != null) {
            qzqVar.getClass();
            qzqVar.b = drawable.getIntrinsicHeight();
        } else {
            qzqVar.b = 0;
        }
        qzqVar.a = drawable;
        PreferenceFragmentCompat preferenceFragmentCompat = qzqVar.d;
        preferenceFragmentCompat.d.S();
        if (dimensionPixelSize != -1) {
            qzqVar.b = dimensionPixelSize;
            preferenceFragmentCompat.d.S();
        }
        qzqVar.c = z;
        if (this.d.getParent() == null) {
            viewGroup2.addView(this.d);
        }
        this.h.post(this.i);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        vd vdVar = this.i;
        ox oxVar = this.h;
        oxVar.removeCallbacks(vdVar);
        oxVar.removeMessages(1);
        if (this.e) {
            this.d.setAdapter(null);
            PreferenceScreen preferenceScreen = (PreferenceScreen) this.c.g;
            if (preferenceScreen != null) {
                preferenceScreen.n();
            }
        }
        this.d = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PreferenceScreen preferenceScreen = (PreferenceScreen) this.c.g;
        if (preferenceScreen != null) {
            Bundle bundle2 = new Bundle();
            preferenceScreen.c(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        zzq zzqVar = this.c;
        zzqVar.h = this;
        zzqVar.i = this;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        zzq zzqVar = this.c;
        zzqVar.h = null;
        zzqVar.i = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        PreferenceScreen preferenceScreen;
        Bundle bundle2;
        PreferenceScreen preferenceScreen2;
        super.onViewCreated(view, bundle);
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (preferenceScreen2 = (PreferenceScreen) this.c.g) != null) {
            preferenceScreen2.b(bundle2);
        }
        if (this.e && (preferenceScreen = (PreferenceScreen) this.c.g) != null) {
            this.d.setAdapter(new szq(preferenceScreen));
            preferenceScreen.j();
        }
        this.f = true;
    }
}
