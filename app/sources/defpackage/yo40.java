package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.google.android.gms.internal.ads.zzbsv;
import com.google.android.gms.internal.ads.zzbxr;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class yo40 extends l540 implements zo40 {
    public static final /* synthetic */ int b = 0;

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        ngn ngnVar;
        wo40 vo40Var = null;
        switch (i) {
            case 1:
                h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
                zzbxr zzbxrVar = (zzbxr) m540.a(parcel, zzbxr.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalCallback");
                    vo40Var = iInterfaceQueryLocalInterface instanceof wo40 ? (wo40) iInterfaceQueryLocalInterface : new vo40(strongBinder, "com.google.android.gms.ads.internal.signals.ISignalCallback", (byte) 3);
                }
                m540.b(parcel);
                ((r340) this).I3(h7gVarN3, zzbxrVar, vo40Var);
                parcel2.writeNoException();
                return true;
            case 2:
                h7g h7gVarN4 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                r340 r340Var = (r340) this;
                if (((Boolean) qb40.d.c.a(xa40.o7)).booleanValue()) {
                    MotionEvent motionEvent = (MotionEvent) ngn.E3(h7gVarN4);
                    zzbsv zzbsvVar = r340Var.j;
                    View view = zzbsvVar != null ? zzbsvVar.b : null;
                    int[] iArr = new int[2];
                    if (view != null) {
                        view.getLocationOnScreen(iArr);
                    }
                    r340Var.k = new Point(((int) motionEvent.getRawX()) - iArr[0], ((int) motionEvent.getRawY()) - iArr[1]);
                    if (motionEvent.getAction() == 0) {
                        r340Var.l = r340Var.k;
                    }
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    Point point = r340Var.k;
                    motionEventObtain.setLocation(point.x, point.y);
                    r340Var.e.b.e(motionEventObtain);
                    motionEventObtain.recycle();
                }
                parcel2.writeNoException();
                return true;
            case 3:
                ngn.n3(parcel.readStrongBinder());
                ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 4:
                ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 5:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Uri.CREATOR);
                h7g h7gVarN5 = ngn.n3(parcel.readStrongBinder());
                nl40 nl40VarB4 = ml40.b4(parcel.readStrongBinder());
                m540.b(parcel);
                ((r340) this).g4(arrayListCreateTypedArrayList, h7gVarN5, nl40VarB4, false);
                parcel2.writeNoException();
                return true;
            case 6:
                ArrayList arrayListCreateTypedArrayList2 = parcel.createTypedArrayList(Uri.CREATOR);
                h7g h7gVarN6 = ngn.n3(parcel.readStrongBinder());
                nl40 nl40VarB5 = ml40.b4(parcel.readStrongBinder());
                m540.b(parcel);
                ((r340) this).f4(arrayListCreateTypedArrayList2, h7gVarN6, nl40VarB5, false);
                parcel2.writeNoException();
                return true;
            case 7:
                zzbsv zzbsvVar2 = (zzbsv) m540.a(parcel, zzbsv.CREATOR);
                m540.b(parcel);
                r340 r340Var2 = (r340) this;
                r340Var2.j = zzbsvVar2;
                r340Var2.g.b(1);
                parcel2.writeNoException();
                return true;
            case 8:
                h7g h7gVarN7 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                r340 r340Var3 = (r340) this;
                tp50 tp50Var = r340Var3.H;
                qa40 qa40Var = xa40.i9;
                wa40 wa40Var = qb40.d.c;
                if (((Boolean) wa40Var.a(qa40Var)).booleanValue()) {
                    qa40 qa40Var2 = xa40.f7;
                    if (!((Boolean) wa40Var.a(qa40Var2)).booleanValue()) {
                        r340Var3.e4();
                    }
                    WebView webView = (WebView) ngn.E3(h7gVarN7);
                    if (webView == null) {
                        zvz.T("The webView cannot be null.");
                    } else {
                        np60 np60Var = new np60(webView, tp50Var, qp40.f);
                        webView.addJavascriptInterface(new e9y(webView, r340Var3.e, r340Var3.m, r340Var3.n, r340Var3.f, r340Var3.G, r340Var3.H, np60Var), "gmaSdk");
                        if (((Boolean) wa40Var.a(xa40.s9)).booleanValue()) {
                            g470.A.g.k.incrementAndGet();
                        }
                        if (((Boolean) hc40.a.e()).booleanValue()) {
                            tp50Var.b();
                            if (((Boolean) hc40.b.e()).booleanValue()) {
                                qp40.d.scheduleWithFixedDelay(new rj60(np60Var, (byte) 1), 0L, ((Integer) wa40Var.a(xa40.t9)).intValue(), TimeUnit.MILLISECONDS);
                            }
                        }
                        if (((Boolean) wa40Var.a(qa40Var2)).booleanValue()) {
                            r340Var3.e4();
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 9:
                ArrayList arrayListCreateTypedArrayList3 = parcel.createTypedArrayList(Uri.CREATOR);
                h7g h7gVarN8 = ngn.n3(parcel.readStrongBinder());
                nl40 nl40VarB6 = ml40.b4(parcel.readStrongBinder());
                m540.b(parcel);
                ((r340) this).g4(arrayListCreateTypedArrayList3, h7gVarN8, nl40VarB6, true);
                parcel2.writeNoException();
                return true;
            case 10:
                ArrayList arrayListCreateTypedArrayList4 = parcel.createTypedArrayList(Uri.CREATOR);
                h7g h7gVarN9 = ngn.n3(parcel.readStrongBinder());
                nl40 nl40VarB7 = ml40.b4(parcel.readStrongBinder());
                m540.b(parcel);
                ((r340) this).f4(arrayListCreateTypedArrayList4, h7gVarN9, nl40VarB7, true);
                parcel2.writeNoException();
                return true;
            case 11:
                h7g h7gVarN10 = ngn.n3(parcel.readStrongBinder());
                h7g h7gVarN11 = ngn.n3(parcel.readStrongBinder());
                String string = parcel.readString();
                h7g h7gVarN12 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                r340 r340Var4 = (r340) this;
                w4g w4gVar = r340Var4.F;
                if (((Boolean) qb40.d.c.a(xa40.w9)).booleanValue()) {
                    Context context = (Context) ngn.E3(h7gVarN10);
                    ew7 ew7Var = (ew7) ngn.E3(h7gVarN11);
                    xv7 xv7Var = (xv7) ngn.E3(h7gVarN12);
                    sa50 sa50Var = (sa50) w4gVar.g;
                    if (context == null) {
                        k530.l("App Context parameter is null");
                        return false;
                    }
                    if (TextUtils.isEmpty(string)) {
                        k530.l("Origin parameter is empty or null");
                        return false;
                    }
                    if (ew7Var == null) {
                        k530.l("CustomTabsClient parameter is null");
                        return false;
                    }
                    w4gVar.l = context;
                    w4gVar.c = string;
                    ib40 ib40Var = new ib40(w4gVar, xv7Var, sa50Var);
                    w4gVar.i = ib40Var;
                    gw7 gw7VarC = ew7Var.c(ib40Var);
                    w4gVar.j = gw7VarC;
                    if (gw7VarC == null) {
                        zvz.T("CustomTabsClient failed to create new session.");
                    }
                    p2j.R(sa50Var, "pact_action", new Pair("pe", "pact_init"));
                    if (((Boolean) hc40.c.e()).booleanValue()) {
                        rx60 rx60Var = r340Var4.G;
                        synchronized (rx60Var) {
                            rx60Var.c(true);
                            rx60Var.c(false);
                        }
                    }
                    if (((Boolean) hc40.a.e()).booleanValue()) {
                        r340Var4.H.b();
                    }
                    ngnVar = new ngn((gw7) w4gVar.j);
                } else {
                    ngnVar = new ngn(null);
                }
                parcel2.writeNoException();
                m540.e(parcel2, ngnVar);
                return true;
            default:
                return false;
        }
    }
}
