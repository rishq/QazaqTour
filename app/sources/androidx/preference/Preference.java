package androidx.preference;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.r;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import defpackage.avr;
import defpackage.azq;
import defpackage.b0r;
import defpackage.bzq;
import defpackage.cjd;
import defpackage.cn1;
import defpackage.czq;
import defpackage.dzq;
import defpackage.k530;
import defpackage.koy;
import defpackage.szq;
import defpackage.tj20;
import defpackage.u;
import defpackage.vd;
import defpackage.zb;
import defpackage.zzq;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class Preference implements Comparable<Preference> {
    public final boolean A;
    public final boolean B;
    public boolean C;
    public final boolean D;
    public final boolean E;
    public int F;
    public final int G;
    public szq H;
    public ArrayList I;
    public PreferenceGroup J;
    public boolean K;
    public czq L;
    public dzq M;
    public final zb N;
    public final Context b;
    public zzq c;
    public long d;
    public boolean e;
    public azq f;
    public bzq g;
    public int h;
    public CharSequence i;
    public CharSequence j;
    public int k;
    public Drawable l;
    public final String m;
    public Intent n;
    public final String o;
    public Bundle p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final String t;
    public final Object u;
    public boolean v;
    public boolean w;
    public boolean x;
    public final boolean y;
    public final boolean z;

    public Preference(Context context, AttributeSet attributeSet, int i) {
        this.h = Integer.MAX_VALUE;
        this.q = true;
        this.r = true;
        this.s = true;
        this.v = true;
        this.w = true;
        this.x = true;
        this.y = true;
        this.z = true;
        this.B = true;
        this.E = true;
        this.F = R.layout.preference;
        this.N = new zb(this, (byte) 11);
        this.b = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, avr.g, i, 0);
        this.k = typedArrayObtainStyledAttributes.getResourceId(23, typedArrayObtainStyledAttributes.getResourceId(0, 0));
        String string = typedArrayObtainStyledAttributes.getString(26);
        this.m = string == null ? typedArrayObtainStyledAttributes.getString(6) : string;
        CharSequence text = typedArrayObtainStyledAttributes.getText(34);
        this.i = text == null ? typedArrayObtainStyledAttributes.getText(4) : text;
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(33);
        this.j = text2 == null ? typedArrayObtainStyledAttributes.getText(7) : text2;
        this.h = typedArrayObtainStyledAttributes.getInt(28, typedArrayObtainStyledAttributes.getInt(8, Integer.MAX_VALUE));
        String string2 = typedArrayObtainStyledAttributes.getString(22);
        this.o = string2 == null ? typedArrayObtainStyledAttributes.getString(13) : string2;
        this.F = typedArrayObtainStyledAttributes.getResourceId(27, typedArrayObtainStyledAttributes.getResourceId(3, R.layout.preference));
        this.G = typedArrayObtainStyledAttributes.getResourceId(35, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        this.q = typedArrayObtainStyledAttributes.getBoolean(21, typedArrayObtainStyledAttributes.getBoolean(2, true));
        boolean z = typedArrayObtainStyledAttributes.getBoolean(30, typedArrayObtainStyledAttributes.getBoolean(5, true));
        this.r = z;
        this.s = typedArrayObtainStyledAttributes.getBoolean(29, typedArrayObtainStyledAttributes.getBoolean(1, true));
        String string3 = typedArrayObtainStyledAttributes.getString(19);
        this.t = string3 == null ? typedArrayObtainStyledAttributes.getString(10) : string3;
        this.y = typedArrayObtainStyledAttributes.getBoolean(16, typedArrayObtainStyledAttributes.getBoolean(16, z));
        this.z = typedArrayObtainStyledAttributes.getBoolean(17, typedArrayObtainStyledAttributes.getBoolean(17, z));
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            this.u = o(18, typedArrayObtainStyledAttributes);
        } else if (typedArrayObtainStyledAttributes.hasValue(11)) {
            this.u = o(11, typedArrayObtainStyledAttributes);
        }
        this.E = typedArrayObtainStyledAttributes.getBoolean(31, typedArrayObtainStyledAttributes.getBoolean(12, true));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(32);
        this.A = zHasValue;
        if (zHasValue) {
            this.B = typedArrayObtainStyledAttributes.getBoolean(32, typedArrayObtainStyledAttributes.getBoolean(14, true));
        }
        this.C = typedArrayObtainStyledAttributes.getBoolean(24, typedArrayObtainStyledAttributes.getBoolean(15, false));
        this.x = typedArrayObtainStyledAttributes.getBoolean(25, typedArrayObtainStyledAttributes.getBoolean(25, true));
        this.D = typedArrayObtainStyledAttributes.getBoolean(20, typedArrayObtainStyledAttributes.getBoolean(20, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void u(View view, boolean z) {
        view.setEnabled(z);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                u(viewGroup.getChildAt(childCount), z);
            }
        }
    }

    public final boolean a(Serializable serializable) {
        azq azqVar = this.f;
        if (azqVar == null) {
            return true;
        }
        azqVar.a(this, serializable);
        return true;
    }

    public void b(Bundle bundle) {
        Parcelable parcelable;
        String str = this.m;
        if (TextUtils.isEmpty(str) || (parcelable = bundle.getParcelable(str)) == null) {
            return;
        }
        this.K = false;
        p(parcelable);
        if (this.K) {
            return;
        }
        k530.f("Derived class did not call super.onRestoreInstanceState()");
    }

    public void c(Bundle bundle) {
        String str = this.m;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.K = false;
        Parcelable parcelableQ = q();
        if (!this.K) {
            k530.f("Derived class did not call super.onSaveInstanceState()");
        } else if (parcelableQ != null) {
            bundle.putParcelable(str, parcelableQ);
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Preference preference) {
        Preference preference2 = preference;
        int i = this.h;
        int i2 = preference2.h;
        if (i != i2) {
            return i - i2;
        }
        CharSequence charSequence = this.i;
        CharSequence charSequence2 = preference2.i;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference2.i.toString());
    }

    public long d() {
        return this.d;
    }

    public final String e(String str) {
        return !y() ? str : this.c.b().getString(this.m, str);
    }

    public CharSequence f() {
        dzq dzqVar = this.M;
        return dzqVar != null ? dzqVar.a(this) : this.j;
    }

    public boolean g() {
        return this.q && this.v && this.w;
    }

    public void h() {
        int iIndexOf;
        szq szqVar = this.H;
        if (szqVar == null || (iIndexOf = szqVar.d.indexOf(this)) == -1) {
            return;
        }
        szqVar.notifyItemChanged(iIndexOf, this);
    }

    public void i(boolean z) {
        ArrayList arrayList = this.I;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Preference preference = (Preference) arrayList.get(i);
            if (preference.v == z) {
                preference.v = !z;
                preference.i(preference.x());
                preference.h();
            }
        }
    }

    public void j() {
        PreferenceScreen preferenceScreen;
        String str = this.t;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        zzq zzqVar = this.c;
        Preference preferenceZ = null;
        if (zzqVar != null && (preferenceScreen = (PreferenceScreen) zzqVar.g) != null) {
            preferenceZ = preferenceScreen.z(str);
        }
        if (preferenceZ == null) {
            StringBuilder sbU = u.u("Dependency \"", str, "\" not found for preference \"");
            sbU.append(this.m);
            sbU.append("\" (title: \"");
            cjd.h(sbU, this.i, "\"");
            return;
        }
        ArrayList arrayList = preferenceZ.I;
        if (arrayList == null) {
            arrayList = new ArrayList();
            preferenceZ.I = arrayList;
        }
        arrayList.add(this);
        boolean zX = preferenceZ.x();
        if (this.v == zX) {
            this.v = !zX;
            i(x());
            h();
        }
    }

    public final void k(zzq zzqVar) {
        long j;
        this.c = zzqVar;
        if (!this.e) {
            synchronized (zzqVar) {
                j = zzqVar.c;
                zzqVar.c = 1 + j;
            }
            this.d = j;
        }
        if (y()) {
            zzq zzqVar2 = this.c;
            if ((zzqVar2 != null ? zzqVar2.b() : null).contains(this.m)) {
                r(null);
                return;
            }
        }
        Object obj = this.u;
        if (obj != null) {
            r(obj);
        }
    }

    public void l(b0r b0rVar) {
        Integer numValueOf;
        View view = b0rVar.itemView;
        view.setOnClickListener(this.N);
        view.setId(0);
        TextView textView = (TextView) b0rVar.a(android.R.id.summary);
        if (textView != null) {
            CharSequence charSequenceF = f();
            if (TextUtils.isEmpty(charSequenceF)) {
                textView.setVisibility(8);
                numValueOf = null;
            } else {
                textView.setText(charSequenceF);
                textView.setVisibility(0);
                numValueOf = Integer.valueOf(textView.getCurrentTextColor());
            }
        } else {
            numValueOf = null;
        }
        TextView textView2 = (TextView) b0rVar.a(android.R.id.title);
        boolean z = this.r;
        if (textView2 != null) {
            CharSequence charSequence = this.i;
            if (TextUtils.isEmpty(charSequence)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(charSequence);
                textView2.setVisibility(0);
                if (this.A) {
                    textView2.setSingleLine(this.B);
                }
                if (!z && g() && numValueOf != null) {
                    textView2.setTextColor(numValueOf.intValue());
                }
            }
        }
        ImageView imageView = (ImageView) b0rVar.a(android.R.id.icon);
        if (imageView != null) {
            int i = this.k;
            if (i != 0 || this.l != null) {
                Drawable drawableQ = this.l;
                if (drawableQ == null) {
                    drawableQ = cn1.Q(this.b, i);
                    this.l = drawableQ;
                }
                if (drawableQ != null) {
                    imageView.setImageDrawable(drawableQ);
                }
            }
            if (this.l != null) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(this.C ? 4 : 8);
            }
        }
        View viewA = b0rVar.a(R.id.icon_frame);
        if (viewA == null) {
            viewA = b0rVar.a(android.R.id.icon_frame);
        }
        if (viewA != null) {
            if (this.l != null) {
                viewA.setVisibility(0);
            } else {
                viewA.setVisibility(this.C ? 4 : 8);
            }
        }
        if (this.E) {
            u(view, g());
        } else {
            u(view, true);
        }
        view.setFocusable(z);
        view.setClickable(z);
        b0rVar.d = this.y;
        b0rVar.e = this.z;
        boolean z2 = this.D;
        if (z2 && this.L == null) {
            this.L = new czq(this);
        }
        view.setOnCreateContextMenuListener(z2 ? this.L : null);
        view.setLongClickable(z2);
        if (!z2 || z) {
            return;
        }
        WeakHashMap weakHashMap = tj20.a;
        view.setBackground(null);
    }

    public void n() {
        ArrayList arrayList;
        PreferenceScreen preferenceScreen;
        String str = this.t;
        if (str != null) {
            zzq zzqVar = this.c;
            Preference preferenceZ = null;
            if (zzqVar != null && (preferenceScreen = (PreferenceScreen) zzqVar.g) != null) {
                preferenceZ = preferenceScreen.z(str);
            }
            if (preferenceZ == null || (arrayList = preferenceZ.I) == null) {
                return;
            }
            arrayList.remove(this);
        }
    }

    public Object o(int i, TypedArray typedArray) {
        return null;
    }

    public void p(Parcelable parcelable) {
        this.K = true;
        if (parcelable == AbsSavedState.EMPTY_STATE || parcelable == null) {
            return;
        }
        k530.l("Wrong state class -- expecting Preference State");
    }

    public Parcelable q() {
        this.K = true;
        return AbsSavedState.EMPTY_STATE;
    }

    public void s(View view) {
        Fragment fragment;
        String str;
        if (g() && this.r) {
            m();
            bzq bzqVar = this.g;
            if (bzqVar != null) {
                bzqVar.r(this);
                return;
            }
            zzq zzqVar = this.c;
            if (zzqVar == null || (fragment = (PreferenceFragmentCompat) zzqVar.h) == null || (str = this.o) == null) {
                Intent intent = this.n;
                if (intent != null) {
                    this.b.startActivity(intent);
                    return;
                }
                return;
            }
            for (Fragment parentFragment = fragment; parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            }
            fragment.getContext();
            fragment.getActivity();
            Log.w("PreferenceFragment", "onPreferenceStartFragment is not implemented in the parent activity - attempting to use a fallback implementation. You should implement this method so that you can configure the new fragment that will be displayed, and set a transition between the fragments.");
            y parentFragmentManager = fragment.getParentFragmentManager();
            Bundle bundle = this.p;
            if (bundle == null) {
                bundle = new Bundle();
                this.p = bundle;
            }
            r rVarM = parentFragmentManager.M();
            fragment.requireActivity().getClassLoader();
            Fragment fragmentA = rVarM.a(str);
            fragmentA.setArguments(bundle);
            fragmentA.setTargetFragment(fragment, 0);
            a aVar = new a(parentFragmentManager);
            aVar.n(((View) fragment.requireView().getParent()).getId(), fragmentA, null);
            aVar.d(null);
            aVar.g();
        }
    }

    public final void t(String str) {
        if (y() && !TextUtils.equals(str, e(null))) {
            SharedPreferences.Editor editorA = this.c.a();
            editorA.putString(this.m, str);
            if (this.c.d) {
                return;
            }
            editorA.apply();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequence = this.i;
        if (!TextUtils.isEmpty(charSequence)) {
            sb.append(charSequence);
            sb.append(' ');
        }
        CharSequence charSequenceF = f();
        if (!TextUtils.isEmpty(charSequenceF)) {
            sb.append(charSequenceF);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public void v(CharSequence charSequence) {
        if (this.M != null) {
            k530.f("Preference already has a SummaryProvider set.");
        } else {
            if (TextUtils.equals(this.j, charSequence)) {
                return;
            }
            this.j = charSequence;
            h();
        }
    }

    public final void w(boolean z) {
        if (this.x != z) {
            this.x = z;
            szq szqVar = this.H;
            if (szqVar != null) {
                Handler handler = szqVar.f;
                vd vdVar = szqVar.g;
                handler.removeCallbacks(vdVar);
                handler.post(vdVar);
            }
        }
    }

    public boolean x() {
        return !g();
    }

    public final boolean y() {
        return (this.c == null || !this.s || TextUtils.isEmpty(this.m)) ? false : true;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class BaseSavedState extends AbsSavedState {
        public static final Parcelable.Creator<BaseSavedState> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public class a implements Parcelable.Creator<BaseSavedState> {
            @Override // android.os.Parcelable.Creator
            public final BaseSavedState createFromParcel(Parcel parcel) {
                return new BaseSavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final BaseSavedState[] newArray(int i) {
                return new BaseSavedState[i];
            }
        }

        public BaseSavedState() {
            super(AbsSavedState.EMPTY_STATE);
        }

        public BaseSavedState(Parcel parcel) {
            super(parcel);
        }
    }

    public void m() {
    }

    public void r(Object obj) {
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, koy.a(context, R.attr.preferenceStyle, android.R.attr.preferenceStyle));
    }
}
