package defpackage;

import android.app.DatePickerDialog;
import android.widget.DatePicker;
import com.alltrails.alltrails.ui.record.liveshare.LiveShareSettingsFragment;
import java.time.LocalDate;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class as6 implements DatePickerDialog.OnDateSetListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ as6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                LocalDate localDateOf = LocalDate.of(i, i2 + 1, i3);
                localDateOf.getClass();
                ((Function1) obj).invoke(new js6(localDateOf));
                break;
            case 1:
                LocalDate localDateOf2 = LocalDate.of(i, i2 + 1, i3);
                localDateOf2.getClass();
                ((Function1) obj).invoke(localDateOf2);
                break;
            default:
                datePicker.getClass();
                ((LiveShareSettingsFragment) obj).T().B6(new gwi(i3, i2, i));
                break;
        }
    }
}
