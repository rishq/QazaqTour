package defpackage;

import android.R;
import android.content.res.TypedArray;
import android.view.KeyEvent;
import android.view.View;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vh3 implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ vh3(KeyEvent.Callback callback, byte b) {
        this.b = b;
        this.c = callback;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.b;
        KeyEvent.Callback callback = this.c;
        OnClickBytecodeEntrypoint.onClick(view);
        switch (b) {
            case 0:
                ai3 ai3Var = (ai3) callback;
                if (ai3Var.l && ai3Var.isShowing()) {
                    if (!ai3Var.n) {
                        TypedArray typedArrayObtainStyledAttributes = ai3Var.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                        ai3Var.m = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                        ai3Var.n = true;
                    }
                    if (ai3Var.m) {
                        ai3Var.cancel();
                    }
                    break;
                }
                break;
            default:
                ozk itemData = ((ppl) view).getItemData();
                dh3 dh3Var = (dh3) callback;
                if (!dh3Var.C.s(itemData, dh3Var.B, 0)) {
                    itemData.setChecked(true);
                }
                break;
        }
    }
}
