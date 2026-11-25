package defpackage;

import android.net.Uri;
import com.qazaqtour.qazaqtour.apiclient.IQazaqTourService;
import io.ktor.http.ContentDisposition;
import java.io.File;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p5w extends szr {
    public final IQazaqTourService n;
    public final OkHttpClient o;
    public final hz0 p;
    public final Uri q;

    public p5w(IQazaqTourService iQazaqTourService, OkHttpClient okHttpClient, String str, hz0 hz0Var) {
        str.getClass();
        this.n = iQazaqTourService;
        this.o = okHttpClient;
        this.p = hz0Var;
        this.q = Uri.parse(str);
    }

    public final bfw W(File file, String str, String str2, String str3) {
        file.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        m5w m5wVar = new m5w(str, this, 10, new o5w("Share_Get_Composite_", str, str3, str2, (byte) 0));
        byte b = 0;
        return new bfw(new rew(m5wVar, b), new bis(new ck8(file, (byte) 1), (byte) 23), b);
    }

    public final bfw X(long j, String str) {
        str.getClass();
        Uri uriBuild = this.q.buildUpon().appendEncodedPath("v3/maps/" + j + "/share_image").build();
        y.e("SharingWorker", "Retrieving share overlay image for map " + j + " -> " + uriBuild);
        String string = uriBuild.toString();
        string.getClass();
        String string2 = uriBuild.toString();
        string2.getClass();
        byte b = 0;
        return new bfw(new rew(new m5w(string, this, 2, new o5w("Share_Image", string2, str, null, b)), (byte) 0), new bis(new esu(1, this, p5w.class, "mapByteArrayToBitmap", "mapByteArrayToBitmap([B)Landroid/graphics/Bitmap;", b, (byte) 17), (byte) 22), (byte) 1);
    }

    public final rew Y(long j, long j2) {
        return new rew(new n5w(j, j2, this), (byte) 0);
    }

    public final bfw Z(long j, String str) {
        str.getClass();
        Uri uriBuild = this.q.buildUpon().appendEncodedPath("v4/maps/" + j + "/static_map").appendQueryParameter(ContentDisposition.Parameters.Size, "1200x630").appendQueryParameter("show_placeholder", "no").build();
        StringBuilder sb = new StringBuilder("Retrieving static map image for map ");
        sb.append(j);
        y.e("SharingWorker", sb.toString());
        String string = uriBuild.toString();
        string.getClass();
        String string2 = uriBuild.toString();
        string2.getClass();
        byte b = 0;
        return new bfw(new rew(new m5w(string, this, 2, new o5w("Static_Map", string2, str, null, b)), (byte) 0), new bis(new esu(1, this, p5w.class, "mapByteArrayToBitmap", "mapByteArrayToBitmap([B)Landroid/graphics/Bitmap;", b, (byte) 18), (byte) 21), (byte) 1);
    }
}
