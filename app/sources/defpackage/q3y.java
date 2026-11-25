package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import androidx.work.impl.WorkDatabase_Impl;
import ch.qos.logback.classic.Level;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Point;
import com.mapbox.maps.ImageHolder;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxStyleManager;
import com.mapbox.maps.plugin.LocationPuck2D;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class q3y implements t9j, zd20 {
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public q3y(fcj fcjVar, z9l z9lVar) {
        z9lVar.getClass();
        this.b = fcjVar;
        this.c = z9lVar;
        this.d = fcjVar.b(new s6n(this, (byte) 0));
        this.e = fcjVar.b(new s6n(this, (byte) 1));
    }

    public void A(msq msqVar, boolean z) {
        atq atqVar = (atq) this.e;
        List list = msqVar.a;
        List list2 = list;
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            if (((ssq) list.get(i)).b()) {
                H(msqVar);
                return;
            }
        }
        w4n w4nVar = (w4n) this.b;
        if (w4nVar == null) {
            k530.f("layoutCoordinates not set");
            return;
        }
        t2j.e0(msqVar, w4nVar.V(0L), new d81(this, atqVar, (byte) 17));
        if (((ysq) this.c) == ysq.Dispatching) {
            if (z) {
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((ssq) list.get(i2)).a();
                }
            }
            dyg dygVar = msqVar.b;
            if (dygVar != null) {
                dygVar.c = !atqVar.d;
            }
        }
    }

    public x9l B(jn4 jn4Var, List list) {
        jn4Var.getClass();
        list.getClass();
        return (x9l) ((ybj) this.e).invoke(new t6n(jn4Var, list));
    }

    public o3y C(r830 r830Var) {
        String str = r830Var.a;
        int i = r830Var.b;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        ivt ivtVarA = ivt.a(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        if (str == null) {
            ivtVarA.t(1);
        } else {
            ivtVarA.r0(1, str);
        }
        ivtVarA.p(2, i);
        workDatabase_Impl.b();
        Cursor cursorA0 = khg.A0(workDatabase_Impl, ivtVarA, false);
        try {
            int iU = hzg.u(cursorA0, "work_spec_id");
            int iU2 = hzg.u(cursorA0, "generation");
            int iU3 = hzg.u(cursorA0, "system_id");
            o3y o3yVar = null;
            String string = null;
            if (cursorA0.moveToFirst()) {
                if (!cursorA0.isNull(iU)) {
                    string = cursorA0.getString(iU);
                }
                o3yVar = new o3y(string, cursorA0.getInt(iU2), cursorA0.getInt(iU3));
            }
            return o3yVar;
        } finally {
            cursorA0.close();
            ivtVarA.b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0126 A[Catch: CancellationException -> 0x01b4, TRY_LEAVE, TryCatch #5 {CancellationException -> 0x01b4, blocks: (B:92:0x01a9, B:94:0x01ad, B:97:0x01b7, B:99:0x01bd, B:64:0x0120, B:66:0x0126), top: B:129:0x01a9 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x014b  */
    /* JADX WARN: Code duplicated, block: B:73:0x015b  */
    /* JADX WARN: Code duplicated, block: B:74:0x015c A[Catch: all -> 0x0065, CancellationException -> 0x0068, TryCatch #4 {CancellationException -> 0x0068, blocks: (B:18:0x0060, B:71:0x0153, B:85:0x018d, B:67:0x012d, B:74:0x015c, B:77:0x016c, B:81:0x0180, B:83:0x0184, B:84:0x018b, B:80:0x0175), top: B:127:0x0060, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x016b  */
    /* JADX WARN: Code duplicated, block: B:77:0x016c A[Catch: all -> 0x0065, CancellationException -> 0x0068, TryCatch #4 {CancellationException -> 0x0068, blocks: (B:18:0x0060, B:71:0x0153, B:85:0x018d, B:67:0x012d, B:74:0x015c, B:77:0x016c, B:81:0x0180, B:83:0x0184, B:84:0x018b, B:80:0x0175), top: B:127:0x0060, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0174  */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Code duplicated, block: B:80:0x0175 A[Catch: all -> 0x0065, CancellationException -> 0x0068, TryCatch #4 {CancellationException -> 0x0068, blocks: (B:18:0x0060, B:71:0x0153, B:85:0x018d, B:67:0x012d, B:74:0x015c, B:77:0x016c, B:81:0x0180, B:83:0x0184, B:84:0x018b, B:80:0x0175), top: B:127:0x0060, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0184 A[Catch: all -> 0x0065, CancellationException -> 0x0068, TryCatch #4 {CancellationException -> 0x0068, blocks: (B:18:0x0060, B:71:0x0153, B:85:0x018d, B:67:0x012d, B:74:0x015c, B:77:0x016c, B:81:0x0180, B:83:0x0184, B:84:0x018b, B:80:0x0175), top: B:127:0x0060, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01ad A[Catch: CancellationException -> 0x01b4, TryCatch #5 {CancellationException -> 0x01b4, blocks: (B:92:0x01a9, B:94:0x01ad, B:97:0x01b7, B:99:0x01bd, B:64:0x0120, B:66:0x0126), top: B:129:0x01a9 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01bd A[Catch: CancellationException -> 0x01b4, TRY_LEAVE, TryCatch #5 {CancellationException -> 0x01b4, blocks: (B:92:0x01a9, B:94:0x01ad, B:97:0x01b7, B:99:0x01bd, B:64:0x0120, B:66:0x0126), top: B:129:0x01a9 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [q3y] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x014b -> B:71:0x0153). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x01a7 -> B:86:0x0191). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object D(kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instruction units count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q3y.D(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void E(o3y o3yVar) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((r39) this.c).t(o3yVar);
            workDatabase_Impl.x();
        } finally {
            workDatabase_Impl.t();
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object F(long j, yk6 yk6Var) {
        vj1 vj1Var;
        Object objA;
        long j2;
        if (yk6Var instanceof vj1) {
            vj1Var = (vj1) yk6Var;
            int i = vj1Var.k;
            if ((i & Level.ALL_INT) != 0) {
                vj1Var.k = i - Level.ALL_INT;
            } else {
                vj1Var = new vj1(this, yk6Var);
            }
        } else {
            vj1Var = new vj1(this, yk6Var);
        }
        vj1 vj1Var2 = vj1Var;
        Object obj = vj1Var2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vj1Var2.k;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.b;
            byte b = 1;
            Continuation continuation = null;
            ii1 ii1Var = new ii1(this, j, continuation, b);
            ji1 ji1Var = new ji1(j, this, continuation, b);
            vj1Var2.h = j;
            vj1Var2.k = 1;
            objA = yzaVar.a(ii1Var, ji1Var, vj1Var2);
            if (objA == vo6Var) {
                return vo6Var;
            }
            j2 = j;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = vj1Var2.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return ja10.a;
        }
        if (thB instanceof uj1) {
            y.h("ApiUnblockUserUseCase", "Can't unblock user " + j2 + " if not logged in");
        } else {
            y.b("ApiUnblockUserUseCase", "Failed to unblock user " + j2, thB);
        }
        return ia10.a;
    }

    public void G() {
        if (((l71) this.e) != null) {
            return;
        }
        Object systemService = ((Context) this.b).getSystemService("connectivity");
        systemService.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = l71.d;
        khg.G0();
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).build();
        l71 l71Var = new l71((m71) this.d, (ConnectivityManager) systemService);
        networkRequestBuild.getClass();
        l71Var.a(networkRequestBuild);
        this.e = l71Var;
    }

    public void H(msq msqVar) {
        if (((ysq) this.c) == ysq.Dispatching) {
            w4n w4nVar = (w4n) this.b;
            if (w4nVar == null) {
                k530.f("layoutCoordinates not set");
                return;
            }
            t2j.b0(msqVar, w4nVar.V(0L), new zsq((atq) this.e, (byte) 1));
        }
        this.c = ysq.NotDispatching;
    }

    @Override // defpackage.t9j
    public void a() {
        ((p9j) this.d).r("visibility", new Value("visible"));
    }

    @Override // defpackage.wd20
    public long c(af1 af1Var, af1 af1Var2, af1 af1Var3) {
        int iB = af1Var.b();
        long jMax = 0;
        for (int i = 0; i < iB; i++) {
            jMax = Math.max(jMax, ((c6j) this.b).k(i).e(af1Var.a(i), af1Var2.a(i), af1Var3.a(i)));
        }
        return jMax;
    }

    @Override // defpackage.t9j
    public void d() {
        ((p9j) this.d).r("visibility", new Value("none"));
    }

    @Override // defpackage.t9j
    public boolean e() {
        MapboxStyleManager mapboxStyleManager = (MapboxStyleManager) this.e;
        if (mapboxStyleManager != null) {
            return mapboxStyleManager.styleLayerExists("mapbox-location-indicator-layer");
        }
        return false;
    }

    @Override // defpackage.t9j
    public void f(c9j c9jVar) {
        c9jVar.i((p9j) this.d);
    }

    @Override // defpackage.t9j
    public void g(MapboxStyleManager mapboxStyleManager) {
        this.e = mapboxStyleManager;
        ((p9j) this.d).e = mapboxStyleManager;
    }

    @Override // defpackage.t9j
    public void h(int i, float f, Float f2) {
        p9j p9jVar = (p9j) this.d;
        float[] fArrE = oo3.E(i);
        fArrE[3] = f2.floatValue();
        p9jVar.r("emphasis-circle-radius", new Value(f));
        p9jVar.r("emphasis-circle-color", new Value((List<Value>) oo3.u(fArrE)));
    }

    @Override // defpackage.t9j
    public void i(double d) {
        ((p9j) this.d).r("bearing", new Value(d));
    }

    @Override // defpackage.t9j
    public void l(int i, int i2) {
        float[] fArrE = oo3.E(i);
        float[] fArrE2 = oo3.E(i2);
        ArrayList arrayListU = oo3.u(fArrE);
        ArrayList arrayListU2 = oo3.u(fArrE2);
        p9j p9jVar = (p9j) this.d;
        p9jVar.r("accuracy-radius-color", new Value((List<Value>) arrayListU));
        p9jVar.r("accuracy-radius-border-color", new Value((List<Value>) arrayListU2));
    }

    @Override // defpackage.wd20
    public af1 m(af1 af1Var, af1 af1Var2, af1 af1Var3) {
        af1 af1VarC = (af1) this.e;
        if (af1VarC == null) {
            af1VarC = af1Var3.c();
            this.e = af1VarC;
        }
        int iB = af1VarC.b();
        int i = 0;
        while (true) {
            af1 af1Var4 = (af1) this.e;
            if (i >= iB) {
                if (af1Var4 != null) {
                    return af1Var4;
                }
                Intrinsics.l("endVelocityVector");
                throw null;
            }
            if (af1Var4 == null) {
                Intrinsics.l("endVelocityVector");
                throw null;
            }
            af1Var4.e(i, ((c6j) this.b).k(i).b(af1Var.a(i), af1Var2.a(i), af1Var3.a(i)));
            i++;
        }
    }

    @Override // defpackage.t9j
    public void n(Value value) {
        p9j p9jVar = (p9j) this.d;
        p9jVar.r("shadow-image-size", value);
        p9jVar.r("bearing-image-size", value);
        p9jVar.r("top-image-size", value);
    }

    @Override // defpackage.wd20
    public af1 o(long j, af1 af1Var, af1 af1Var2, af1 af1Var3) {
        af1 af1VarC = (af1) this.d;
        if (af1VarC == null) {
            af1VarC = af1Var3.c();
            this.d = af1VarC;
        }
        int iB = af1VarC.b();
        int i = 0;
        while (true) {
            af1 af1Var4 = (af1) this.d;
            if (i >= iB) {
                if (af1Var4 != null) {
                    return af1Var4;
                }
                Intrinsics.l("velocityVector");
                throw null;
            }
            if (af1Var4 == null) {
                Intrinsics.l("velocityVector");
                throw null;
            }
            long j2 = j;
            af1Var4.e(i, ((c6j) this.b).k(i).d(j2, af1Var.a(i), af1Var2.a(i), af1Var3.a(i)));
            i++;
            j = j2;
        }
    }

    @Override // defpackage.t9j
    public void p(Point point) {
        List listJ = iz4.j(Double.valueOf(point.latitude()), Double.valueOf(point.longitude()), Double.valueOf(0.0d));
        p9j p9jVar = (p9j) this.d;
        listJ.getClass();
        List list = listJ;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new Value(((Number) it.next()).doubleValue()));
        }
        p9jVar.r("location", new Value((List<Value>) arrayList));
    }

    @Override // defpackage.t9j
    public void q(String str) {
        p9j p9jVar = (p9j) this.d;
        if (str == null) {
            str = "";
        }
        p9jVar.r("slot", new Value(str));
    }

    @Override // defpackage.t9j
    public void r() {
        MapboxStyleManager mapboxStyleManager = (MapboxStyleManager) this.e;
        if (mapboxStyleManager != null) {
            mapboxStyleManager.removeStyleLayer((String) ((p9j) this.d).c);
        }
    }

    @Override // defpackage.t9j
    public void s(MapboxStyleManager mapboxStyleManager) {
        mapboxStyleManager.getClass();
        this.e = mapboxStyleManager;
        LocationPuck2D locationPuck2D = (LocationPuck2D) this.b;
        w(mapboxStyleManager, "mapbox-location-top-icon", locationPuck2D.b);
        w(mapboxStyleManager, "mapbox-location-bearing-icon", locationPuck2D.c);
        w(mapboxStyleManager, "mapbox-location-shadow-icon", locationPuck2D.d);
        p9j p9jVar = (p9j) this.d;
        p9jVar.r("top-image", new Value("mapbox-location-top-icon"));
        p9jVar.r("bearing-image", new Value("mapbox-location-bearing-icon"));
        p9jVar.r("shadow-image", new Value("mapbox-location-shadow-icon"));
        p9jVar.r("location-indicator-opacity", new Value(locationPuck2D.f));
    }

    @Override // defpackage.t9j
    public void t() {
        MapboxStyleManager mapboxStyleManager = (MapboxStyleManager) this.e;
        if (mapboxStyleManager != null) {
            mapboxStyleManager.removeStyleImage("mapbox-location-top-icon");
        }
        MapboxStyleManager mapboxStyleManager2 = (MapboxStyleManager) this.e;
        if (mapboxStyleManager2 != null) {
            mapboxStyleManager2.removeStyleImage("mapbox-location-bearing-icon");
        }
        MapboxStyleManager mapboxStyleManager3 = (MapboxStyleManager) this.e;
        if (mapboxStyleManager3 != null) {
            mapboxStyleManager3.removeStyleImage("mapbox-location-shadow-icon");
        }
    }

    @Override // defpackage.wd20
    public af1 u(long j, af1 af1Var, af1 af1Var2, af1 af1Var3) {
        af1 af1VarC = (af1) this.c;
        if (af1VarC == null) {
            af1VarC = af1Var.c();
            this.c = af1VarC;
        }
        int iB = af1VarC.b();
        int i = 0;
        while (true) {
            af1 af1Var4 = (af1) this.c;
            if (i >= iB) {
                if (af1Var4 != null) {
                    return af1Var4;
                }
                Intrinsics.l("valueVector");
                throw null;
            }
            if (af1Var4 == null) {
                Intrinsics.l("valueVector");
                throw null;
            }
            long j2 = j;
            af1Var4.e(i, ((c6j) this.b).k(i).c(j2, af1Var.a(i), af1Var2.a(i), af1Var3.a(i)));
            i++;
            j = j2;
        }
    }

    @Override // defpackage.t9j
    public void v(float f) {
        ((p9j) this.d).r("accuracy-radius", new Value(f));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    public void w(MapboxStyleManager mapboxStyleManager, String str, ImageHolder imageHolder) {
        Integer drawableId;
        Bitmap bitmap;
        Bitmap bitmap2;
        if (imageHolder != null && (bitmap2 = imageHolder.getBitmap()) != null) {
            mapboxStyleManager.addImage(str, bitmap2);
            return;
        }
        Context context = (Context) ((WeakReference) this.c).get();
        if (context == null) {
            MapboxLogger.logE("LocationPuck2D", "Could not set 2D puck image as drawable for " + str + " because there is no Android Context!");
            Unit unit = Unit.a;
            return;
        }
        if (imageHolder != null && (drawableId = imageHolder.getDrawableId()) != null) {
            Drawable drawableQ = cn1.Q(context, drawableId.intValue());
            if (drawableQ == null) {
                bitmap = null;
            } else if (drawableQ instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawableQ).getBitmap();
            } else {
                Drawable.ConstantState constantState = drawableQ.getConstantState();
                if (constantState == null) {
                    bitmap = null;
                } else {
                    Drawable drawableMutate = constantState.newDrawable().mutate();
                    drawableMutate.getClass();
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableMutate.getIntrinsicWidth(), drawableMutate.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.getClass();
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    drawableMutate.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    drawableMutate.draw(canvas);
                    bitmap = bitmapCreateBitmap;
                }
            }
            if ((bitmap != null ? mapboxStyleManager.addImage(str, bitmap) : null) != null) {
                return;
            }
        }
        MapboxLogger.logE("LocationPuck2D", "No image holder data for " + str + '!');
        Unit unit2 = Unit.a;
    }

    public qaz x() {
        return (qaz) ((ov9) this.b).C((String) this.c, (String) this.d, (String) this.e, o42.e);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x0070 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0089  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006e -> B:25:0x0071). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x0050
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object y(defpackage.yk6 r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.c
            zgj r0 = (defpackage.zgj) r0
            java.lang.Object r1 = r11.e
            java.util.LinkedHashSet r1 = (java.util.LinkedHashSet) r1
            boolean r2 = r12 instanceof defpackage.aag
            if (r2 == 0) goto L1b
            r2 = r12
            aag r2 = (defpackage.aag) r2
            int r3 = r2.l
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.l = r3
            goto L20
        L1b:
            aag r2 = new aag
            r2.<init>(r11, r12)
        L20:
            java.lang.Object r12 = r2.j
            vo6 r3 = defpackage.vo6.COROUTINE_SUSPENDED
            int r4 = r2.l
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L3c
            if (r4 != r6) goto L36
            java.lang.String r4 = r2.i
            java.util.Iterator r7 = r2.h
            defpackage.hzg.W(r12)     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lc2
            goto L71
        L34:
            r12 = move-exception
            goto L79
        L36:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r11)
            return r5
        L3c:
            defpackage.hzg.W(r12)
            java.util.List r12 = kotlin.collections.CollectionsKt.M0(r1)
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
            r7 = r12
        L4a:
            boolean r12 = r7.hasNext()
            if (r12 == 0) goto Lc4
            java.lang.Object r12 = r7.next()
            r4 = r12
            java.lang.String r4 = (java.lang.String) r4
            ect r12 = defpackage.gct.c     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lc2
            java.lang.Object r12 = r11.d     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lc2
            va0 r12 = (defpackage.va0) r12     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lc2
            io6 r12 = r12.f     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lc2
            tzf r8 = new tzf     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lc2
            r8.<init>(r11, r4, r5, r6)     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lc2
            r2.h = r7     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lc2
            r2.i = r4     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lc2
            r2.l = r6     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lc2
            java.lang.Object r12 = defpackage.ln1.K0(r12, r8, r2)     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lc2
            if (r12 != r3) goto L71
            return r3
        L71:
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lc2
            r12.getClass()     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lc2
            ect r8 = defpackage.gct.c     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lc2
            goto L81
        L79:
            ect r8 = defpackage.gct.c
            fct r8 = new fct
            r8.<init>(r12)
            r12 = r8
        L81:
            java.lang.Throwable r8 = defpackage.gct.b(r12)
            java.lang.String r9 = "Unable to remove consumed identify file "
            if (r8 == 0) goto L9d
            java.lang.String r10 = ": "
            java.lang.StringBuilder r10 = defpackage.u.u(r9, r4, r10)
            java.lang.String r8 = r8.getMessage()
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            r0.warn(r8)
        L9d:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            boolean r10 = r12 instanceof defpackage.fct
            if (r10 == 0) goto La4
            r12 = r8
        La4:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto Lb0
            r1.remove(r4)
            goto L4a
        Lb0:
            if (r10 != 0) goto L4a
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r9)
            r12.append(r4)
            java.lang.String r12 = r12.toString()
            r0.warn(r12)
            goto L4a
        Lc2:
            r11 = move-exception
            throw r11
        Lc4:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q3y.y(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b0, code lost:
    
        if (y(r1) == r2) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object z(kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.Object r0 = r6.b
            eza r0 = (defpackage.eza) r0
            boolean r1 = r7 instanceof defpackage.bag
            if (r1 == 0) goto L17
            r1 = r7
            bag r1 = (defpackage.bag) r1
            int r2 = r1.j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.j = r2
            goto L1e
        L17:
            bag r1 = new bag
            yk6 r7 = (defpackage.yk6) r7
            r1.<init>(r6, r7)
        L1e:
            java.lang.Object r7 = r1.h
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            int r3 = r1.j
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L3e
            if (r3 == r5) goto L38
            if (r3 != r4) goto L31
            defpackage.hzg.W(r7)
            goto Lb3
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L38:
            defpackage.hzg.W(r7)     // Catch: java.lang.Throwable -> L3c java.util.concurrent.CancellationException -> Lb6
            goto L4f
        L3c:
            r7 = move-exception
            goto L54
        L3e:
            defpackage.hzg.W(r7)
            ect r7 = defpackage.gct.c     // Catch: java.lang.Throwable -> L3c java.util.concurrent.CancellationException -> Lb6
            r1.j = r5     // Catch: java.lang.Throwable -> L3c java.util.concurrent.CancellationException -> Lb6
            r7 = r0
            l91 r7 = (defpackage.l91) r7     // Catch: java.lang.Throwable -> L3c java.util.concurrent.CancellationException -> Lb6
            java.lang.Object r7 = r7.g(r1)     // Catch: java.lang.Throwable -> L3c java.util.concurrent.CancellationException -> Lb6
            if (r7 != r2) goto L4f
            goto Lb2
        L4f:
            kotlin.Unit r7 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L3c java.util.concurrent.CancellationException -> Lb6
            ect r3 = defpackage.gct.c     // Catch: java.lang.Throwable -> L3c java.util.concurrent.CancellationException -> Lb6
            goto L5c
        L54:
            ect r3 = defpackage.gct.c
            fct r3 = new fct
            r3.<init>(r7)
            r7 = r3
        L5c:
            java.lang.Throwable r7 = defpackage.gct.b(r7)
            if (r7 == 0) goto L7b
            boolean r3 = r7 instanceof java.io.FileNotFoundException
            if (r3 == 0) goto L7a
            java.lang.String r7 = r7.getMessage()
            if (r7 == 0) goto L7b
            java.lang.Object r3 = r6.c
            zgj r3 = (defpackage.zgj) r3
            java.lang.String r5 = "Event storage file not found: "
            java.lang.String r7 = r5.concat(r7)
            r3.warn(r7)
            goto L7b
        L7a:
            throw r7
        L7b:
            java.lang.Object r7 = r6.e
            java.util.LinkedHashSet r7 = (java.util.LinkedHashSet) r7
            l91 r0 = (defpackage.l91) r0
            java.util.ArrayList r0 = r0.d()
            java.util.ArrayList r3 = new java.util.ArrayList
            r5 = 10
            int r5 = defpackage.jz4.q(r5, r0)
            r3.<init>(r5)
            java.util.Iterator r0 = r0.iterator()
        L94:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto La7
            java.lang.Object r5 = r0.next()
            r5.getClass()
            java.lang.String r5 = (java.lang.String) r5
            r3.add(r5)
            goto L94
        La7:
            r7.addAll(r3)
            r1.j = r4
            java.lang.Object r6 = r6.y(r1)
            if (r6 != r2) goto Lb3
        Lb2:
            return r2
        Lb3:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        Lb6:
            r6 = move-exception
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q3y.z(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public q3y(c6j c6jVar) {
        this.b = c6jVar;
    }

    public q3y(wbd wbdVar) {
        this(new c6j((Object) wbdVar, (byte) 29));
    }
}
