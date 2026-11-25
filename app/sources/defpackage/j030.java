package defpackage;

import android.app.ProgressDialog;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.ImageView;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookGraphResponseException;
import com.facebook.FacebookRequestError;
import io.ktor.http.LinkHeader;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j030 extends AsyncTask {
    public final String a;
    public final Bundle b;
    public Exception[] c = new Exception[0];
    public final /* synthetic */ m030 d;

    public j030(m030 m030Var, String str, Bundle bundle) {
        this.d = m030Var;
        this.a = str;
        this.b = bundle;
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [i030] */
    public final String[] a(Void... voidArr) {
        Set set = qp6.a;
        if (!set.contains(this)) {
            try {
                if (!set.contains(this)) {
                    try {
                        voidArr.getClass();
                        String[] stringArray = this.b.getStringArray(LinkHeader.Parameters.Media);
                        if (stringArray != null) {
                            final String[] strArr = new String[stringArray.length];
                            this.c = new Exception[stringArray.length];
                            final CountDownLatch countDownLatch = new CountDownLatch(stringArray.length);
                            ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                            Date date = AccessToken.m;
                            AccessToken accessTokenW = hzg.w();
                            try {
                                int length = stringArray.length - 1;
                                if (length >= 0) {
                                    final int i = 0;
                                    while (true) {
                                        int i2 = i + 1;
                                        if (isCancelled()) {
                                            Iterator it = concurrentLinkedQueue.iterator();
                                            while (it.hasNext()) {
                                                ((f4f) it.next()).cancel(true);
                                            }
                                            break;
                                        }
                                        Uri uri = Uri.parse(stringArray[i]);
                                        if (bb20.d0(uri)) {
                                            strArr[i] = uri.toString();
                                            countDownLatch.countDown();
                                        } else {
                                            ?? r10 = new b4f() { // from class: i030
                                                @Override // defpackage.b4f
                                                public final void a(h4f h4fVar) {
                                                    String[] strArr2 = strArr;
                                                    int i3 = i;
                                                    h4fVar.getClass();
                                                    try {
                                                        FacebookRequestError facebookRequestError = h4fVar.c;
                                                        String str = "Error staging photo.";
                                                        if (facebookRequestError != null) {
                                                            String strA = facebookRequestError.a();
                                                            if (strA != null) {
                                                                str = strA;
                                                            }
                                                            throw new FacebookGraphResponseException(h4fVar, str);
                                                        }
                                                        JSONObject jSONObject = h4fVar.b;
                                                        if (jSONObject == null) {
                                                            throw new FacebookException("Error staging photo.");
                                                        }
                                                        String strOptString = jSONObject.optString("uri");
                                                        if (strOptString == null) {
                                                            throw new FacebookException("Error staging photo.");
                                                        }
                                                        strArr2[i3] = strOptString;
                                                        countDownLatch.countDown();
                                                    } catch (Exception e) {
                                                        this.c[i3] = e;
                                                    }
                                                }
                                            };
                                            uri.getClass();
                                            concurrentLinkedQueue.add(x2j.c0(accessTokenW, uri, r10).d());
                                        }
                                        if (i2 <= length) {
                                            i = i2;
                                        }
                                    }
                                }
                                countDownLatch.await();
                                return strArr;
                            } catch (Exception unused) {
                                Iterator it2 = concurrentLinkedQueue.iterator();
                                while (it2.hasNext()) {
                                    ((f4f) it2.next()).cancel(true);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        qp6.a(this, th);
                    }
                }
            } catch (Throwable th2) {
                qp6.a(this, th2);
                return null;
            }
        }
        return null;
    }

    public final void b(String[] strArr) {
        Bundle bundle = this.b;
        m030 m030Var = this.d;
        Set set = qp6.a;
        if (set.contains(this)) {
            return;
        }
        try {
            if (set.contains(this)) {
                return;
            }
            try {
                ProgressDialog progressDialog = m030Var.f;
                if (progressDialog != null) {
                    progressDialog.dismiss();
                }
                Exception[] excArr = this.c;
                int length = excArr.length;
                int i = 0;
                while (i < length) {
                    Exception exc = excArr[i];
                    i++;
                    if (exc != null) {
                        m030Var.e(exc);
                        return;
                    }
                }
                if (strArr == null) {
                    m030Var.e(new FacebookException("Failed to stage photos for web dialog"));
                    return;
                }
                List listAsList = Arrays.asList(strArr);
                listAsList.getClass();
                if (listAsList.contains(null)) {
                    m030Var.e(new FacebookException("Failed to stage photos for web dialog"));
                    return;
                }
                bb20.s0(bundle, new JSONArray((Collection) listAsList));
                m030Var.b = bb20.k(e78.z(), y8c.d() + "/dialog/" + this.a, bundle).toString();
                ImageView imageView = m030Var.g;
                if (imageView == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                m030Var.f((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
            } catch (Throwable th) {
                qp6.a(this, th);
            }
        } catch (Throwable th2) {
            qp6.a(this, th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, java.lang.String[]] */
    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Set set = qp6.a;
        if (!set.contains(this)) {
            try {
                if (!set.contains(this)) {
                    try {
                        this = a((Void[]) objArr);
                        return this;
                    } catch (Throwable th) {
                        qp6.a(this, th);
                        return null;
                    }
                }
            } catch (Throwable th2) {
                qp6.a(this, th2);
                return null;
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Set set = qp6.a;
        if (set.contains(this)) {
            return;
        }
        try {
            if (set.contains(this)) {
                return;
            }
            try {
                b((String[]) obj);
            } catch (Throwable th) {
                qp6.a(this, th);
            }
        } catch (Throwable th2) {
            qp6.a(this, th2);
        }
    }
}
