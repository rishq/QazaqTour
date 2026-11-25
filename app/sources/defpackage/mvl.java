package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import com.alltrails.alltrails.R;
import com.google.android.material.internal.NavigationMenuItemView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mvl extends c {
    public final ArrayList b = new ArrayList();
    public ozk c;
    public boolean d;
    public final /* synthetic */ uvl e;

    public mvl(uvl uvlVar) {
        this.e = uvlVar;
        a();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a() {
        boolean z;
        if (this.d) {
            return;
        }
        this.d = true;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(new nvl());
        uvl uvlVar = this.e;
        int size = uvlVar.d.n().size();
        boolean z2 = false;
        int i = -1;
        int i2 = 0;
        boolean z3 = false;
        int size2 = 0;
        while (i2 < size) {
            ozk ozkVar = (ozk) uvlVar.d.n().get(i2);
            if (ozkVar.isChecked()) {
                g(ozkVar);
            }
            if (ozkVar.isCheckable()) {
                ozkVar.f(z2);
            }
            if (ozkVar.hasSubMenu()) {
                sgx sgxVar = ozkVar.o;
                if (sgxVar.hasVisibleItems()) {
                    if (i2 != 0) {
                        arrayList.add(new pvl(uvlVar.z, z2 ? 1 : 0));
                    }
                    arrayList.add(new qvl(ozkVar));
                    int size3 = sgxVar.f.size();
                    int i3 = z2 ? 1 : 0;
                    int i4 = i3;
                    while (i3 < size3) {
                        ozk ozkVar2 = (ozk) sgxVar.getItem(i3);
                        if (ozkVar2.isVisible()) {
                            if (i4 == 0 && ozkVar2.getIcon() != null) {
                                i4 = 1;
                            }
                            if (ozkVar2.isCheckable()) {
                                ozkVar2.f(z2);
                            }
                            if (ozkVar.isChecked()) {
                                g(ozkVar);
                            }
                            arrayList.add(new qvl(ozkVar2));
                        }
                        i3++;
                        z2 = false;
                    }
                    if (i4 != 0) {
                        int size4 = arrayList.size();
                        for (int size5 = arrayList.size(); size5 < size4; size5++) {
                            ((qvl) arrayList.get(size5)).b = true;
                        }
                    }
                }
                z = true;
            } else {
                int i5 = ozkVar.b;
                if (i5 != i) {
                    size2 = arrayList.size();
                    z3 = ozkVar.getIcon() != null;
                    if (i2 != 0) {
                        size2++;
                        int i6 = uvlVar.z;
                        arrayList.add(new pvl(i6, i6));
                    }
                } else {
                    if (!z3 && ozkVar.getIcon() != null) {
                        int size6 = arrayList.size();
                        for (int i7 = size2; i7 < size6; i7++) {
                            ((qvl) arrayList.get(i7)).b = true;
                        }
                        z = true;
                        z3 = true;
                    }
                    qvl qvlVar = new qvl(ozkVar);
                    qvlVar.b = z3;
                    arrayList.add(qvlVar);
                    i = i5;
                }
                z = true;
                qvl qvlVar2 = new qvl(ozkVar);
                qvlVar2.b = z3;
                arrayList.add(qvlVar2);
                i = i5;
            }
            i2++;
            z2 = false;
        }
        this.d = z2 ? 1 : 0;
    }

    public final void g(ozk ozkVar) {
        if (this.c == ozkVar || !ozkVar.isCheckable()) {
            return;
        }
        ozk ozkVar2 = this.c;
        if (ozkVar2 != null) {
            ozkVar2.setChecked(false);
        }
        this.c = ozkVar;
        ozkVar.setChecked(true);
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemViewType(int i) {
        ovl ovlVar = (ovl) this.b.get(i);
        if (ovlVar instanceof pvl) {
            return 2;
        }
        if (ovlVar instanceof nvl) {
            return 3;
        }
        if (ovlVar instanceof qvl) {
            return ((qvl) ovlVar).a.hasSubMenu() ? 1 : 0;
        }
        k530.m("Unknown item type.");
        return 0;
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i) {
        tvl tvlVar = (tvl) hVar;
        int itemViewType = getItemViewType(i);
        ArrayList arrayList = this.b;
        uvl uvlVar = this.e;
        if (itemViewType != 0) {
            if (itemViewType != 1) {
                if (itemViewType != 2) {
                    return;
                }
                pvl pvlVar = (pvl) arrayList.get(i);
                tvlVar.itemView.setPadding(uvlVar.s, pvlVar.a, uvlVar.t, pvlVar.b);
                return;
            }
            TextView textView = (TextView) tvlVar.itemView;
            textView.setText(((qvl) arrayList.get(i)).a.e);
            int i2 = uvlVar.h;
            if (i2 != 0) {
                textView.setTextAppearance(i2);
            }
            textView.setPadding(uvlVar.u, textView.getPaddingTop(), 0, textView.getPaddingBottom());
            ColorStateList colorStateList = uvlVar.i;
            if (colorStateList != null) {
                textView.setTextColor(colorStateList);
                return;
            }
            return;
        }
        NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) tvlVar.itemView;
        navigationMenuItemView.setIconTintList(uvlVar.l);
        int i3 = uvlVar.j;
        if (i3 != 0) {
            navigationMenuItemView.setTextAppearance(i3);
        }
        ColorStateList colorStateList2 = uvlVar.k;
        if (colorStateList2 != null) {
            navigationMenuItemView.setTextColor(colorStateList2);
        }
        Drawable drawable = uvlVar.m;
        Drawable drawableNewDrawable = drawable != null ? drawable.getConstantState().newDrawable() : null;
        WeakHashMap weakHashMap = tj20.a;
        navigationMenuItemView.setBackground(drawableNewDrawable);
        RippleDrawable rippleDrawable = uvlVar.n;
        if (rippleDrawable != null) {
            navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
        }
        qvl qvlVar = (qvl) arrayList.get(i);
        navigationMenuItemView.setNeedsEmptyIcon(qvlVar.b);
        int i4 = uvlVar.o;
        int i5 = uvlVar.p;
        navigationMenuItemView.setPadding(i4, i5, i4, i5);
        navigationMenuItemView.setIconPadding(uvlVar.q);
        if (uvlVar.v) {
            navigationMenuItemView.setIconSize(uvlVar.r);
        }
        navigationMenuItemView.setMaxLines(uvlVar.x);
        navigationMenuItemView.b(qvlVar.a);
    }

    @Override // androidx.recyclerview.widget.c
    public final h onCreateViewHolder(ViewGroup viewGroup, int i) {
        uvl uvlVar = this.e;
        if (i == 0) {
            LayoutInflater layoutInflater = uvlVar.g;
            zb zbVar = uvlVar.B;
            svl svlVar = new svl(layoutInflater.inflate(R.layout.design_navigation_item, viewGroup, false));
            svlVar.itemView.setOnClickListener(zbVar);
            return svlVar;
        }
        if (i == 1) {
            return new lvl(uvlVar.g.inflate(R.layout.design_navigation_item_subheader, viewGroup, false));
        }
        if (i == 2) {
            return new lvl(uvlVar.g.inflate(R.layout.design_navigation_item_separator, viewGroup, false));
        }
        if (i != 3) {
            return null;
        }
        return new lvl(uvlVar.c);
    }

    @Override // androidx.recyclerview.widget.c
    public final void onViewRecycled(h hVar) {
        tvl tvlVar = (tvl) hVar;
        if (tvlVar instanceof svl) {
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) tvlVar.itemView;
            FrameLayout frameLayout = navigationMenuItemView.A;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            navigationMenuItemView.z.setCompoundDrawables(null, null, null, null);
        }
    }
}
