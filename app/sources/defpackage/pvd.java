package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import com.alltrails.denali.view.DenaliButtonPrimaryMedium;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pvd implements dj20 {
    public final /* synthetic */ byte a;
    public final ConstraintLayout b;
    public final View c;
    public final TextView d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView g;
    public final Object h;

    public /* synthetic */ pvd(ConstraintLayout constraintLayout, View view, TextView textView, TextView textView2, FrameLayout frameLayout, TextView textView3, Object obj, byte b) {
        this.a = b;
        this.b = constraintLayout;
        this.c = view;
        this.d = textView;
        this.e = textView2;
        this.f = frameLayout;
        this.g = textView3;
        this.h = obj;
    }

    public static pvd b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_calorie_info, viewGroup, false);
        int i = R.id.birthday_layout;
        if (((TextInputLayout) h7z.a(viewInflate, R.id.birthday_layout)) != null) {
            i = R.id.calorie_birthday;
            TextInputEditText textInputEditText = (TextInputEditText) h7z.a(viewInflate, R.id.calorie_birthday);
            if (textInputEditText != null) {
                i = R.id.calorie_height;
                TextInputEditText textInputEditText2 = (TextInputEditText) h7z.a(viewInflate, R.id.calorie_height);
                if (textInputEditText2 != null) {
                    i = R.id.calorie_weight;
                    TextInputEditText textInputEditText3 = (TextInputEditText) h7z.a(viewInflate, R.id.calorie_weight);
                    if (textInputEditText3 != null) {
                        i = R.id.height_layout;
                        if (((TextInputLayout) h7z.a(viewInflate, R.id.height_layout)) != null) {
                            i = R.id.save_button_layout;
                            FrameLayout frameLayout = (FrameLayout) h7z.a(viewInflate, R.id.save_button_layout);
                            if (frameLayout != null) {
                                i = R.id.save_calorie_info_button;
                                DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = (DenaliButtonPrimaryMedium) h7z.a(viewInflate, R.id.save_calorie_info_button);
                                if (denaliButtonPrimaryMedium != null) {
                                    i = R.id.toolbar_layout;
                                    View viewA = h7z.a(viewInflate, R.id.toolbar_layout);
                                    if (viewA != null) {
                                        int i2 = a1z.u;
                                        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
                                        a1z a1zVar = (a1z) ek20.c(null, viewA, R.layout.toolbar);
                                        i = R.id.top_controls_barrier;
                                        if (((Barrier) h7z.a(viewInflate, R.id.top_controls_barrier)) != null) {
                                            i = R.id.weight_layout;
                                            if (((TextInputLayout) h7z.a(viewInflate, R.id.weight_layout)) != null) {
                                                return new pvd((ConstraintLayout) viewInflate, textInputEditText, textInputEditText2, textInputEditText3, frameLayout, denaliButtonPrimaryMedium, a1zVar, (byte) 0);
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

    public ConstraintLayout a() {
        return this.b;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        byte b = this.a;
        return this.b;
    }
}
