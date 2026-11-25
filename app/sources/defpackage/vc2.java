package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vc2 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final ContentResolver b;
    public final Uri c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vc2(Object obj, Handler handler, ContentResolver contentResolver, Uri uri, byte b) {
        super(handler);
        this.a = b;
        this.d = obj;
        this.b = contentResolver;
        this.c = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((ps00) obj).z();
                break;
            default:
                vl40 vl40Var = (vl40) obj;
                vl40Var.m(yx60.b((Context) vl40Var.d, (if50) vl40Var.j, (vo30) vl40Var.i));
                break;
        }
    }
}
