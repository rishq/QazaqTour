package defpackage;

import android.view.View;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.user.CalorieInfoFragment;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.SingleDateSelector;
import com.google.android.material.internal.CheckableImageButton;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import java.text.DateFormat;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nlk implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ MaterialDatePicker c;

    public /* synthetic */ nlk(MaterialDatePicker materialDatePicker, byte b) {
        this.b = b;
        this.c = materialDatePicker;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.b;
        MaterialDatePicker materialDatePicker = this.c;
        OnClickBytecodeEntrypoint.onClick(view);
        switch (b) {
            case 0:
                for (ux3 ux3Var : materialDatePicker.r) {
                    Long l = ((SingleDateSelector) materialDatePicker.c0()).b;
                    rx3 rx3Var = ux3Var.a;
                    DateFormat dateFormat = CalorieInfoFragment.q;
                    rx3Var.invoke(l);
                }
                materialDatePicker.V(false, false);
                break;
            case 1:
                Iterator it = materialDatePicker.s.iterator();
                while (it.hasNext()) {
                    ((View.OnClickListener) it.next()).onClick(view);
                }
                materialDatePicker.V(false, false);
                break;
            default:
                materialDatePicker.L.setEnabled(((SingleDateSelector) materialDatePicker.c0()).b != null);
                materialDatePicker.J.toggle();
                CheckableImageButton checkableImageButton = materialDatePicker.J;
                materialDatePicker.J.setContentDescription(checkableImageButton.e ? checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
                materialDatePicker.f0();
                break;
        }
    }
}
