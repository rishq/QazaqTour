package defpackage;

import android.graphics.Bitmap;
import android.net.Network;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.facebook.GraphRequest$ParcelableResourceWithMimeType;
import io.ktor.sse.ServerSentEventKt;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.Executor;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gu50 implements ju50, c4f {
    public static final gu50 e = new gu50(new ku50());
    public boolean a;
    public boolean b;
    public Object c;
    public final Object d;

    public gu50(xq50 xq50Var, vp40 vp40Var, bo50 bo50Var) {
        this.a = false;
        this.b = false;
        this.c = bo50Var;
        lpi lpiVarT = ((m330) vp40Var.c).t(bo50Var.b, bo50Var.a, null);
        ii40 ii40Var = new ii40((Object) this, (Object) vp40Var, (Object) xq50Var, (Object) bo50Var, (byte) 5);
        Executor executor = bo50Var.e;
        this.d = ha50.c(ha50.h(lpiVarT, ii40Var, executor), Exception.class, new jg40(this, vp40Var), executor);
    }

    public static void d(gu50 gu50Var, Network network, boolean z, boolean z2, int i) {
        if ((i & 2) != 0) {
            z = gu50Var.a;
        }
        if ((i & 4) != 0) {
            z2 = gu50Var.b;
        }
        network.getClass();
        if (Intrinsics.f((Network) gu50Var.c, network)) {
            boolean z3 = (gu50Var.a == z && gu50Var.b == z2) ? false : true;
            gu50Var.a = z;
            gu50Var.b = z2;
            if (z3) {
                gu50Var.c();
            }
        }
    }

    @Override // defpackage.c4f
    public void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        f(str, null, null);
        i("%s", str2);
        k();
        ahj ahjVar = (ahj) this.d;
        Intrinsics.j(str, "    ");
        ahjVar.a();
    }

    @Override // defpackage.ju50
    public void b(boolean z) {
        if (!this.b && z) {
            Date date = new Date();
            Date date2 = (Date) this.c;
            if (date2 == null || date.after(date2)) {
                this.c = date;
                if (this.a) {
                    Iterator it = Collections.unmodifiableCollection(iu50.c.b).iterator();
                    while (it.hasNext()) {
                        vu50 vu50Var = ((xt50) it.next()).d;
                        Date date3 = (Date) this.c;
                        vu50Var.c(date3 != null ? (Date) date3.clone() : null);
                    }
                }
            }
        }
        this.b = z;
    }

    public void c() {
        m71 m71Var = (m71) ((WeakReference) this.d).get();
        if (m71Var == null) {
            return;
        }
        if (!this.a || this.b) {
            va0 va0Var = m71Var.a;
            va0Var.f().debug("AndroidNetworkListener, onNetworkUnavailable.");
            va0Var.a.p = Boolean.TRUE;
            return;
        }
        va0 va0Var2 = m71Var.a;
        va0Var2.f().debug("AndroidNetworkListener, onNetworkAvailable.");
        va0Var2.a.p = Boolean.FALSE;
        ln1.f0(va0Var2.c, va0Var2.d, null, new ra0((Object) va0Var2, (Continuation) null, (byte) 0), 2);
    }

    public void e(String str, Object... objArr) throws IOException {
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.c;
        if (this.b) {
            Locale locale = Locale.US;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            String strEncode = URLEncoder.encode(String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)), "UTF-8");
            strEncode.getClass();
            byte[] bytes = strEncode.getBytes(Charsets.UTF_8);
            bytes.getClass();
            filterOutputStream.write(bytes);
            return;
        }
        if (this.a) {
            Charset charset = Charsets.UTF_8;
            byte[] bytes2 = "--".getBytes(charset);
            bytes2.getClass();
            filterOutputStream.write(bytes2);
            String str2 = e4f.j;
            if (str2 == null) {
                k530.j("null cannot be cast to non-null type java.lang.String");
                return;
            }
            byte[] bytes3 = str2.getBytes(charset);
            bytes3.getClass();
            filterOutputStream.write(bytes3);
            byte[] bytes4 = ServerSentEventKt.END_OF_LINE.getBytes(charset);
            bytes4.getClass();
            filterOutputStream.write(bytes4);
            this.a = false;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, objArr.length);
        byte[] bytes5 = String.format(str, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length)).getBytes(Charsets.UTF_8);
        bytes5.getClass();
        filterOutputStream.write(bytes5);
    }

    public void f(String str, String str2, String str3) throws IOException {
        if (this.b) {
            FilterOutputStream filterOutputStream = (FilterOutputStream) this.c;
            byte[] bytes = String.format("%s=", Arrays.copyOf(new Object[]{str}, 1)).getBytes(Charsets.UTF_8);
            bytes.getClass();
            filterOutputStream.write(bytes);
            return;
        }
        e("Content-Disposition: form-data; name=\"%s\"", str);
        if (str2 != null) {
            e("; filename=\"%s\"", str2);
        }
        i("", new Object[0]);
        if (str3 != null) {
            i("%s: %s", "Content-Type", str3);
        }
        i("", new Object[0]);
    }

    public void g(Uri uri, String str, String str2) throws Throwable {
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.c;
        str.getClass();
        if (str2 == null) {
            str2 = "content/unknown";
        }
        f(str, str, str2);
        int iZ = bb20.z(y8c.a().getContentResolver().openInputStream(uri), filterOutputStream);
        i("", new Object[0]);
        k();
        ahj ahjVar = (ahj) this.d;
        Intrinsics.j(str, "    ");
        String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iZ)}, 1));
        ahjVar.a();
    }

    public void h(String str, ParcelFileDescriptor parcelFileDescriptor, String str2) throws Throwable {
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.c;
        str.getClass();
        if (str2 == null) {
            str2 = "content/unknown";
        }
        f(str, str, str2);
        int iZ = bb20.z(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), filterOutputStream);
        i("", new Object[0]);
        k();
        ahj ahjVar = (ahj) this.d;
        Intrinsics.j(str, "    ");
        String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iZ)}, 1));
        ahjVar.a();
    }

    public void i(String str, Object... objArr) throws IOException {
        e(str, Arrays.copyOf(objArr, objArr.length));
        if (this.b) {
            return;
        }
        e(ServerSentEventKt.END_OF_LINE, new Object[0]);
    }

    public void j(String str, Object obj, e4f e4fVar) {
        ahj ahjVar = (ahj) this.d;
        str.getClass();
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.c;
        String str2 = e4f.j;
        if (jq6.K(obj)) {
            a(str, jq6.P(obj));
            return;
        }
        if (obj instanceof Bitmap) {
            f(str, str, "image/png");
            ((Bitmap) obj).compress(Bitmap.CompressFormat.PNG, 100, filterOutputStream);
            i("", new Object[0]);
            k();
            Intrinsics.j(str, "    ");
            ahjVar.a();
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            f(str, str, "content/unknown");
            filterOutputStream.write(bArr);
            i("", new Object[0]);
            k();
            Intrinsics.j(str, "    ");
            String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(bArr.length)}, 1));
            ahjVar.a();
            return;
        }
        if (obj instanceof Uri) {
            g((Uri) obj, str, null);
            return;
        }
        if (obj instanceof ParcelFileDescriptor) {
            h(str, (ParcelFileDescriptor) obj, null);
            return;
        }
        if (!(obj instanceof GraphRequest$ParcelableResourceWithMimeType)) {
            k530.l("value is not a supported type.");
            return;
        }
        GraphRequest$ParcelableResourceWithMimeType graphRequest$ParcelableResourceWithMimeType = (GraphRequest$ParcelableResourceWithMimeType) obj;
        Parcelable parcelable = graphRequest$ParcelableResourceWithMimeType.c;
        String str3 = graphRequest$ParcelableResourceWithMimeType.b;
        if (parcelable instanceof ParcelFileDescriptor) {
            h(str, (ParcelFileDescriptor) parcelable, str3);
        } else if (parcelable instanceof Uri) {
            g((Uri) parcelable, str, str3);
        } else {
            k530.l("value is not a supported type.");
        }
    }

    public void k() throws IOException {
        if (!this.b) {
            i("--%s", e4f.j);
            return;
        }
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.c;
        byte[] bytes = "&".getBytes(Charsets.UTF_8);
        bytes.getClass();
        filterOutputStream.write(bytes);
    }

    public void l(JSONArray jSONArray, Collection collection) {
        String string = jSONArray.toString();
        string.getClass();
        a("batch", string);
    }

    public gu50(ku50 ku50Var) {
        this.d = ku50Var;
    }

    public gu50(Network network, WeakReference weakReference, boolean z) {
        network.getClass();
        this.c = network;
        this.d = weakReference;
        this.a = z;
        this.b = false;
        c();
    }

    public gu50(FilterOutputStream filterOutputStream, ahj ahjVar, boolean z) {
        this.c = filterOutputStream;
        this.d = ahjVar;
        this.a = true;
        this.b = z;
    }
}
