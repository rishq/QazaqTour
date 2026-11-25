package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class szq extends c {
    public final PreferenceGroup b;
    public ArrayList c;
    public ArrayList d;
    public final ArrayList e;
    public final vd g = new vd(this, 19);
    public final Handler f = new Handler(Looper.getMainLooper());

    public szq(PreferenceGroup preferenceGroup) {
        this.b = preferenceGroup;
        preferenceGroup.H = this;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        if (preferenceGroup instanceof PreferenceScreen) {
            setHasStableIds(((PreferenceScreen) preferenceGroup).U);
        } else {
            setHasStableIds(true);
        }
        k();
    }

    public final ArrayList a(PreferenceGroup preferenceGroup) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Preference> arrayList2 = new ArrayList();
        int size = preferenceGroup.P.size();
        boolean z = false;
        int i = 0;
        int i2 = 0;
        while (true) {
            CharSequence string = null;
            if (i >= size) {
                int i3 = preferenceGroup.T;
                if (i3 != Integer.MAX_VALUE && i2 > i3) {
                    Context context = preferenceGroup.b;
                    long j = preferenceGroup.d;
                    y2b y2bVar = new y2b(context, null);
                    y2bVar.F = R.layout.expand_button;
                    Context context2 = y2bVar.b;
                    Drawable drawableQ = cn1.Q(context2, R.drawable.ic_arrow_down_24dp);
                    if (y2bVar.l != drawableQ) {
                        y2bVar.l = drawableQ;
                        y2bVar.k = 0;
                        y2bVar.h();
                    }
                    y2bVar.k = R.drawable.ic_arrow_down_24dp;
                    String string2 = context2.getString(R.string.expand_button_title);
                    if (!TextUtils.equals(string2, y2bVar.i)) {
                        y2bVar.i = string2;
                        y2bVar.h();
                    }
                    if (999 != y2bVar.h) {
                        y2bVar.h = 999;
                        szq szqVar = y2bVar.H;
                        if (szqVar != null) {
                            Handler handler = szqVar.f;
                            vd vdVar = szqVar.g;
                            handler.removeCallbacks(vdVar);
                            handler.post(vdVar);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Preference preference : arrayList2) {
                        CharSequence charSequence = preference.i;
                        boolean z2 = preference instanceof PreferenceGroup;
                        if (z2 && !TextUtils.isEmpty(charSequence)) {
                            arrayList3.add((PreferenceGroup) preference);
                        }
                        if (arrayList3.contains(preference.J)) {
                            if (z2) {
                                arrayList3.add((PreferenceGroup) preference);
                            }
                        } else if (!TextUtils.isEmpty(charSequence)) {
                            string = string == null ? charSequence : context2.getString(R.string.summary_collapsed_preference_list, string, charSequence);
                        }
                    }
                    y2bVar.v(string);
                    y2bVar.O = j + 1000000;
                    y2bVar.g = new phm(this, preferenceGroup, z, (byte) 8);
                    arrayList.add(y2bVar);
                }
                return arrayList;
            }
            Preference preferenceA = preferenceGroup.A(i);
            if (preferenceA.x) {
                int i4 = preferenceGroup.T;
                if (i4 == Integer.MAX_VALUE || i2 < i4) {
                    arrayList.add(preferenceA);
                } else {
                    arrayList2.add(preferenceA);
                }
                if (preferenceA instanceof PreferenceGroup) {
                    PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceA;
                    if (preferenceGroup2 instanceof PreferenceScreen) {
                        continue;
                    } else {
                        if (preferenceGroup.T != Integer.MAX_VALUE && preferenceGroup2.T != Integer.MAX_VALUE) {
                            k530.f("Nesting an expandable group inside of another expandable group is not supported!");
                            return null;
                        }
                        for (Preference preference2 : a(preferenceGroup2)) {
                            int i5 = preferenceGroup.T;
                            if (i5 == Integer.MAX_VALUE || i2 < i5) {
                                arrayList.add(preference2);
                            } else {
                                arrayList2.add(preference2);
                            }
                            i2++;
                        }
                    }
                } else {
                    i2++;
                }
            }
            i++;
        }
    }

    public final void g(ArrayList arrayList, PreferenceGroup preferenceGroup) {
        synchronized (preferenceGroup) {
            Collections.sort(preferenceGroup.P);
        }
        int size = preferenceGroup.P.size();
        for (int i = 0; i < size; i++) {
            Preference preferenceA = preferenceGroup.A(i);
            arrayList.add(preferenceA);
            rzq rzqVar = new rzq(preferenceA);
            if (!this.e.contains(rzqVar)) {
                this.e.add(rzqVar);
            }
            if (preferenceA instanceof PreferenceGroup) {
                PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceA;
                if (!(preferenceGroup2 instanceof PreferenceScreen)) {
                    g(arrayList, preferenceGroup2);
                }
            }
            preferenceA.H = this;
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.d.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final long getItemId(int i) {
        if (hasStableIds()) {
            return i(i).d();
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemViewType(int i) {
        rzq rzqVar = new rzq(i(i));
        ArrayList arrayList = this.e;
        int iIndexOf = arrayList.indexOf(rzqVar);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        int size = arrayList.size();
        arrayList.add(rzqVar);
        return size;
    }

    public final Preference i(int i) {
        if (i < 0 || i >= this.d.size()) {
            return null;
        }
        return (Preference) this.d.get(i);
    }

    public final void k() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((Preference) it.next()).H = null;
        }
        ArrayList arrayList = new ArrayList(this.c.size());
        this.c = arrayList;
        PreferenceGroup preferenceGroup = this.b;
        g(arrayList, preferenceGroup);
        this.d = a(preferenceGroup);
        notifyDataSetChanged();
        Iterator it2 = this.c.iterator();
        while (it2.hasNext()) {
            ((Preference) it2.next()).getClass();
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i) {
        b0r b0rVar = (b0r) hVar;
        Preference preferenceI = i(i);
        ColorStateList colorStateList = b0rVar.b;
        Drawable background = b0rVar.itemView.getBackground();
        Drawable drawable = b0rVar.a;
        if (background != drawable) {
            View view = b0rVar.itemView;
            WeakHashMap weakHashMap = tj20.a;
            view.setBackground(drawable);
        }
        TextView textView = (TextView) b0rVar.a(android.R.id.title);
        if (textView != null && colorStateList != null && !textView.getTextColors().equals(colorStateList)) {
            textView.setTextColor(colorStateList);
        }
        preferenceI.l(b0rVar);
    }

    @Override // androidx.recyclerview.widget.c
    public final h onCreateViewHolder(ViewGroup viewGroup, int i) {
        rzq rzqVar = (rzq) this.e.get(i);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        TypedArray typedArrayObtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes((AttributeSet) null, avr.a);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        if (drawable == null) {
            drawable = cn1.Q(viewGroup.getContext(), android.R.drawable.list_selector_background);
        }
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = layoutInflaterFrom.inflate(rzqVar.a, viewGroup, false);
        if (viewInflate.getBackground() == null) {
            WeakHashMap weakHashMap = tj20.a;
            viewInflate.setBackground(drawable);
        }
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(android.R.id.widget_frame);
        if (viewGroup2 != null) {
            int i2 = rzqVar.b;
            if (i2 != 0) {
                layoutInflaterFrom.inflate(i2, viewGroup2);
            } else {
                viewGroup2.setVisibility(8);
            }
        }
        return new b0r(viewInflate);
    }
}
