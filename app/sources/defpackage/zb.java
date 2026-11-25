package defpackage;

import android.os.Message;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import androidx.appcompat.widget.Toolbar;
import androidx.preference.Preference;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.user.editprofile.EditProfileFragment;
import com.alltrails.alltrails.ui.util.LocationPromptFragment;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.timepicker.TimePickerView;
import com.google.android.material.timepicker.c;
import com.google.android.material.timepicker.h;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import support.ada.embed.ui.AdaEmbedDialog;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zb implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public Object c;

    public /* synthetic */ zb(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        byte b = this.b;
        Message messageObtain = null;
        messageObtain = null;
        boolean z = true;
        OnClickBytecodeEntrypoint.onClick(view);
        switch (b) {
            case 0:
                ((rc) this.c).a();
                break;
            case 1:
                ((AdaEmbedDialog) this.c).V(false, false);
                break;
            case 2:
                qx qxVar = (qx) this.c;
                if (view == qxVar.i && (message3 = qxVar.k) != null) {
                    messageObtain = Message.obtain(message3);
                } else if (view == qxVar.l && (message2 = qxVar.n) != null) {
                    messageObtain = Message.obtain(message2);
                } else if (view == qxVar.o && (message = qxVar.q) != null) {
                    messageObtain = Message.obtain(message);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                qxVar.F.obtainMessage(1, qxVar.b).sendToTarget();
                break;
            case 3:
                TextInputLayout textInputLayout = ((dp4) this.c).a;
                Editable text = textInputLayout.getEditText().getText();
                if (text != null) {
                    text.clear();
                }
                wq60.N(textInputLayout, textInputLayout.C1, textInputLayout.E1);
                break;
            case 4:
                mu9 mu9Var = (mu9) this.c;
                mu9Var.h((AutoCompleteTextView) mu9Var.a.getEditText());
                break;
            case 5:
                EditProfileFragment editProfileFragment = (EditProfileFragment) this.c;
                editProfileFragment.getClass();
                view.getClass();
                new LocationPromptFragment().b0(editProfileFragment.getChildFragmentManager(), "LocationPromptFragment");
                break;
            case 6:
                ((u16) this.c).onClick(view);
                break;
            case 7:
                ((rht) this.c).A(view);
                break;
            case 8:
                MaterialCalendar materialCalendar = (MaterialCalendar) this.c;
                hlk hlkVar = materialCalendar.g;
                hlk hlkVar2 = hlk.YEAR;
                if (hlkVar == hlkVar2) {
                    materialCalendar.V(hlk.DAY);
                } else if (hlkVar == hlk.DAY) {
                    materialCalendar.V(hlkVar2);
                }
                break;
            case 9:
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) view;
                uvl uvlVar = (uvl) this.c;
                mvl mvlVar = uvlVar.f;
                if (mvlVar != null) {
                    mvlVar.d = true;
                }
                ozk itemData = navigationMenuItemView.getItemData();
                boolean zS = uvlVar.d.s(itemData, uvlVar, 0);
                if (itemData != null && itemData.isCheckable() && zS) {
                    uvlVar.f.g(itemData);
                } else {
                    z = false;
                }
                mvl mvlVar2 = uvlVar.f;
                if (mvlVar2 != null) {
                    mvlVar2.d = false;
                }
                if (z) {
                    uvlVar.i(false);
                }
                break;
            case 10:
                kqp kqpVar = (kqp) this.c;
                TextInputLayout textInputLayout2 = kqpVar.a;
                EditText editText = textInputLayout2.getEditText();
                if (editText != null) {
                    int selectionEnd = editText.getSelectionEnd();
                    if (kqpVar.d()) {
                        editText.setTransformationMethod(null);
                    } else {
                        editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
                    if (selectionEnd >= 0) {
                        editText.setSelection(selectionEnd);
                    }
                    wq60.N(textInputLayout2, textInputLayout2.C1, textInputLayout2.E1);
                    break;
                }
                break;
            case 11:
                ((Preference) this.c).s(view);
                break;
            case 12:
                ((h) this.c).b(((Integer) view.getTag(R.id.selection_type)).intValue());
                break;
            case 13:
                c cVar = ((TimePickerView) this.c).x;
                if (cVar != null) {
                    cVar.c(((Integer) view.getTag(R.id.selection_type)).intValue(), true);
                }
                break;
            case 14:
                v0z v0zVar = ((Toolbar) this.c).N;
                ozk ozkVar = v0zVar != null ? v0zVar.c : null;
                if (ozkVar != null) {
                    ozkVar.collapseActionView();
                }
                break;
            case 15:
                ((pk40) this.c).Y(true);
                break;
            case 16:
                ((h950) this.c).j.b = true;
                break;
            default:
                eu30 eu30Var = (eu30) this.c;
                eu30Var.x = (byte) 2;
                eu30Var.c.finish();
                break;
        }
    }
}
