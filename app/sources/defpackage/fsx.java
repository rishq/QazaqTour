package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fsx {
    public CharSequence A;
    public CharSequence B;
    public final /* synthetic */ gsx E;
    public final Menu a;
    public boolean h;
    public int i;
    public int j;
    public CharSequence k;
    public CharSequence l;
    public int m;
    public char n;
    public int o;
    public char p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public String x;
    public String y;
    public sc z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public boolean f = true;
    public boolean g = true;

    public fsx(gsx gsxVar, Menu menu) {
        this.E = gsxVar;
        this.a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.E.c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        gsx gsxVar = this.E;
        Context context = gsxVar.c;
        boolean z = false;
        menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
        int i = this.v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        if (this.y != null) {
            if (context.isRestricted()) {
                k530.f("The android:onClick attribute cannot be used within a restricted context");
                return;
            }
            Object objA = gsxVar.d;
            if (objA == null) {
                objA = gsx.a(context);
                gsxVar.d = objA;
            }
            menuItem.setOnMenuItemClickListener(new esx(objA, this.y));
        }
        if (this.r >= 2) {
            if (menuItem instanceof ozk) {
                ((ozk) menuItem).f(true);
            } else if (menuItem instanceof vzk) {
                ((vzk) menuItem).E();
            }
        }
        String str = this.x;
        if (str != null) {
            menuItem.setActionView((View) a(str, gsx.e, gsxVar.a));
            z = true;
        }
        int i2 = this.w;
        if (i2 > 0) {
            if (z) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i2);
            }
        }
        sc scVar = this.z;
        if (scVar != null) {
            if (menuItem instanceof hsx) {
                ((hsx) menuItem).a(scVar);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.A;
        boolean z2 = menuItem instanceof hsx;
        if (z2) {
            ((hsx) menuItem).setContentDescription(charSequence);
        } else {
            fti.a0(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z2) {
            ((hsx) menuItem).setTooltipText(charSequence2);
        } else {
            fti.e0(menuItem, charSequence2);
        }
        char c = this.n;
        int i3 = this.o;
        if (z2) {
            ((hsx) menuItem).setAlphabeticShortcut(c, i3);
        } else {
            fti.Y(menuItem, c, i3);
        }
        char c2 = this.p;
        int i4 = this.q;
        if (z2) {
            ((hsx) menuItem).setNumericShortcut(c2, i4);
        } else {
            fti.d0(menuItem, c2, i4);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z2) {
                ((hsx) menuItem).setIconTintMode(mode);
            } else {
                fti.c0(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z2) {
                ((hsx) menuItem).setIconTintList(colorStateList);
            } else {
                fti.b0(menuItem, colorStateList);
            }
        }
    }
}
