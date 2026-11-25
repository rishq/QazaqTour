package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliButtonElevatedMedium;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cuj implements dj20 {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final FloatingActionButton c;
    public final FloatingActionButton d;
    public final TextView e;
    public final FloatingActionButton f;
    public final FloatingActionButton g;
    public final FloatingActionButton h;
    public final DenaliButtonElevatedMedium i;
    public final View j;

    public cuj(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FloatingActionButton floatingActionButton, FloatingActionButton floatingActionButton2, TextView textView, FloatingActionButton floatingActionButton3, FloatingActionButton floatingActionButton4, FloatingActionButton floatingActionButton5, DenaliButtonElevatedMedium denaliButtonElevatedMedium, View view) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = floatingActionButton;
        this.d = floatingActionButton2;
        this.e = textView;
        this.f = floatingActionButton3;
        this.g = floatingActionButton4;
        this.h = floatingActionButton5;
        this.i = denaliButtonElevatedMedium;
        this.j = view;
    }

    public static cuj b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.map_controls_fragment, viewGroup, false);
        int i = R.id.centerButtonLayout;
        ConstraintLayout constraintLayout = (ConstraintLayout) h7z.a(viewInflate, R.id.centerButtonLayout);
        if (constraintLayout != null) {
            i = R.id.centerMapButton;
            FloatingActionButton floatingActionButton = (FloatingActionButton) h7z.a(viewInflate, R.id.centerMapButton);
            if (floatingActionButton != null) {
                i = R.id.compass_button;
                FloatingActionButton floatingActionButton2 = (FloatingActionButton) h7z.a(viewInflate, R.id.compass_button);
                if (floatingActionButton2 != null) {
                    i = R.id.countText;
                    TextView textView = (TextView) h7z.a(viewInflate, R.id.countText);
                    if (textView != null) {
                        i = R.id.dimension_toggle;
                        FloatingActionButton floatingActionButton3 = (FloatingActionButton) h7z.a(viewInflate, R.id.dimension_toggle);
                        if (floatingActionButton3 != null) {
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) viewInflate;
                            i = R.id.map_options_barrier;
                            if (((Barrier) h7z.a(viewInflate, R.id.map_options_barrier)) != null) {
                                i = R.id.map_options_button;
                                FloatingActionButton floatingActionButton4 = (FloatingActionButton) h7z.a(viewInflate, R.id.map_options_button);
                                if (floatingActionButton4 != null) {
                                    i = R.id.overflow_menu;
                                    FloatingActionButton floatingActionButton5 = (FloatingActionButton) h7z.a(viewInflate, R.id.overflow_menu);
                                    if (floatingActionButton5 != null) {
                                        i = R.id.recenterMapButton;
                                        DenaliButtonElevatedMedium denaliButtonElevatedMedium = (DenaliButtonElevatedMedium) h7z.a(viewInflate, R.id.recenterMapButton);
                                        if (denaliButtonElevatedMedium != null) {
                                            i = R.id.splitFabPillSeparator;
                                            View viewA = h7z.a(viewInflate, R.id.splitFabPillSeparator);
                                            if (viewA != null) {
                                                return new cuj(constraintLayout2, constraintLayout, floatingActionButton, floatingActionButton2, textView, floatingActionButton3, floatingActionButton4, floatingActionButton5, denaliButtonElevatedMedium, viewA);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    public final ConstraintLayout a() {
        return this.a;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
