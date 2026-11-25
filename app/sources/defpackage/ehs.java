package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.core.content.FileProvider;
import io.ktor.http.LinkHeader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ehs {
    public final v78 a;
    public final hm2 b;
    public final Context c;
    public final t8k d;
    public final tuc e;
    public final xme f;
    public final ofy g;

    public ehs(v78 v78Var, hm2 hm2Var, Context context, t8k t8kVar, gjk gjkVar, tuc tucVar, xme xmeVar, ofy ofyVar) {
        this.a = v78Var;
        this.b = hm2Var;
        this.c = context;
        this.d = t8kVar;
        this.e = tucVar;
        this.f = xmeVar;
        this.g = ofyVar;
    }

    public final k1b a(Uri uri) {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            InputStream inputStreamOpenInputStream = this.c.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                try {
                    fctVar = new k1b(inputStreamOpenInputStream);
                    inputStreamOpenInputStream.close();
                    inputStreamOpenInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vbh.o(inputStreamOpenInputStream, th);
                        throw th2;
                    }
                }
            } else {
                fctVar = null;
            }
        } catch (Throwable th3) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th3);
        }
        return (k1b) (fctVar instanceof fct ? null : fctVar);
    }

    public final nhn b(b40 b40Var, ArrayList arrayList) {
        b40Var.getClass();
        tfj.i(this.g.a(), "RecordingPhotoProcessor", "processBatchOfPhotoSelectionForMap: map remoteId" + b40Var.getRemoteId() + ", uris " + arrayList, null, 12);
        hpr hprVar = new hpr();
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        byte b = 0;
        int i = 0;
        while (true) {
            byte b2 = 1;
            if (!it.hasNext()) {
                int i2 = egd.b;
                vhd vhdVar = new vhd(arrayList2, b2);
                cn1.u0(2, LinkHeader.Rel.Prefetch);
                ugd ugdVar = new ugd(vhdVar, efw.INSTANCE, tta.IMMEDIATE);
                fm2 fm2Var = new fm2(hprVar, (byte) 11);
                ln1.E0(new chd(ugdVar, cn1.f, new d5e(fm2Var), fm2Var).q(tvu.a), "RecordingPhotoProcessor", new dhs(this, b), 6);
                return new nhn(hprVar, (byte) 1);
            }
            Object next = it.next();
            int i3 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            Uri uri = (Uri) next;
            uri.getClass();
            arrayList2.add(new zmk(new bfw(new rew(new v90(this, uri, b40Var, (byte) 18), b), new g9s(new dhs(this, b2), (byte) 8), b), new chs(hprVar, i), (byte) 3).l(tvu.d));
            i = i3;
        }
    }

    public final Uri c(Uri uri, Bitmap bitmap) throws IOException {
        Context context = this.c;
        File file = new File(context.getCacheDir().getAbsolutePath(), "/photos/");
        file.mkdirs();
        File file2 = new File(file, rr4.h(uri.hashCode(), ".jpg"));
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.close();
            bitmap.recycle();
            Uri uriC = FileProvider.c(context, "com.alltrails.alltrails.provider", file2);
            uriC.getClass();
            return uriC;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(fileOutputStream, th);
                throw th2;
            }
        }
    }
}
