package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import com.alltrails.alltrails.R;
import com.mapbox.geojson.Point;
import com.mapbox.maps.ImageHolder;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.mapbox.maps.plugin.LocationPuck;
import com.mapbox.maps.plugin.LocationPuck2D;
import com.mapbox.maps.plugin.LocationPuck3D;
import com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettings;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b9j implements d9k, bck, n8i, ui6 {
    public xs2 b;
    public WeakReference c;
    public saj d;
    public paj e;
    public boolean f;
    public final CopyOnWriteArraySet g = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet h = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet i = new CopyOnWriteArraySet();
    public final y8j j = new y8j(this);
    public final z8j k = new z8j(this);
    public final a9j l = new a9j(this);
    public LocationComponentSettings m;

    @Override // defpackage.bck
    public final void a(Style style) {
        style.getClass();
        saj sajVar = this.d;
        if (sajVar != null) {
            sajVar.n.g(style);
            sajVar.d.c = style;
        }
    }

    @Override // defpackage.ui6
    public final void d(Context context, AttributeSet attributeSet, float f) {
        ImageHolder imageHolderFrom;
        ImageHolder imageHolderFrom2;
        ImageHolder imageHolderFrom3;
        LocationPuck locationPuck2D;
        List listX;
        List listX2;
        context.getClass();
        this.c = new WeakReference(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, yvr.a, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        try {
            boolean z = typedArrayObtainStyledAttributes.getBoolean(91, false);
            int i = typedArrayObtainStyledAttributes.getInt(54, -1);
            if (i == 0) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(59, -1);
                Integer numValueOf = Integer.valueOf(resourceId);
                if (resourceId == -1) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    imageHolderFrom = ImageHolder.INSTANCE.from(numValueOf.intValue());
                } else {
                    imageHolderFrom = null;
                }
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(55, -1);
                Integer numValueOf2 = Integer.valueOf(resourceId2);
                if (resourceId2 == -1) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    imageHolderFrom2 = ImageHolder.INSTANCE.from(numValueOf2.intValue());
                } else {
                    imageHolderFrom2 = null;
                }
                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(58, -1);
                Integer numValueOf3 = Integer.valueOf(resourceId3);
                if (resourceId3 == -1) {
                    numValueOf3 = null;
                }
                if (numValueOf3 != null) {
                    imageHolderFrom3 = ImageHolder.INSTANCE.from(numValueOf3.intValue());
                } else {
                    imageHolderFrom3 = null;
                }
                locationPuck2D = new LocationPuck2D(imageHolderFrom, imageHolderFrom2, imageHolderFrom3, typedArrayObtainStyledAttributes.getString(57), typedArrayObtainStyledAttributes.getFloat(56, 1.0f));
            } else if (i != 1) {
                ImageHolder.Companion companion = ImageHolder.INSTANCE;
                locationPuck2D = new LocationPuck2D(companion.from(R.drawable.mapbox_user_icon), z ? companion.from(R.drawable.mapbox_user_bearing_icon) : companion.from(R.drawable.mapbox_user_stroke_icon), z ? companion.from(R.drawable.mapbox_user_stroke_icon) : companion.from(R.drawable.mapbox_user_icon_shadow), 24);
            } else {
                String string = typedArrayObtainStyledAttributes.getString(86);
                if (string == null) {
                    throw new IllegalArgumentException("model-uri must be specified in order to use 3d location puck.");
                }
                List listJ = iz4.j(Float.valueOf(typedArrayObtainStyledAttributes.getFloat(89, 0.0f)), Float.valueOf(typedArrayObtainStyledAttributes.getFloat(88, 0.0f)));
                float f2 = typedArrayObtainStyledAttributes.getFloat(71, 1.0f);
                List listJ2 = iz4.j(Float.valueOf(typedArrayObtainStyledAttributes.getFloat(80, 1.0f)), Float.valueOf(typedArrayObtainStyledAttributes.getFloat(81, 1.0f)), Float.valueOf(typedArrayObtainStyledAttributes.getFloat(82, 1.0f)));
                String string2 = typedArrayObtainStyledAttributes.getString(78);
                List listJ3 = iz4.j(Float.valueOf(typedArrayObtainStyledAttributes.getFloat(84, 0.0f)), Float.valueOf(typedArrayObtainStyledAttributes.getFloat(83, 0.0f)), Float.valueOf(typedArrayObtainStyledAttributes.getFloat(85, 0.0f)));
                List listJ4 = iz4.j(Float.valueOf(typedArrayObtainStyledAttributes.getFloat(75, 0.0f)), Float.valueOf(typedArrayObtainStyledAttributes.getFloat(76, 0.0f)), Float.valueOf(typedArrayObtainStyledAttributes.getFloat(77, 90.0f)));
                boolean z2 = typedArrayObtainStyledAttributes.getBoolean(61, true);
                boolean z3 = typedArrayObtainStyledAttributes.getBoolean(73, true);
                h7l h7lVar = h7l.values()[typedArrayObtainStyledAttributes.getInt(79, h7l.VIEWPORT.ordinal())];
                float f3 = typedArrayObtainStyledAttributes.getFloat(69, 1.0f);
                String string3 = typedArrayObtainStyledAttributes.getString(70);
                String string4 = typedArrayObtainStyledAttributes.getString(72);
                String string5 = typedArrayObtainStyledAttributes.getString(74);
                int color = typedArrayObtainStyledAttributes.getColor(62, Color.parseColor("#ffffff"));
                String string6 = typedArrayObtainStyledAttributes.getString(63);
                float f4 = typedArrayObtainStyledAttributes.getFloat(64, 0.0f);
                String string7 = typedArrayObtainStyledAttributes.getString(65);
                try {
                    String[] stringArray = typedArrayObtainStyledAttributes.getResources().getStringArray(typedArrayObtainStyledAttributes.getResourceId(60, 0));
                    stringArray.getClass();
                    listX = w52.X(stringArray);
                } catch (Exception unused) {
                    listX = y9a.b;
                }
                List list = listX;
                try {
                    String[] stringArray2 = typedArrayObtainStyledAttributes.getResources().getStringArray(typedArrayObtainStyledAttributes.getResourceId(87, 0));
                    stringArray2.getClass();
                    listX2 = w52.X(stringArray2);
                } catch (Exception unused2) {
                    listX2 = y9a.b;
                }
                List list2 = listX2;
                p6l p6lVar = p6l.values()[typedArrayObtainStyledAttributes.getInt(68, p6l.GROUND.ordinal())];
                String string8 = typedArrayObtainStyledAttributes.getString(66);
                if (string8 == null) {
                    string8 = "default";
                }
                locationPuck2D = new LocationPuck3D(string, listJ, f2, listJ2, string2, listJ3, listJ4, z2, z3, h7lVar, f3, string3, string4, string5, color, string6, f4, string7, list, list2, p6lVar, string8, typedArrayObtainStyledAttributes.getString(67));
            }
            x8j x8jVar = new x8j(typedArrayObtainStyledAttributes, f, z);
            d9j d9jVar = new d9j(locationPuck2D);
            x8jVar.invoke(d9jVar);
            LocationComponentSettings locationComponentSettingsA = d9jVar.a();
            typedArrayObtainStyledAttributes.recycle();
            this.m = locationComponentSettingsA;
            if (j().b && this.e == null) {
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                ap8 ap8Var = new ap8(applicationContext);
                LocationComponentSettings locationComponentSettingsJ = j();
                ap8Var.d.l(locationComponentSettingsJ.k ? locationComponentSettingsJ.l : null);
                this.e = ap8Var;
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void e() {
        if (j().b) {
            xs2 xs2Var = this.b;
            if (xs2Var == null) {
                Intrinsics.l("delegateProvider");
                throw null;
            }
            MapboxMap mapboxMap = (MapboxMap) xs2Var.i;
            saj sajVar = this.d;
            if (sajVar != null && sajVar.n.e() && this.f) {
                return;
            }
            saj sajVar2 = this.d;
            if (sajVar2 == null) {
                LocationComponentSettings locationComponentSettingsJ = j();
                WeakReference weakReference = this.c;
                if (weakReference == null) {
                    Intrinsics.l("weakContext");
                    throw null;
                }
                xs2 xs2Var2 = this.b;
                if (xs2Var2 == null) {
                    Intrinsics.l("delegateProvider");
                    throw null;
                }
                String str = j().i;
                String str2 = j().j;
                mapboxMap.getClass();
                c9j c9jVar = new c9j((byte) 0);
                c9jVar.c = mapboxMap;
                c9jVar.d = str;
                c9jVar.e = str2;
                float pixelRatio = mapboxMap.getPixelRatio();
                q3y q3yVar = new q3y();
                q3yVar.b = new ppr(this.k);
                q3yVar.c = new qpr(this.j);
                q3yVar.d = new lpr(this.l);
                q3yVar.e = new rpr(pixelRatio);
                saj sajVar3 = new saj(locationComponentSettingsJ, weakReference, xs2Var2, c9jVar, q3yVar);
                this.d = sajVar3;
                sajVar2 = sajVar3;
            }
            sajVar2.c(mapboxMap);
            saj sajVar4 = this.d;
            if (sajVar4 != null) {
                rpr rprVar = (rpr) sajVar4.e.e;
                if (rprVar.e) {
                    rprVar.d();
                }
            }
            paj pajVar = this.e;
            if (pajVar != null) {
                pajVar.b(this);
            }
            this.f = true;
        }
    }

    @Override // defpackage.d9k
    public final void g(xs2 xs2Var) {
        this.b = xs2Var;
    }

    public final void h() {
        if (j().b && !this.f) {
            WeakReference weakReference = this.c;
            if (weakReference == null) {
                Intrinsics.l("weakContext");
                throw null;
            }
            Context context = (Context) weakReference.get();
            if (context != null) {
                if (this.e == null) {
                    this.e = new ap8(context);
                }
                e();
            }
        }
        boolean z = j().b;
        saj sajVar = this.d;
        if (!z) {
            if (sajVar != null) {
                sajVar.f = true;
                sajVar.n.d();
                q3y q3yVar = sajVar.e;
                ((ppr) q3yVar.b).b();
                ((qpr) q3yVar.c).b();
                ((rpr) q3yVar.e).b();
                ((lpr) q3yVar.d).b();
                sajVar.n.t();
                sajVar.n.r();
            }
            this.d = null;
            paj pajVar = this.e;
            if (pajVar != null) {
                pajVar.a(this);
            }
            this.f = false;
            return;
        }
        if (sajVar != null) {
            LocationComponentSettings locationComponentSettingsJ = j();
            sajVar.a = locationComponentSettingsJ;
            c9j c9jVar = sajVar.d;
            c9jVar.d = locationComponentSettingsJ.i;
            c9jVar.e = locationComponentSettingsJ.j;
            sajVar.n.t();
            sajVar.n.r();
            t9j t9jVarB = sajVar.b(locationComponentSettingsJ);
            sajVar.n = t9jVarB;
            t9jVarB.q(locationComponentSettingsJ.m);
            sajVar.c((MapboxMap) sajVar.c.i);
        }
        paj pajVar2 = this.e;
        ap8 ap8Var = pajVar2 instanceof ap8 ? (ap8) pajVar2 : null;
        if (ap8Var != null) {
            LocationComponentSettings locationComponentSettingsJ2 = j();
            ap8Var.d.l(locationComponentSettingsJ2.k ? locationComponentSettingsJ2.l : null);
        }
    }

    public final LocationComponentSettings j() {
        LocationComponentSettings locationComponentSettings = this.m;
        if (locationComponentSettings != null) {
            return locationComponentSettings;
        }
        Intrinsics.l("internalSettings");
        throw null;
    }

    public final void k(Point[] pointArr, Function1 function1) {
        saj sajVar = this.d;
        if (sajVar != null) {
            sajVar.e((Point[]) Arrays.copyOf(pointArr, pointArr.length), function1);
        }
    }

    public final void l(boolean z) {
        if (j().b != z) {
            d9j d9jVarA = j().a();
            d9jVarA.b = z;
            this.m = d9jVarA.a();
            h();
        }
    }

    @Override // defpackage.n8i
    public final void onStart() {
        e();
    }

    @Override // defpackage.n8i
    public final void onStop() {
        this.f = false;
        saj sajVar = this.d;
        if (sajVar != null) {
            q3y q3yVar = sajVar.e;
            ((ppr) q3yVar.b).b();
            ((qpr) q3yVar.c).b();
            ((rpr) q3yVar.e).b();
            ((lpr) q3yVar.d).b();
        }
        paj pajVar = this.e;
        if (pajVar != null) {
            pajVar.a(this);
        }
    }

    @Override // defpackage.d9k
    public final void c() {
    }

    @Override // defpackage.d9k
    public final void initialize() {
    }
}
