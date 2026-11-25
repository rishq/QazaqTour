package defpackage;

import android.widget.ImageView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m0f implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ImageView c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Function0 e;

    public /* synthetic */ m0f(ImageView imageView, String str, Function0 function0, byte b) {
        this.b = b;
        this.c = imageView;
        this.d = str;
        this.e = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                oy2.R(this.c, new String[]{this.d}, null, null, null, null, this.e, null, null, null, null, 4030);
                break;
            default:
                oy2.R(this.c, new String[]{this.d}, null, null, null, null, this.e, null, null, null, null, 4030);
                break;
        }
    }
}
