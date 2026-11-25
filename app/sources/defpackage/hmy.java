package defpackage;

import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hmy implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TextInputLayout c;

    public /* synthetic */ hmy(TextInputLayout textInputLayout, byte b) {
        this.b = b;
        this.c = textInputLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        TextInputLayout textInputLayout = this.c;
        switch (b) {
            case 0:
                CheckableImageButton checkableImageButton = textInputLayout.C1;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                break;
            default:
                textInputLayout.f.requestLayout();
                break;
        }
    }
}
