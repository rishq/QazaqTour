package defpackage;

import android.view.View;
import com.google.android.material.timepicker.MaterialTimePicker;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dmk implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ MaterialTimePicker c;

    public /* synthetic */ dmk(MaterialTimePicker materialTimePicker, byte b) {
        this.b = b;
        this.c = materialTimePicker;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.b;
        MaterialTimePicker materialTimePicker = this.c;
        OnClickBytecodeEntrypoint.onClick(view);
        switch (b) {
            case 0:
                Iterator it = materialTimePicker.r.iterator();
                while (it.hasNext()) {
                    ((View.OnClickListener) it.next()).onClick(view);
                }
                materialTimePicker.V(false, false);
                break;
            case 1:
                Iterator it2 = materialTimePicker.s.iterator();
                while (it2.hasNext()) {
                    ((View.OnClickListener) it2.next()).onClick(view);
                }
                materialTimePicker.V(false, false);
                break;
            default:
                materialTimePicker.K = materialTimePicker.K == 0 ? 1 : 0;
                materialTimePicker.f0(materialTimePicker.I);
                break;
        }
    }
}
