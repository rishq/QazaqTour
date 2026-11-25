package defpackage;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mww {
    public static final kww Companion;
    public static final mww GONE;
    public static final mww INVISIBLE;
    public static final mww REMOVED;
    public static final mww VISIBLE;
    public static final /* synthetic */ mww[] b;

    static {
        mww mwwVar = new mww("REMOVED", 0);
        REMOVED = mwwVar;
        mww mwwVar2 = new mww("VISIBLE", 1);
        VISIBLE = mwwVar2;
        mww mwwVar3 = new mww("GONE", 2);
        GONE = mwwVar3;
        mww mwwVar4 = new mww("INVISIBLE", 3);
        INVISIBLE = mwwVar4;
        b = new mww[]{mwwVar, mwwVar2, mwwVar3, mwwVar4};
        Companion = new kww();
    }

    public static final mww from(int i) {
        Companion.getClass();
        return kww.b(i);
    }

    public static mww valueOf(String str) {
        return (mww) Enum.valueOf(mww.class, str);
    }

    public static mww[] values() {
        return (mww[]) b.clone();
    }

    public final void applyState(View view, ViewGroup viewGroup) {
        view.getClass();
        viewGroup.getClass();
        if (y.P(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Calling apply state");
        }
        int i = lww.a[ordinal()];
        if (i == 1) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                if (y.P(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup2);
                }
                viewGroup2.removeView(view);
                return;
            }
            return;
        }
        if (i == 2) {
            if (y.P(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            ViewParent parent2 = view.getParent();
            if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                if (y.P(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Adding view " + view + " to Container " + viewGroup);
                }
                viewGroup.addView(view);
            }
            view.setVisibility(0);
            return;
        }
        if (i == 3) {
            if (y.P(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
            }
            view.setVisibility(8);
            return;
        }
        if (i != 4) {
            return;
        }
        if (y.P(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
        }
        view.setVisibility(4);
    }
}
