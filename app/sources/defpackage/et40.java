package defpackage;

import android.content.DialogInterface;
import android.webkit.JsResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class et40 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ JsResult c;

    public /* synthetic */ et40(JsResult jsResult, byte b) {
        this.b = b;
        this.c = jsResult;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.b) {
            case 0:
                this.c.cancel();
                break;
            default:
                this.c.confirm();
                break;
        }
    }
}
