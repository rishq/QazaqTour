package defpackage;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.HandlerThread;
import android.os.WorkSource;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import com.alltrails.model.rpc.response.ReviewCollectionResponse;
import com.alltrails.model.rpc.response.UserCollectionResponse;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import com.braze.ui.inappmessage.IInAppMessageViewWrapper;
import com.braze.ui.inappmessage.listeners.IWebViewClientStateListener;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Point;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.MapboxStyleManager;
import com.mapbox.maps.QueryRenderedFeaturesCallback;
import com.mapbox.maps.SnapshotCompleteCallback;
import com.mapbox.maps.SnapshotOverlayCallback;
import com.mapbox.maps.SnapshotResultCallback;
import com.mapbox.maps.Snapshotter;
import com.mapbox.maps.StyleLoaded;
import com.mapbox.maps.StyleLoadedCallback;
import com.mapbox.maps.StyleObjectInfo;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v90 implements StyleLoadedCallback, IWebViewClientStateListener, d72, wk6, vpi, q2y, as8, uw3, x3o, pox, OnCompleteListener, Expected.Action, QueryRenderedFeaturesCallback, q96, bux, ifw, uin, rfu, SnapshotCompleteCallback, kv20, il30 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ v90(ba20 ba20Var, UserCollectionResponse userCollectionResponse, String str) {
        this.b = (byte) 24;
        this.c = ba20Var;
        this.e = userCollectionResponse;
        this.d = str;
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        a4e a4eVar = (a4e) this.c;
        Rect rect = (Rect) this.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e;
        view.getClass();
        a4eVar.invoke(view, i530Var, new elg(rect), marginLayoutParams != null ? new dlg(marginLayoutParams) : null);
        return i530Var;
    }

    @Override // defpackage.q2y
    public Object a() {
        kq8 kq8Var = (kq8) this.c;
        qv2 qv2Var = (qv2) this.d;
        ys2 ys2Var = (ys2) this.e;
        tfu tfuVar = kq8Var.d;
        tfuVar.getClass();
        n5r n5rVar = qv2Var.c;
        String str = ys2Var.a;
        String str2 = qv2Var.a;
        if (Log.isLoggable("TRuntime.SQLiteEventStore", 3)) {
            Log.d("TRuntime.SQLiteEventStore", "Storing event with priority=" + n5rVar + ", name=" + str + " for destination " + str2);
        }
        ((Long) tfuVar.c(new f4d(tfuVar, ys2Var, qv2Var, (byte) 2))).getClass();
        kq8Var.a.D(qv2Var, 1, false);
        return null;
    }

    @Override // defpackage.q96
    public void accept(Object obj) {
        kt9 kt9Var = (kt9) this.c;
        ((erk) obj).a(kt9Var.a, (ark) this.d, (jqk) this.e);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0160 A[Catch: all -> 0x0049, TryCatch #0 {all -> 0x0049, blocks: (B:4:0x0019, B:12:0x002d, B:13:0x0047, B:17:0x004c, B:18:0x0055, B:20:0x005b, B:21:0x0075, B:22:0x00db, B:24:0x00e1, B:25:0x00f8, B:27:0x010c, B:29:0x0110, B:30:0x011e, B:31:0x0136, B:33:0x013c, B:35:0x014a, B:37:0x0152, B:41:0x0160, B:43:0x0176, B:45:0x018e, B:46:0x0199, B:47:0x01a9, B:49:0x01af, B:52:0x01c8, B:53:0x01db, B:55:0x01f7, B:57:0x01fb, B:59:0x0201, B:61:0x0216, B:60:0x020c, B:62:0x0221, B:63:0x0242, B:65:0x0248, B:66:0x0258, B:68:0x0270, B:69:0x0277, B:70:0x0283, B:73:0x0286, B:74:0x028c, B:76:0x028e, B:77:0x02a9), top: B:81:0x0019, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0176 A[Catch: all -> 0x0049, TryCatch #0 {all -> 0x0049, blocks: (B:4:0x0019, B:12:0x002d, B:13:0x0047, B:17:0x004c, B:18:0x0055, B:20:0x005b, B:21:0x0075, B:22:0x00db, B:24:0x00e1, B:25:0x00f8, B:27:0x010c, B:29:0x0110, B:30:0x011e, B:31:0x0136, B:33:0x013c, B:35:0x014a, B:37:0x0152, B:41:0x0160, B:43:0x0176, B:45:0x018e, B:46:0x0199, B:47:0x01a9, B:49:0x01af, B:52:0x01c8, B:53:0x01db, B:55:0x01f7, B:57:0x01fb, B:59:0x0201, B:61:0x0216, B:60:0x020c, B:62:0x0221, B:63:0x0242, B:65:0x0248, B:66:0x0258, B:68:0x0270, B:69:0x0277, B:70:0x0283, B:73:0x0286, B:74:0x028c, B:76:0x028e, B:77:0x02a9), top: B:81:0x0019, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x018c  */
    /* JADX WARN: Code duplicated, block: B:88:0x018e A[SYNTHETIC] */
    @Override // defpackage.d72
    /* JADX INFO: renamed from: apply */
    public lpi mo567apply(Object obj) {
        InputConfiguration inputConfiguration;
        Iterator it;
        ueo ueoVarI;
        String str;
        o84 o84Var = (o84) this.c;
        gqv gqvVar = (gqv) this.d;
        CameraDevice cameraDevice = (CameraDevice) this.e;
        List list = (List) obj;
        synchronized (o84Var.b) {
            try {
                int iOrdinal = ((m84) o84Var.l).ordinal();
                if (iOrdinal == 0 || iOrdinal == 7 || iOrdinal == 2) {
                    return new dfg(new IllegalStateException("openCaptureSession() should not be possible in state: " + ((m84) o84Var.l)), (byte) 1);
                }
                if (iOrdinal != 3) {
                    return new dfg(new CancellationException("openCaptureSession() not execute in state: " + ((m84) o84Var.l)), (byte) 1);
                }
                ((HashMap) o84Var.h).clear();
                for (int i = 0; i < list.size(); i++) {
                    ((HashMap) o84Var.h).put((bt8) ((List) o84Var.j).get(i), (Surface) list.get(i));
                }
                o84Var.z(m84.OPENING);
                chj.D("CaptureSession", "Opening capture session.");
                n84 n84Var = new n84(Arrays.asList((n84) o84Var.d, new n84(gqvVar.d, (byte) 1)), (byte) 2);
                y74 y74Var = gqvVar.g;
                d04 d04Var = new d04(y74Var.b, (byte) 11);
                HashSet hashSet = new HashSet();
                zgl.j();
                ArrayList arrayList = new ArrayList();
                yhl.a();
                hashSet.addAll(y74Var.a);
                zgl zglVarK = zgl.k(y74Var.b);
                int i2 = y74Var.c;
                arrayList.addAll(y74Var.e);
                boolean z = y74Var.f;
                f6y f6yVar = y74Var.g;
                ArrayMap arrayMap = new ArrayMap();
                for (String str2 : f6yVar.a.keySet()) {
                    arrayMap.put(str2, f6yVar.a.get(str2));
                    zglVarK = zglVarK;
                }
                zgl zglVar = zglVarK;
                yhl yhlVar = new yhl(arrayMap);
                boolean z2 = y74Var.d;
                HashMap map = new HashMap();
                if (o84Var.a && Build.VERSION.SDK_INT >= 35) {
                    map = o84.e(o84.j(gqvVar.a), (HashMap) o84Var.h);
                }
                ArrayList<ueo> arrayList2 = new ArrayList();
                String str3 = (String) ((lq5) d04Var.c).b(d04.j, null);
                Iterator it2 = gqvVar.a.iterator();
                while (it2.hasNext()) {
                    vu2 vu2Var = (vu2) it2.next();
                    boolean z3 = z;
                    if (o84Var.a) {
                        it = it2;
                        ueoVarI = Build.VERSION.SDK_INT >= 35 ? (ueo) map.get(vu2Var) : null;
                        if (ueoVarI == null) {
                            ueoVarI = o84Var.i(vu2Var, (HashMap) o84Var.h, str3);
                            str = str3;
                            if (((HashMap) o84Var.i).containsKey(vu2Var.a)) {
                                ueoVarI.a.d(((Long) ((HashMap) o84Var.i).get(vu2Var.a)).longValue());
                            }
                        } else {
                            str = str3;
                        }
                        arrayList2.add(ueoVarI);
                        z = z3;
                        it2 = it;
                        str3 = str;
                    } else {
                        it = it2;
                    }
                    if (ueoVarI == null) {
                        ueoVarI = o84Var.i(vu2Var, (HashMap) o84Var.h, str3);
                        str = str3;
                        if (((HashMap) o84Var.i).containsKey(vu2Var.a)) {
                            ueoVarI.a.d(((Long) ((HashMap) o84Var.i).get(vu2Var.a)).longValue());
                        }
                    } else {
                        str = str3;
                    }
                    arrayList2.add(ueoVarI);
                    z = z3;
                    it2 = it;
                    str3 = str;
                }
                boolean z4 = z;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (ueo ueoVar : arrayList2) {
                    if (!arrayList3.contains(((OutputConfiguration) ueoVar.a.a()).getSurface())) {
                        arrayList3.add(((OutputConfiguration) ueoVar.a.a()).getSurface());
                        arrayList4.add(ueoVar);
                    }
                }
                u2y u2yVar = (u2y) o84Var.e;
                int i3 = gqvVar.h;
                u2yVar.e = n84Var;
                jqv jqvVar = new jqv(i3, arrayList4, u2yVar.c, new d24(u2yVar, (byte) 1));
                if (gqvVar.g.c == 5 && (inputConfiguration = gqvVar.i) != null) {
                    jqvVar.a.a.setInputConfiguration((Build.VERSION.SDK_INT >= 31 ? new wmg(new vmg(inputConfiguration)) : new wmg(new umg(inputConfiguration))).a.a);
                }
                try {
                    ArrayList arrayList5 = new ArrayList(hashSet);
                    ebo eboVarI = ebo.i(zglVar);
                    ArrayList arrayList6 = new ArrayList(arrayList);
                    f6y f6yVar2 = f6y.b;
                    ArrayMap arrayMap2 = new ArrayMap();
                    for (String str4 : yhlVar.a.keySet()) {
                        arrayMap2.put(str4, yhlVar.a.get(str4));
                    }
                    CaptureRequest captureRequestY = ml6.y(new y74(arrayList5, eboVarI, i2, z2, arrayList6, z4, new f6y(arrayMap2), null), cameraDevice, (qop) o84Var.s);
                    if (captureRequestY != null) {
                        jqvVar.a.a.setSessionParameters(captureRequestY);
                    }
                    return ((u2y) o84Var.e).m(cameraDevice, jqvVar, (List) o84Var.j);
                } catch (CameraAccessException e) {
                    return new dfg(e, (byte) 1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.as8
    public cqs b(int i, gbz gbzVar, int[] iArr) {
        yr8 yr8Var = (yr8) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        nfg nfgVarS = sfg.s();
        for (int i2 = 0; i2 < gbzVar.a; i2++) {
            nfgVarS.b(new zr8(i, gbzVar, i2, yr8Var, iArr[i2], str, str2));
        }
        return nfgVarS.g();
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0169  */
    /* JADX WARN: Code duplicated, block: B:76:0x0176  */
    /* JADX WARN: Code duplicated, block: B:77:0x017f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0182  */
    /* JADX WARN: Code duplicated, block: B:80:0x018b  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:90:0x0229  */
    /* JADX WARN: Code duplicated, block: B:91:0x023c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0253  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.ifw
    public void c(qew qewVar) throws Throwable {
        Object fctVar;
        Uri uri;
        Location locationV;
        Double dValueOf;
        Double dValueOf2;
        a8k a8kVar;
        pd00 pd00Var;
        v78 v78Var;
        ca20 ca20VarR;
        wq10 wq10VarZ;
        File fileB;
        pd00 trailPhoto;
        Object fctVar2;
        Matrix matrixR0;
        byte b = this.b;
        Object obj = null;
        Object obj2 = this.d;
        Object obj3 = this.e;
        Object obj4 = this.c;
        switch (b) {
            case 18:
                ehs ehsVar = (ehs) obj4;
                Context context = ehsVar.c;
                Uri uri2 = (Uri) obj2;
                b40 b40Var = (b40) obj3;
                ofy ofyVar = ehsVar.g;
                tfj.i(ofyVar.a(), "RecordingPhotoProcessor", fbu.h(uri2, "begin local create of mapPhoto: "), null, 12);
                ehsVar.e.M(uri2, kbq.Map);
                try {
                    ect ectVar = gct.c;
                    try {
                        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri2);
                        if (inputStreamOpenInputStream != null) {
                            try {
                                fctVar2 = BitmapFactory.decodeStream(inputStreamOpenInputStream);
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
                            fctVar2 = null;
                        }
                    } catch (Throwable th3) {
                        ect ectVar2 = gct.c;
                        fctVar2 = new fct(th3);
                    }
                    if (fctVar2 instanceof fct) {
                        fctVar2 = null;
                    }
                    Bitmap bitmap = (Bitmap) fctVar2;
                    if (bitmap != null) {
                        k1b k1bVarA = ehsVar.a(uri2);
                        if (k1bVarA != null && (matrixR0 = gjk.R0(k1bVarA)) != null) {
                            Matrix matrix = !matrixR0.isIdentity() ? matrixR0 : null;
                            if (matrix != null) {
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                                bitmapCreateBitmap.getClass();
                                fctVar = ehsVar.c(uri2, bitmapCreateBitmap);
                                bitmap.recycle();
                                if (fctVar instanceof fct) {
                                    fctVar = null;
                                }
                                uri = (Uri) fctVar;
                                if (uri == null) {
                                    uri = uri2;
                                }
                                locationV = ehsVar.f.v(uri);
                                tfj tfjVarA = ofyVar.a();
                                if (locationV != null) {
                                    dValueOf = Double.valueOf(locationV.getLatitude());
                                } else {
                                    dValueOf = null;
                                }
                                if (locationV != null) {
                                    dValueOf2 = Double.valueOf(locationV.getLongitude());
                                } else {
                                    dValueOf2 = null;
                                }
                                tfj.i(tfjVarA, "RecordingPhotoProcessor", "processed location " + dValueOf + ", " + dValueOf2, null, 12);
                                a8kVar = new a8k();
                                pd00Var = new pd00();
                                v78Var = ehsVar.a;
                                ca20VarR = v78Var.x.r(ehsVar.b.k.n());
                                if (ca20VarR == null) {
                                    wq10VarZ = null;
                                } else {
                                    wq10VarZ = v78Var.z(ca20VarR, false);
                                }
                                pd00Var.setUser(wq10VarZ);
                                a8kVar.setTrailPhoto(pd00Var);
                                a8kVar.setMapLocalId(b40Var.getLocalId());
                                if (locationV != null) {
                                    k8j k8jVar = new k8j();
                                    k8jVar.setLat(locationV.getLatitude());
                                    k8jVar.setLng(locationV.getLongitude());
                                    a8kVar.setLocation(k8jVar);
                                    pd00Var.setLocation(k8jVar);
                                }
                                tfj.i(ofyVar.a(), "RecordingPhotoProcessor", "created new mapPhoto: " + a8kVar, null, 12);
                                fileB = w7.b("atphoto_gallery_map_" + b40Var.getLocalId() + "_" + uri2.hashCode(), uri, context, null);
                                if (fileB == null) {
                                    tfj.k(ofyVar.a(), "RecordingPhotoProcessor", "can't process photo, imageFile not found", null, null, null, 28);
                                } else {
                                    tfj.i(ofyVar.a(), "RecordingPhotoProcessor", rr4.l("copied to ", fileB.getPath()), null, 12);
                                    trailPhoto = a8kVar.getTrailPhoto();
                                    if (trailPhoto != null) {
                                        trailPhoto.setLocalPath(fileB.getAbsolutePath());
                                    }
                                }
                                qewVar.b(a8kVar);
                                return;
                            }
                        }
                        bitmap.recycle();
                    }
                    uri = uri2;
                } catch (Throwable th4) {
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th4);
                }
                if (uri == null) {
                    uri = uri2;
                }
                locationV = ehsVar.f.v(uri);
                tfj tfjVarA2 = ofyVar.a();
                if (locationV != null) {
                    dValueOf = Double.valueOf(locationV.getLatitude());
                } else {
                    dValueOf = null;
                }
                if (locationV != null) {
                    dValueOf2 = Double.valueOf(locationV.getLongitude());
                } else {
                    dValueOf2 = null;
                }
                tfj.i(tfjVarA2, "RecordingPhotoProcessor", "processed location " + dValueOf + ", " + dValueOf2, null, 12);
                a8kVar = new a8k();
                pd00Var = new pd00();
                v78Var = ehsVar.a;
                ca20VarR = v78Var.x.r(ehsVar.b.k.n());
                if (ca20VarR == null) {
                    wq10VarZ = null;
                } else {
                    wq10VarZ = v78Var.z(ca20VarR, false);
                }
                pd00Var.setUser(wq10VarZ);
                a8kVar.setTrailPhoto(pd00Var);
                a8kVar.setMapLocalId(b40Var.getLocalId());
                if (locationV != null) {
                    k8j k8jVar2 = new k8j();
                    k8jVar2.setLat(locationV.getLatitude());
                    k8jVar2.setLng(locationV.getLongitude());
                    a8kVar.setLocation(k8jVar2);
                    pd00Var.setLocation(k8jVar2);
                }
                tfj.i(ofyVar.a(), "RecordingPhotoProcessor", "created new mapPhoto: " + a8kVar, null, 12);
                fileB = w7.b("atphoto_gallery_map_" + b40Var.getLocalId() + "_" + uri2.hashCode(), uri, context, null);
                if (fileB == null) {
                    tfj.k(ofyVar.a(), "RecordingPhotoProcessor", "can't process photo, imageFile not found", null, null, null, 28);
                } else {
                    tfj.i(ofyVar.a(), "RecordingPhotoProcessor", rr4.l("copied to ", fileB.getPath()), null, 12);
                    trailPhoto = a8kVar.getTrailPhoto();
                    if (trailPhoto != null) {
                        trailPhoto.setLocalPath(fileB.getAbsolutePath());
                    }
                }
                qewVar.b(a8kVar);
                return;
            default:
                ba20 ba20Var = (ba20) obj4;
                UserCollectionResponse userCollectionResponse = (UserCollectionResponse) obj3;
                String str = (String) obj2;
                v78 v78Var2 = ba20Var.s;
                if (userCollectionResponse.getUsers() != null && userCollectionResponse.getUsers().size() > 0) {
                    wq10 wq10Var = userCollectionResponse.getUsers().get(0);
                    vax vaxVar = ba20Var.A;
                    wq10Var.getClass();
                    vaxVar.a(wq10Var, v78Var2, ba20Var.u, ba20Var.y);
                    ArrayList arrayListM = v78Var2.m();
                    int iA = rjk.a(jz4.q(10, arrayListM));
                    if (iA < 16) {
                        iA = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                    for (Object obj5 : arrayListM) {
                        linkedHashMap.put(((ggz) obj5).getUid(), obj5);
                    }
                    List<ggz> favoriteActivities = wq10Var.getFavoriteActivities();
                    favoriteActivities.getClass();
                    ArrayList arrayList = new ArrayList();
                    for (ggz ggzVar : favoriteActivities) {
                        ggz ggzVar2 = (ggz) linkedHashMap.get(ggzVar.getUid());
                        ggzVar.setName(ggzVar2 != null ? ggzVar2.getName() : null);
                        arrayList.add(ggzVar);
                    }
                    wq10Var.setFavoriteActivities(arrayList);
                    obj = wq10Var;
                }
                if (obj == null) {
                    qewVar.a(new Throwable("could not process user by ".concat(str)));
                    return;
                } else {
                    qewVar.b(obj);
                    return;
                }
        }
    }

    @Override // defpackage.bux
    public void d(kv2 kv2Var) {
        v4r v4rVar;
        ymg ymgVar = (ymg) this.c;
        k34 k34Var = (k34) this.d;
        cux cuxVar = (cux) this.e;
        u4r u4rVar = (u4r) ymgVar.c;
        chj.D("PreviewView", "Preview transformation info updated. " + kv2Var);
        boolean z = k34Var.g().f() == 0;
        p4r p4rVar = u4rVar.e;
        Size size = cuxVar.b;
        p4rVar.getClass();
        chj.D("PreviewTransform", "Transformation info set: " + kv2Var + ServerSentEventKt.SPACE + size + ServerSentEventKt.SPACE + z);
        p4rVar.b = kv2Var.a;
        p4rVar.c = kv2Var.b;
        int i = kv2Var.c;
        p4rVar.e = i;
        p4rVar.a = size;
        p4rVar.f = z;
        p4rVar.g = kv2Var.d;
        p4rVar.d = kv2Var.e;
        if (i == -1 || ((v4rVar = u4rVar.c) != null && (v4rVar instanceof rvx))) {
            u4rVar.f = true;
        } else {
            u4rVar.f = false;
        }
        u4rVar.a();
    }

    public void e() {
        Runnable runnable = (Runnable) this.c;
        lp00 lp00Var = (lp00) this.d;
        Runnable runnable2 = (Runnable) this.e;
        if (runnable != null) {
            runnable.run();
        } else {
            lp00Var.cancel();
            runnable2.run();
        }
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        ast astVar = (ast) this.c;
        IAllTrailsService.IdArrayRequest idArrayRequest = (IAllTrailsService.IdArrayRequest) this.d;
        List list = (List) this.e;
        new qin(astVar.t.getReviews(idArrayRequest, syx.a).E(tvu.b).w(tvu.c), new bis(new w94(list, (byte) 10), (byte) 11), (byte) 2).r(ReviewCollectionResponse.INSTANCE.getNONE()).h(new b7s(new qks(list, astVar, ihnVar, (byte) 6), (byte) 17), new b7s(new pni(ihnVar, (byte) 12), (byte) 18));
    }

    public void g() {
        BrazeInAppMessageManager.m73displayInAppMessage$lambda7((IInAppMessageViewWrapper) this.c, (BrazeInAppMessageManager) this.d, (Activity) this.e);
    }

    public void h() {
        ymg ymgVar = (ymg) this.c;
        n4r n4rVar = (n4r) this.d;
        k34 k34Var = (k34) this.e;
        AtomicReference atomicReference = ((u4r) ymgVar.c).h;
        do {
            if (atomicReference.compareAndSet(n4rVar, null)) {
                n4rVar.b(t4r.IDLE);
                break;
            }
        } while (atomicReference.get() == n4rVar);
        u5e u5eVar = n4rVar.e;
        if (u5eVar != null) {
            u5eVar.cancel(false);
            n4rVar.e = null;
        }
        k34Var.getCameraState().d(n4rVar);
    }

    @Override // defpackage.kv20
    public void invoke() {
        jv20 jv20Var = (jv20) this.c;
        ev20 ev20Var = (ev20) this.d;
        vie vieVar = (vie) this.e;
        long j = ev20Var.a;
        String str = ev20Var.b;
        String str2 = ev20Var.c;
        String str3 = ev20Var.e;
        g50 g50Var = ev20Var.f;
        Boolean bool = ev20Var.g;
        boolean z = ev20Var.h;
        boolean z2 = ev20Var.i;
        str.getClass();
        str3.getClass();
        jv20Var.T3(new ev20(j, str, str2, vieVar, str3, g50Var, bool, z, z2));
    }

    @Override // defpackage.pox
    public Task k(Object obj) {
        return ((FirebaseMessaging) this.c).lambda$blockingGetToken$13((String) this.d, (tax) this.e, (String) obj);
    }

    @Override // defpackage.wk6
    public Object l(Task task) {
        byte b = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        URL url = null;
        switch (b) {
            case 3:
                ss5 ss5Var = (ss5) obj3;
                Task task2 = (Task) obj2;
                Task task3 = (Task) obj;
                if (!task2.isSuccessful()) {
                    return Tasks.c(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for config update listener connection.", (Throwable) task2.getException()));
                }
                try {
                    if (!task3.isSuccessful()) {
                        return Tasks.c(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for config update listener connection.", (Throwable) task3.getException()));
                    }
                    try {
                        url = new URL(ss5Var.c(ss5Var.l));
                    } catch (MalformedURLException unused) {
                        Log.e("FirebaseRemoteConfig", "URL is malformed");
                    }
                    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                    ss5Var.i(httpURLConnection, (String) task3.getResult(), ((rt2) task2.getResult()).a);
                    return Tasks.d(httpURLConnection);
                } catch (IOException e) {
                    return Tasks.c(new FirebaseRemoteConfigClientException("Failed to open HTTP stream connection", (Throwable) e));
                }
            default:
                hey heyVar = (hey) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                ox50 ox50Var = (ox50) obj;
                if (task.isSuccessful()) {
                    heyVar.d(task.getResult());
                } else if (task.getException() != null) {
                    heyVar.c(task.getException());
                } else if (atomicBoolean.getAndSet(true)) {
                    ((s740) ox50Var.c).a.b(null);
                }
                return Tasks.d(null);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        long jMin;
        q5e q5eVar = (q5e) this.c;
        pbj pbjVar = (pbj) this.d;
        Continuation continuation = (Continuation) this.e;
        task.getClass();
        q5eVar.e();
        FusedLocationProviderClient fusedLocationProviderClientG = q5eVar.g();
        dbj dbjVarA = q5eVar.q.A(pbjVar, q5eVar.f, qbj.Fused);
        long jC = dbjVarA.c();
        long j = 0;
        cn1.o("intervalMillis must be greater than or equal to 0", jC >= 0);
        int gmsPriority = dbjVarA.d().toGmsPriority();
        d8j.X(gmsPriority);
        Long lB = dbjVarA.b();
        if (lB != null) {
            jMin = lB.longValue();
            cn1.o("minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL", jMin == -1 || jMin >= 0);
        } else {
            jMin = -1;
        }
        float fE = dbjVarA.e();
        cn1.o("minUpdateDistanceMeters must be greater than or equal to 0", fE >= 0.0f);
        if (dbjVarA.a() > 0) {
            long jA = dbjVarA.a();
            cn1.o("maxUpdateDelayMillis must be greater than or equal to 0", jA >= 0);
            j = jA;
        }
        if (gmsPriority != 105) {
            jMin = Math.min(jMin, jC);
        }
        LocationRequest locationRequest = new LocationRequest(gmsPriority, jC, jMin, Math.max(j, jC), Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, fE, true, -1L, 0, 0, false, new WorkSource(null), null);
        lj4 lj4Var = q5eVar.r;
        Object value = q5eVar.v.getValue();
        value.getClass();
        lj4Var.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(locationRequest);
        LocationSettingsRequest locationSettingsRequest = new LocationSettingsRequest(arrayList, false, false);
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.a = new fe20(locationSettingsRequest, (byte) 8);
        feyVarBuilder.d = (short) 2426;
        ((z350) value).doRead(feyVarBuilder.a()).addOnSuccessListener(new api(new nwh((Object) lj4Var, (Object) locationRequest, (byte) 22), (byte) 9)).addOnFailureListener(new qoi(lj4Var, locationRequest, (byte) 1));
        fusedLocationProviderClientG.requestLocationUpdates(locationRequest, q5eVar.w, ((HandlerThread) q5eVar.t.getValue()).getLooper()).addOnCompleteListener(new n5e(q5eVar, (byte) 2));
        tfj.b(q5eVar.o.a(), "FusedLocationVendor", "Location tracking status now " + q5eVar.g, null, 12);
        if (continuation != null) {
            ect ectVar = gct.c;
            continuation.resumeWith(Unit.a);
        }
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object obj) {
        byte b = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 13:
                String str = (String) obj;
                str.getClass();
                MapboxLogger.logW("LayerPositionAwareNode", "Failed to move layer " + ((List) obj4) + ".last() to " + ((LayerPosition) obj3) + ": " + str);
                List<StyleObjectInfo> styleLayers = ((MapboxStyleManager) obj2).getStyleManager().getStyleLayers();
                styleLayers.getClass();
                MapboxLogger.logI("LayerPositionAwareNode", "Available layers in style: ".concat(CollectionsKt.b0(styleLayers, "\t ", null, null, zoa.D, 30)));
                break;
            case 22:
                String str2 = (String) obj3;
                Value value = (Value) obj4;
                String str3 = (String) obj;
                str2.getClass();
                value.getClass();
                str3.getClass();
                MapboxLogger.logW("SourceState", "Failed to set source property " + str2 + " as " + value + " on " + ((ntw) obj2).a + ": " + str3);
                break;
            default:
                ofy ofyVar = (ofy) obj4;
                uex uexVar = (uex) obj3;
                String str4 = (String) obj;
                str4.getClass();
                ofyVar.getClass();
                Set setB = luv.b(pfj.a);
                tfj tfjVarA = ofyVar.a();
                String strJ = u.j("Failed to add style image ", uexVar.a, ": ", str4);
                Map mapH = sjk.h(yex.c(uexVar), (Map) obj2);
                if ((4 & 8) != 0) {
                    mapH = aaa.b;
                    mapH.getClass();
                }
                tfjVarA.e("TrailPinStyleImages", strJ, null, mapH, setB);
                break;
        }
    }

    @Override // defpackage.uw3
    public Object u(tw3 tw3Var) {
        ww3 ww3Var = (ww3) this.c;
        dmv dmvVar = (dmv) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ig5 ig5Var = new ig5((Object) ww3Var, (byte) 17);
        k8t k8tVar = tw3Var.c;
        if (k8tVar != null) {
            k8tVar.k(ig5Var, dmvVar);
        }
        ww3Var.k(new b6e(ww3Var, new kx50((Object) tw3Var, (byte) 15), (byte) 0), dmvVar);
        return "surfaceList[" + arrayList + "]";
    }

    public /* synthetic */ v90(fz0 fz0Var, yzi yziVar, jqk jqkVar, IOException iOException, boolean z) {
        this.b = (byte) 5;
        this.c = fz0Var;
        this.d = jqkVar;
        this.e = iOException;
    }

    public /* synthetic */ v90(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ v90(String str, Value value, ntw ntwVar) {
        this.b = (byte) 22;
        this.d = str;
        this.c = value;
        this.e = ntwVar;
    }

    @Override // defpackage.vpi
    public void invoke(Object obj) {
        ((gz0) obj).v((fz0) this.c, (jqk) this.d, (IOException) this.e);
    }

    @Override // com.mapbox.maps.StyleLoadedCallback
    public void run(StyleLoaded styleLoaded) {
        MapboxMap mapboxMap = (MapboxMap) this.c;
        String str = (String) this.d;
        uhl uhlVar = (uhl) this.e;
        styleLoaded.getClass();
        mapboxMap.getStyle(new y90(str, uhlVar));
    }

    @Override // com.mapbox.maps.QueryRenderedFeaturesCallback
    public void run(Expected expected) {
        byte b = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 14:
                MapDisplayFragment.queryMapFeatures$lambda$0((MapDisplayFragment) obj3, (Point) obj2, (Function2) obj, expected);
                break;
            default:
                Snapshotter.start$lambda$17((Snapshotter) obj3, (SnapshotResultCallback) obj2, (SnapshotOverlayCallback) obj, expected);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0036 A[PHI: r6
  0x0036: PHI (r6v9 fdj) = (r6v2 fdj), (r6v3 fdj), (r6v4 fdj), (r6v5 fdj), (r6v6 fdj), (r6v7 fdj) binds: [B:9:0x0034, B:12:0x003e, B:15:0x0047, B:18:0x0050, B:21:0x0059, B:24:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.rfu
    public Object apply(Object obj) {
        tfu tfuVar = (tfu) this.c;
        HashMap map = (HashMap) this.d;
        q3y q3yVar = (q3y) this.e;
        ArrayList arrayList = (ArrayList) q3yVar.c;
        Cursor cursor = (Cursor) obj;
        tfuVar.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            int i = cursor.getInt(1);
            fdj fdjVar = fdj.REASON_UNKNOWN;
            if (i != fdjVar.getNumber()) {
                fdj fdjVar2 = fdj.MESSAGE_TOO_OLD;
                if (i == fdjVar2.getNumber()) {
                    fdjVar = fdjVar2;
                } else {
                    fdjVar2 = fdj.CACHE_FULL;
                    if (i == fdjVar2.getNumber()) {
                        fdjVar = fdjVar2;
                    } else {
                        fdjVar2 = fdj.PAYLOAD_TOO_BIG;
                        if (i == fdjVar2.getNumber()) {
                            fdjVar = fdjVar2;
                        } else {
                            fdjVar2 = fdj.MAX_RETRIES_REACHED;
                            if (i == fdjVar2.getNumber()) {
                                fdjVar = fdjVar2;
                            } else {
                                fdjVar2 = fdj.INVALID_PAYLOD;
                                if (i == fdjVar2.getNumber()) {
                                    fdjVar = fdjVar2;
                                } else {
                                    fdjVar2 = fdj.SERVER_ERROR;
                                    if (i == fdjVar2.getNumber()) {
                                        fdjVar = fdjVar2;
                                    } else {
                                        ut3.j0("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i));
                                    }
                                }
                            }
                        }
                    }
                }
            }
            long j = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(new gdj(j, fdjVar));
        }
        for (Map.Entry entry : map.entrySet()) {
            int i2 = lfj.c;
            new ArrayList();
            arrayList.add(new lfj((String) entry.getKey(), Collections.unmodifiableList((List) entry.getValue())));
        }
        long jA = tfuVar.c.a();
        SQLiteDatabase sQLiteDatabaseA = tfuVar.a();
        sQLiteDatabaseA.beginTransaction();
        try {
            Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
            try {
                cursorRawQuery.moveToNext();
                muy muyVar = new muy(cursorRawQuery.getLong(0), jA);
                cursorRawQuery.close();
                sQLiteDatabaseA.setTransactionSuccessful();
                sQLiteDatabaseA.endTransaction();
                q3yVar.b = muyVar;
                q3yVar.d = new v0f(new iax(tfuVar.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * tfuVar.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), zs2.f.a));
                q3yVar.e = (String) tfuVar.f.get();
                return new hq4((muy) q3yVar.b, Collections.unmodifiableList(arrayList), (v0f) q3yVar.d, (String) q3yVar.e);
            } catch (Throwable th) {
                cursorRawQuery.close();
                throw th;
            }
        } catch (Throwable th2) {
            sQLiteDatabaseA.endTransaction();
            throw th2;
        }
    }
}
