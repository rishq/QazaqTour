package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliLinkPrimaryMedium;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dwd implements dj20 {
    public final ConstraintLayout a;
    public final LinearLayout b;
    public final DenaliLinkPrimaryMedium c;
    public final TextInputEditText d;
    public final TextInputEditText e;
    public final TextInputLayout f;
    public final FrameLayout g;
    public final TextView h;

    public dwd(ConstraintLayout constraintLayout, LinearLayout linearLayout, DenaliLinkPrimaryMedium denaliLinkPrimaryMedium, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputLayout textInputLayout, FrameLayout frameLayout, TextView textView) {
        this.a = constraintLayout;
        this.b = linearLayout;
        this.c = denaliLinkPrimaryMedium;
        this.d = textInputEditText;
        this.e = textInputEditText2;
        this.f = textInputLayout;
        this.g = frameLayout;
        this.h = textView;
    }

    public static dwd b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_edit_waypoint, viewGroup, false);
        int i = R.id.deleteWaypointContainer;
        LinearLayout linearLayout = (LinearLayout) h7z.a(viewInflate, R.id.deleteWaypointContainer);
        if (linearLayout != null) {
            i = R.id.edit_waypoint_delete_button;
            DenaliLinkPrimaryMedium denaliLinkPrimaryMedium = (DenaliLinkPrimaryMedium) h7z.a(viewInflate, R.id.edit_waypoint_delete_button);
            if (denaliLinkPrimaryMedium != null) {
                i = R.id.edit_waypoint_description_editText;
                TextInputEditText textInputEditText = (TextInputEditText) h7z.a(viewInflate, R.id.edit_waypoint_description_editText);
                if (textInputEditText != null) {
                    i = R.id.edit_waypoint_name_editText;
                    TextInputEditText textInputEditText2 = (TextInputEditText) h7z.a(viewInflate, R.id.edit_waypoint_name_editText);
                    if (textInputEditText2 != null) {
                        i = R.id.editWaypointScrollView;
                        if (((ScrollView) h7z.a(viewInflate, R.id.editWaypointScrollView)) != null) {
                            i = R.id.name_text_input;
                            TextInputLayout textInputLayout = (TextInputLayout) h7z.a(viewInflate, R.id.name_text_input);
                            if (textInputLayout != null) {
                                i = R.id.saveButtonContainer;
                                FrameLayout frameLayout = (FrameLayout) h7z.a(viewInflate, R.id.saveButtonContainer);
                                if (frameLayout != null) {
                                    i = R.id.waypointSaveButton;
                                    TextView textView = (TextView) h7z.a(viewInflate, R.id.waypointSaveButton);
                                    if (textView != null) {
                                        return new dwd((ConstraintLayout) viewInflate, linearLayout, denaliLinkPrimaryMedium, textInputEditText, textInputEditText2, textInputLayout, frameLayout, textView);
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
