package defpackage;

import android.content.Context;
import android.net.Uri;
import io.ktor.http.ContentType;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qrk implements u6l {
    public final /* synthetic */ byte a;
    public final Context b;

    public qrk(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = context.getApplicationContext();
                break;
            case 2:
                this.b = context.getApplicationContext();
                break;
            default:
                this.b = context;
                break;
        }
    }

    @Override // defpackage.u6l
    public final s6l a(Object obj, int i, int i2, bbo bboVar) {
        Long l;
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                Uri uri = (Uri) obj;
                return new s6l(new jgn(uri), new prk(context, uri, (byte) 0));
            case 1:
                Uri uri2 = (Uri) obj;
                if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384) {
                    return null;
                }
                return new s6l(new jgn(uri2), qwc.e(context, uri2, new ox50(context.getContentResolver(), (byte) 1)));
            default:
                Uri uri3 = (Uri) obj;
                if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384 || (l = (Long) bboVar.c(bh20.d)) == null || l.longValue() != -1) {
                    return null;
                }
                return new s6l(new jgn(uri3), qwc.e(context, uri3, new mpd(context.getContentResolver(), (byte) 2)));
        }
    }

    @Override // defpackage.u6l
    public final boolean b(Object obj) {
        switch (this.a) {
            case 0:
                return s9j.F((Uri) obj);
            case 1:
                Uri uri = (Uri) obj;
                return s9j.F(uri) && !uri.getPathSegments().contains(ContentType.Video.TYPE);
            default:
                Uri uri2 = (Uri) obj;
                return s9j.F(uri2) && uri2.getPathSegments().contains(ContentType.Video.TYPE);
        }
    }
}
