package defpackage;

import android.app.DownloadManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.RemoteException;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.webkit.WebView;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.ads.zzaud;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;
import org.json.JSONObject;
import support.ada.embed.widget.AdaEmbedView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b6e implements Runnable {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public /* synthetic */ b6e(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z5g z5gVar;
        eq50 eq50Var;
        switch (this.b) {
            case 0:
                t5e t5eVar = (t5e) this.d;
                try {
                    t5eVar.onSuccess(k4q.M((Future) this.c));
                    return;
                } catch (Error e) {
                    e = e;
                    t5eVar.onFailure(e);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    t5eVar.onFailure(e);
                    return;
                } catch (ExecutionException e3) {
                    Throwable cause = e3.getCause();
                    if (cause == null) {
                        t5eVar.onFailure(e3);
                        return;
                    } else {
                        t5eVar.onFailure(cause);
                        return;
                    }
                }
            case 1:
                AdaEmbedView adaEmbedView = ((jp) this.c).a;
                String str = (String) this.d;
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("user_data");
                String strOptString = jSONObject.optString("chatter_transcript");
                String strOptString2 = jSONObject.optString("event_name");
                nwa nwaVar = new nwa(jSONObjectOptJSONObject, strOptString, strOptString2);
                if (!Intrinsics.f(strOptString2, "adaDownloadTranscript")) {
                    HashSet hashSet = (HashSet) adaEmbedView.m.get(strOptString2);
                    if (hashSet != null) {
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            ((Function1) it.next()).invoke(nwaVar);
                        }
                    }
                    HashSet hashSet2 = (HashSet) adaEmbedView.m.get("*");
                    if (hashSet2 != null) {
                        Iterator it2 = hashSet2.iterator();
                        while (it2.hasNext()) {
                            ((Function1) it2.next()).invoke(nwaVar);
                        }
                        return;
                    }
                    return;
                }
                JSONObject jSONObject2 = new JSONObject(str);
                String strOptString3 = jSONObject2.optString("name");
                strOptString3.getClass();
                String strOptString4 = jSONObject2.optString(RtspHeaders.Values.URL);
                strOptString4.getClass();
                try {
                    System.out.println((Object) strOptString3);
                    System.out.println((Object) strOptString4);
                    byte[] bArrDecode = Base64.decode(c.q(strOptString4, "data:text/plain; charset=utf-8;base64,", "", false), 0);
                    bArrDecode.getClass();
                    File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), strOptString3);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(bArrDecode);
                        Unit unit = Unit.a;
                        fileOutputStream.close();
                        Object systemService = adaEmbedView.getContext().getSystemService("download");
                        if (systemService == null) {
                            throw new TypeCastException("null cannot be cast to non-null type android.app.DownloadManager");
                        }
                        ((DownloadManager) systemService).addCompletedDownload(strOptString3, strOptString3, true, HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE, file.getAbsolutePath(), file.length(), true);
                        Toast.makeText(adaEmbedView.getContext(), "Downloading File", 1).show();
                        return;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            vbh.o(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 2:
                swf swfVar = (swf) this.c;
                Typeface typeface = (Typeface) this.d;
                isg isgVar = (isg) swfVar.c;
                if (isgVar != null) {
                    isgVar.R(typeface);
                    return;
                }
                return;
            case 3:
                ((dw7) this.d).c.d((Bundle) this.c);
                return;
            case 4:
                eo8 eo8Var = (eo8) this.d;
                ArrayList<co8> arrayList = (ArrayList) this.c;
                for (co8 co8Var : arrayList) {
                    ArrayList arrayList2 = eo8Var.r;
                    long j = eo8Var.f;
                    h hVar = co8Var.a;
                    View view = hVar == null ? null : hVar.itemView;
                    h hVar2 = co8Var.b;
                    View view2 = hVar2 != null ? hVar2.itemView : null;
                    if (view != null) {
                        ViewPropertyAnimator duration = view.animate().setDuration(j);
                        arrayList2.add(co8Var.a);
                        duration.translationX(co8Var.e - co8Var.c);
                        duration.translationY(co8Var.f - co8Var.d);
                        duration.alpha(0.0f).setListener(new bo8(eo8Var, co8Var, duration, view, (byte) 0)).start();
                    }
                    if (view2 != null) {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                        arrayList2.add(co8Var.b);
                        viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(j).alpha(1.0f).setListener(new bo8(eo8Var, co8Var, viewPropertyAnimatorAnimate, view2, (byte) 1)).start();
                    }
                }
                arrayList.clear();
                eo8Var.n.remove(arrayList);
                return;
            case 5:
                ((AutoCompleteTextView) this.c).removeTextChangedListener(((mu9) ((ap4) this.d).b).e);
                return;
            case 6:
                n0b n0bVar = (n0b) this.c;
                jj9.replace((e74) n0bVar.d, ((q0b) this.d).c(n0bVar));
                return;
            case 7:
                Continuation continuationB = ozg.b((jlh) this.c);
                ect ectVar = gct.c;
                continuationB.resumeWith(hzg.p((Throwable) this.d));
                return;
            case 8:
                ((qmk) this.d).c((ae5) this.c);
                return;
            case 9:
                ((mzn) ((umk) this.d).c).g(this.c);
                return;
            case 10:
                ((xx9) this.c).accept(this.d);
                return;
            case 11:
                RecyclerView recyclerView = (RecyclerView) this.c;
                recyclerView.getClass();
                a3j.J(recyclerView, r2j.H(((jew) this.d).e) - 1, -1);
                return;
            case 12:
                ed4 ed4Var = (ed4) this.c;
                boolean zIsCancelled = ed4Var.b.isCancelled();
                d74 d74Var = (d74) this.d;
                if (zIsCancelled) {
                    d74Var.cancel(null);
                    return;
                }
                try {
                    ect ectVar2 = gct.c;
                    d74Var.resumeWith(q5.f(ed4Var));
                    return;
                } catch (ExecutionException e5) {
                    ect ectVar3 = gct.c;
                    Throwable cause2 = e5.getCause();
                    cause2.getClass();
                    d74Var.resumeWith(new fct(cause2));
                    return;
                }
            case 13:
                if (((o830) this.d).b.b instanceof p2) {
                    return;
                }
                try {
                    cud cudVar = (cud) ((puv) this.c).get();
                    if (cudVar == null) {
                        throw new IllegalStateException("Worker was marked important (" + ((o830) this.d).d.c + ") but did not provide ForegroundInfo");
                    }
                    tgj.d().a(o830.h, "Updating notification for " + ((o830) this.d).d.c);
                    o830 o830Var = (o830) this.d;
                    puv puvVar = o830Var.b;
                    q830 q830Var = o830Var.f;
                    Context context = o830Var.c;
                    UUID id = o830Var.e.getId();
                    puv puvVar2 = new puv();
                    q830Var.a.a(new p830((Object) q830Var, (Object) puvVar2, (Object) id, (Object) cudVar, (Object) context, (byte) 0));
                    puvVar.j(puvVar2);
                    return;
                } catch (Throwable th3) {
                    ((o830) this.d).b.i(th3);
                    return;
                }
            case 14:
                ConnectionResult connectionResult = (ConnectionResult) this.c;
                d9b d9bVar = (d9b) this.d;
                o1f o1fVar = (o1f) d9bVar.g;
                qh1 qh1Var = (qh1) d9bVar.c;
                hn30 hn30Var = (hn30) o1fVar.k.get((ti1) d9bVar.d);
                if (hn30Var == null) {
                    return;
                }
                if (!connectionResult.isSuccess()) {
                    hn30Var.l(connectionResult, null);
                    return;
                }
                d9bVar.b = true;
                if (qh1Var.requiresSignIn()) {
                    if (!d9bVar.b || (z5gVar = (z5g) d9bVar.e) == null) {
                        return;
                    }
                    qh1Var.getRemoteService(z5gVar, (Set) d9bVar.f);
                    return;
                }
                try {
                    qh1Var.getRemoteService(null, qh1Var.getScopesForConnectionlessNonSignIn());
                    return;
                } catch (SecurityException e6) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e6);
                    qh1Var.disconnect("Failed to get service from broker.");
                    hn30Var.l(new ConnectionResult(10, null, null), null);
                    return;
                }
            case 15:
                mo moVar = (mo) this.c;
                try {
                    moVar.b.q2(w2l.f1(moVar.a, (nz3) this.d));
                    return;
                } catch (RemoteException e7) {
                    zvz.U("Failed to load ad.", e7);
                    return;
                }
            case 16:
                ir30 ir30Var = (ir30) this.c;
                zh8 zh8Var = (zh8) this.d;
                synchronized (zh8Var) {
                }
                int i = vi50.a;
                ow60 ow60Var = ir30Var.b.b.s;
                gu60 gu60VarJ = ow60Var.j((z270) ow60Var.d.g);
                ow60Var.i(gu60VarJ, 1020, new vo30(gu60VarJ, zh8Var));
                return;
            case 17:
                r340 r340Var = (r340) this.c;
                t850 t850Var = ((t850[]) this.d)[0];
                if (t850Var != null) {
                    pq50 pq50Var = r340Var.g;
                    f660 f660VarE = ha50.e(t850Var);
                    synchronized (pq50Var) {
                        pq50Var.a.addFirst(f660VarE);
                    }
                    return;
                }
                return;
            case 18:
                try {
                    ((f040) this.d).c.put((k040) this.c);
                    return;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            case 19:
                ((sp60) this.c).k();
                if (sju.k()) {
                    ((sp60) this.c).m().d2(this);
                    return;
                }
                boolean z = ((g440) this.d).c != 0;
                ((g440) this.d).c = 0L;
                if (z) {
                    ((g440) this.d).c();
                    return;
                }
                return;
            case 20:
                if (((e840) this.d).isCancelled()) {
                    ((Future) this.c).cancel(true);
                    return;
                }
                return;
            case 21:
                e9y e9yVar = (e9y) this.c;
                WebView webView = e9yVar.b;
                Context context2 = e9yVar.a;
                Uri uriA = Uri.parse((String) this.d);
                try {
                    uriA = (!((Boolean) qb40.d.c.a(xa40.Eb)).booleanValue() || (eq50Var = e9yVar.d) == null) ? e9yVar.c.a(uriA, context2, webView, null) : eq50Var.a(uriA, context2, webView, null);
                    break;
                } catch (zzaud e8) {
                    zvz.S("Failed to append the click signal to URL: ", e8);
                    g470.A.g.h("TaggingLibraryJsInterface.recordClick", e8);
                }
                e9yVar.i.a(uriA.toString(), null, null);
                return;
            case 22:
                ((g370) this.c).l((String) this.d);
                return;
            case 23:
                do40 do40Var = (do40) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                xg60 xg60Var = bh60.c;
                ah60 ah60Var = new ah60();
                bitmap.compress(Bitmap.CompressFormat.PNG, 0, ah60Var);
                synchronized (do40Var.h) {
                    yj60 yj60Var = do40Var.a;
                    tk60 tk60VarZ = uk60.z();
                    bh60 bh60VarA = ah60Var.a();
                    tk60VarZ.d();
                    uk60.A((uk60) tk60VarZ.c, bh60VarA);
                    tk60VarZ.d();
                    uk60.B((uk60) tk60VarZ.c);
                    tk60VarZ.d();
                    uk60.C((uk60) tk60VarZ.c);
                    uk60 uk60Var = (uk60) tk60VarZ.c();
                    yj60Var.d();
                    fl60.L((fl60) yj60Var.c, uk60Var);
                    break;
                }
                return;
            case 24:
                vr40 vr40Var = (vr40) this.c;
                String str2 = (String) this.d;
                iq40 iq40Var = vr40Var.g;
                if (iq40Var != null) {
                    iq40Var.c("exception", "what", "ExoPlayerAdapter exception", "extra", str2);
                    return;
                }
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vwh vwhVar = new vwh(this.c, (byte) 21);
                hg50 hg50Var = (hg50) this.d;
                synchronized (hg50Var) {
                    f2w f2wVar = hg50Var.f;
                    if (f2wVar != null && hg50Var.d != null) {
                        u4u u4uVar = g470.A.v;
                        u4u.p(new z250(f2wVar, vwhVar, (byte) 6));
                        hg50Var.f = null;
                        hg50Var.d.w0(null);
                    }
                    break;
                }
                return;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vt40 vt40Var = (vt40) this.c;
                Uri uri = Uri.parse((String) this.d);
                wt40 wt40Var = ((st40) vt40Var.b.c).o;
                if (wt40Var == null) {
                    zvz.T("Unable to pass GMSG, no AdWebViewClient for AdWebView!");
                    return;
                } else {
                    wt40Var.T(uri);
                    return;
                }
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                yw40 yw40Var = (yw40) this.c;
                Throwable th4 = (Throwable) this.d;
                boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.V9)).booleanValue();
                Context context3 = yw40Var.a;
                if (zBooleanValue) {
                    wl40 wl40VarG = vl40.g(context3);
                    yw40Var.i = wl40VarG;
                    wl40VarG.c("AttributionReporting", th4);
                    return;
                } else {
                    wl40 wl40VarE = vl40.e(context3);
                    yw40Var.h = wl40VarE;
                    wl40VarE.c("AttributionReportingSampled", th4);
                    return;
                }
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((tx40) this.c).b.n("AFMA_updateActiveView", (JSONObject) this.d);
                return;
            default:
                ((x550) this.c).o((c750) this.d);
                return;
        }
    }

    public String toString() {
        switch (this.b) {
            case 0:
                return b6e.class.getSimpleName() + "," + ((t5e) this.d);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ b6e(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }
}
