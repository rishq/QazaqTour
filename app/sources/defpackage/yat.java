package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.util.TypedValue;
import com.qazaqtour.qazaqtour.R;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yat {
    public static yat g;
    public WeakHashMap a;
    public final WeakHashMap b = new WeakHashMap(0);
    public TypedValue c;
    public boolean d;
    public xh e;
    public static final PorterDuff.Mode f = PorterDuff.Mode.SRC_IN;
    public static final xat h = new xat(6);

    public static synchronized yat c() {
        yat yatVar;
        yatVar = g;
        if (yatVar == null) {
            yatVar = new yat();
            g = yatVar;
        }
        return yatVar;
    }

    public static synchronized PorterDuffColorFilter f(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        xat xatVar = h;
        xatVar.getClass();
        int i2 = (31 + i) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) xatVar.c(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        }
        return porterDuffColorFilter;
    }

    public static void i(Drawable drawable, b51 b51Var, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z = b51Var.b;
        if (!z && !b51Var.a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterF = null;
        ColorStateList colorStateList = z ? (ColorStateList) b51Var.c : null;
        PorterDuff.Mode mode = b51Var.a ? (PorterDuff.Mode) b51Var.d : f;
        if (colorStateList != null && mode != null) {
            porterDuffColorFilterF = f(colorStateList.getColorForState(iArr, 0), mode);
        }
        drawable.setColorFilter(porterDuffColorFilterF);
    }

    public final void a(Context context, int i, ColorStateList colorStateList) {
        WeakHashMap weakHashMap = this.a;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            this.a = weakHashMap;
        }
        yvw yvwVar = (yvw) weakHashMap.get(context);
        if (yvwVar == null) {
            yvwVar = new yvw(0);
            this.a.put(context, yvwVar);
        }
        int i2 = yvwVar.e;
        if (i2 != 0 && i <= yvwVar.c[i2 - 1]) {
            yvwVar.c(i, colorStateList);
            return;
        }
        if (yvwVar.b && i2 >= yvwVar.c.length) {
            ut3.q0(yvwVar);
        }
        int i3 = yvwVar.e;
        if (i3 >= yvwVar.c.length) {
            int i4 = (i3 + 1) * 4;
            for (int i5 = 4; i5 < 32; i5++) {
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
            }
            int i7 = i4 / 4;
            yvwVar.c = Arrays.copyOf(yvwVar.c, i7);
            yvwVar.d = Arrays.copyOf(yvwVar.d, i7);
        }
        yvwVar.c[i3] = i;
        yvwVar.d[i3] = colorStateList;
        yvwVar.e = i3 + 1;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    public final Drawable b(int i, Context context) {
        WeakReference weakReference;
        Drawable drawableNewDrawable;
        LayerDrawable layerDrawableY;
        TypedValue typedValue = this.c;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.c = typedValue;
        }
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            qjj qjjVar = (qjj) this.b.get(context);
            if (qjjVar != null && (weakReference = (WeakReference) qjjVar.c(j)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    qjjVar.h(j);
                }
            }
            drawableNewDrawable = null;
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        if (this.e == null) {
            layerDrawableY = null;
        } else if (i == R.drawable.abc_cab_background_top_material) {
            layerDrawableY = new LayerDrawable(new Drawable[]{d(context, R.drawable.abc_cab_background_internal_bg), d(context, 2131230836)});
        } else if (i == R.drawable.abc_ratingbar_material) {
            layerDrawableY = xh.y(this, context, R.dimen.abc_star_big);
        } else if (i == R.drawable.abc_ratingbar_indicator_material) {
            layerDrawableY = xh.y(this, context, R.dimen.abc_star_medium);
        } else if (i == R.drawable.abc_ratingbar_small_material) {
            layerDrawableY = xh.y(this, context, R.dimen.abc_star_small);
        } else {
            layerDrawableY = null;
        }
        if (layerDrawableY == null) {
            return layerDrawableY;
        }
        layerDrawableY.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableY.getConstantState();
                if (constantState2 == null) {
                    return layerDrawableY;
                }
                qjj qjjVar2 = (qjj) this.b.get(context);
                if (qjjVar2 == null) {
                    qjjVar2 = new qjj((Object) null);
                    this.b.put(context, qjjVar2);
                }
                qjjVar2.g(j, new WeakReference(constantState2));
                return layerDrawableY;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized Drawable d(Context context, int i) {
        return e(context, i, false);
    }

    public final synchronized Drawable e(Context context, int i, boolean z) {
        Drawable drawableB;
        try {
            if (!this.d) {
                this.d = true;
                Drawable drawableD = d(context, R.drawable.abc_vector_test);
                if (drawableD == null || !"android.graphics.drawable.VectorDrawable".equals(drawableD.getClass().getName())) {
                    this.d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableB = b(i, context);
            if (drawableB == null) {
                drawableB = context.getDrawable(i);
            }
            if (drawableB != null) {
                drawableB = h(context, i, z, drawableB);
            }
            if (drawableB != null) {
                ps9.a(drawableB);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableB;
    }

    public final synchronized ColorStateList g(int i, Context context) {
        ColorStateList colorStateList;
        yvw yvwVar;
        WeakHashMap weakHashMap = this.a;
        ColorStateList colorStateListZ = null;
        colorStateList = (weakHashMap == null || (yvwVar = (yvw) weakHashMap.get(context)) == null) ? null : (ColorStateList) ut3.h0(yvwVar, i);
        if (colorStateList == null) {
            xh xhVar = this.e;
            if (xhVar != null) {
                colorStateListZ = xhVar.z(i, context);
            }
            if (colorStateListZ != null) {
                a(context, i, colorStateListZ);
            }
            colorStateList = colorStateListZ;
        }
        return colorStateList;
    }

    public final Drawable h(Context context, int i, boolean z, Drawable drawable) {
        boolean z2;
        int iRound;
        ColorStateList colorStateListG = g(i, context);
        PorterDuff.Mode mode = null;
        if (colorStateListG != null) {
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setTintList(colorStateListG);
            if (this.e != null && i == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                drawableMutate.setTintMode(mode);
            }
            return drawableMutate;
        }
        xh xhVar = this.e;
        int i2 = R.attr.colorControlNormal;
        if (xhVar != null) {
            if (i == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = wpy.c(R.attr.colorControlNormal, context);
                PorterDuff.Mode mode2 = ll1.b;
                xh.H(drawableFindDrawableByLayerId, iC, mode2);
                xh.H(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), wpy.c(R.attr.colorControlNormal, context), mode2);
                xh.H(layerDrawable.findDrawableByLayerId(android.R.id.progress), wpy.c(R.attr.colorControlActivated, context), mode2);
                return drawable;
            }
            if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = wpy.b(R.attr.colorControlNormal, context);
                PorterDuff.Mode mode3 = ll1.b;
                xh.H(drawableFindDrawableByLayerId2, iB, mode3);
                xh.H(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), wpy.c(R.attr.colorControlActivated, context), mode3);
                xh.H(layerDrawable2.findDrawableByLayerId(android.R.id.progress), wpy.c(R.attr.colorControlActivated, context), mode3);
                return drawable;
            }
        }
        xh xhVar2 = this.e;
        boolean z3 = false;
        if (xhVar2 != null) {
            PorterDuff.Mode mode4 = ll1.b;
            if (xh.j(i, (int[]) xhVar2.c)) {
                z2 = true;
                iRound = -1;
            } else {
                if (xh.j(i, (int[]) xhVar2.e)) {
                    i2 = R.attr.colorControlActivated;
                } else {
                    boolean zJ = xh.j(i, (int[]) xhVar2.f);
                    i2 = android.R.attr.colorBackground;
                    if (zJ) {
                        mode4 = PorterDuff.Mode.MULTIPLY;
                    } else if (i == 2131230856) {
                        iRound = Math.round(40.8f);
                        i2 = android.R.attr.colorForeground;
                        z2 = true;
                    } else {
                        if (i != R.drawable.abc_dialog_material_background) {
                            z2 = false;
                            i2 = 0;
                        }
                        iRound = -1;
                    }
                }
                z2 = true;
                iRound = -1;
            }
            if (z2) {
                Drawable drawableMutate2 = drawable.mutate();
                drawableMutate2.setColorFilter(ll1.c(wpy.c(i2, context), mode4));
                if (iRound != -1) {
                    drawableMutate2.setAlpha(iRound);
                }
                z3 = true;
            }
        }
        if (z3 || !z) {
            return drawable;
        }
        return null;
    }
}
