package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.MimeTypeMap;
import androidx.core.content.FileProvider;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.map.MapPageContext;
import com.qazaqtour.qazaqtour.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.n;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailFragment;
import com.qazaqtour.qazaqtour.ui.trail.flyovers.ui.FlyoverArgs;
import com.qazaqtour.qazaqtour.ui.trail.flyovers.ui.b;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.model.MapIdentifier;
import com.mapbox.geojson.LineString;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zx5 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zx5(Uri uri, Function0 function0, wiv wivVar, Context context, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 25;
        this.i = uri;
        this.l = function0;
        this.j = wivVar;
        this.k = context;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        Object obj3 = this.j;
        Object obj4 = this.k;
        switch (b) {
            case 0:
                zx5 zx5Var = new zx5(obj3, obj4, obj2, continuation, (byte) 0);
                zx5Var.i = obj;
                return zx5Var;
            case 1:
                zx5 zx5Var2 = new zx5(obj3, obj4, obj2, continuation, (byte) 1);
                zx5Var2.i = obj;
                return zx5Var2;
            case 2:
                zx5 zx5Var3 = new zx5(obj3, obj4, obj2, continuation, (byte) 2);
                zx5Var3.i = obj;
                return zx5Var3;
            case 3:
                zx5 zx5Var4 = new zx5(obj3, obj4, obj2, continuation, (byte) 3);
                zx5Var4.i = obj;
                return zx5Var4;
            case 4:
                zx5 zx5Var5 = new zx5(obj3, obj4, obj2, continuation, (byte) 4);
                zx5Var5.i = obj;
                return zx5Var5;
            case 5:
                zx5 zx5Var6 = new zx5(obj3, obj4, obj2, continuation, (byte) 5);
                zx5Var6.i = obj;
                return zx5Var6;
            case 6:
                zx5 zx5Var7 = new zx5(obj3, obj4, obj2, continuation, (byte) 6);
                zx5Var7.i = obj;
                return zx5Var7;
            case 7:
                zx5 zx5Var8 = new zx5(obj3, obj4, obj2, continuation, (byte) 7);
                zx5Var8.i = obj;
                return zx5Var8;
            case 8:
                return new zx5((dxc) this.i, (String) obj3, (ArrayList) obj4, (ArrayList) obj2, continuation, (byte) 8);
            case 9:
                return new zx5((b) this.i, (b40) obj3, (x2a) obj4, (n3l) obj2, continuation, (byte) 9);
            case 10:
                return new zx5(this.i, (uqg) obj3, (String) obj4, (grg) obj2, continuation, (byte) 10);
            case 11:
                return new zx5((hpj) this.i, (uhl) obj3, (uhl) obj4, (uhl) obj2, continuation, (byte) 11);
            case 12:
                return new zx5((sfk) this.i, (b40) obj3, (lqc) obj4, (lqc) obj2, continuation, (byte) 12);
            case 13:
                zx5 zx5Var9 = new zx5((Function1) obj3, (j39) obj4, (Function1) obj2, continuation, HttpConstants.CR);
                zx5Var9.i = obj;
                return zx5Var9;
            case 14:
                zx5 zx5Var10 = new zx5(obj3, obj4, obj2, continuation, (byte) 14);
                zx5Var10.i = obj;
                return zx5Var10;
            case 15:
                return new zx5((wkb) this.i, (uhl) obj3, (uhl) obj4, (uhl) obj2, continuation, (byte) 15);
            case 16:
                zx5 zx5Var11 = new zx5(obj3, obj4, obj2, continuation, (byte) 16);
                zx5Var11.i = obj;
                return zx5Var11;
            case 17:
                return new zx5((dzp) this.i, (foj) obj3, (Context) obj4, (uhl) obj2, continuation, (byte) 17);
            case 18:
                return new zx5((String) this.i, (RecordingDetailFragment) obj3, (uhl) obj4, (pow) obj2, continuation, (byte) 18);
            case 19:
                zx5 zx5Var12 = new zx5((Context) obj3, (Function0) obj2, (Function0) obj4, continuation);
                zx5Var12.i = obj;
                return zx5Var12;
            case 20:
                return new zx5((elj) this.i, (Context) obj3, (String) obj4, (String) obj2, continuation, (byte) 20);
            case 21:
                zx5 zx5Var13 = new zx5(obj3, obj4, obj2, continuation, (byte) 21);
                zx5Var13.i = obj;
                return zx5Var13;
            case 22:
                zx5 zx5Var14 = new zx5(obj3, obj4, obj2, continuation, (byte) 22);
                zx5Var14.i = obj;
                return zx5Var14;
            case 23:
                return new zx5((File) this.i, (zxm) obj3, (Bitmap) obj4, (yhu) obj2, continuation, (byte) 23);
            case 24:
                return new zx5((nqu) this.i, (tfg) obj3, (String) obj4, (dol) obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new zx5((Uri) this.i, (Function0) obj2, (wiv) obj3, (Context) obj4, continuation);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                zx5 zx5Var15 = new zx5(this.j, obj4, obj2, continuation, (byte) 26);
                zx5Var15.i = obj;
                return zx5Var15;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                zx5 zx5Var16 = new zx5(obj3, obj4, obj2, continuation, (byte) 27);
                zx5Var16.i = obj;
                return zx5Var16;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new zx5((n) this.i, (y) obj3, (MapIdentifier) obj4, (Context) obj2, continuation, (byte) 28);
            default:
                zx5 zx5Var17 = new zx5(obj3, obj4, this.l, continuation, (byte) 29);
                zx5Var17.i = obj;
                return zx5Var17;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((zx5) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((zx5) create((rg6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((zx5) create((udc) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((zx5) create((dok) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((zx5) create((ng20) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((zx5) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((zx5) create((crs) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((zx5) create((fet) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((zx5) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((zx5) create((g3w) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((zx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v83, types: [java.lang.Object, tab] */
    /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r2v30, types: [y9a] */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v36, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.Double] */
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
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Exception {
        Object fctVar;
        Object fctVar2;
        Object fctVar3;
        ?? arrayList;
        String str;
        List<bci> lineSegments;
        vtq polyline;
        Object value;
        List list;
        int i;
        nqu nquVar;
        bou bouVar;
        MapPageContext mapPageContextJ;
        byte b = this.h;
        byte b2 = 11;
        String str2 = "";
        boolean z = true;
        byte b3 = 3;
        byte b4 = 0;
        ?? r10 = 0;
        Object obj2 = this.j;
        Object obj3 = this.l;
        Object obj4 = this.k;
        switch (b) {
            case 0:
                List list2 = (List) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                fy5 fy5Var = (fy5) obj2;
                fy5Var.m.l(CollectionsKt.F0(22, list2));
                zks zksVar = (zks) obj4;
                if (zksVar.b) {
                    int size = list2.size();
                    d0e d0eVar = fy5Var.c;
                    d0eVar.getClass();
                    cl20 cl20Var = d0eVar.d;
                    ((vx5) d0eVar.c).getClass();
                    vx5 vx5Var = fy5Var.f;
                    yx5 yx5Var = new yx5(fy5Var, size, b4);
                    vx5Var.getClass();
                    cl20Var.b(new wx5(yx5Var, b4));
                    ((Function0) obj3).invoke();
                    zksVar.b = false;
                }
                return Unit.a;
            case 1:
                rg6 rg6Var = (rg6) this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                re6 re6Var = (re6) obj2;
                ld6 ld6Var = (ld6) obj4;
                ji6 ji6VarV6 = re6Var.V6(rg6Var, re6Var.d, ld6Var.d, ld6Var.e, (Context) obj3, re6Var.h, re6Var.K6(rg6Var), re6Var.H.a());
                if (ji6VarV6 == null) {
                    ji6VarV6 = u9a.a;
                }
                return j740.Y(ji6VarV6, ld6Var.c, re6Var.h instanceof pzi);
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Uri uri = (Uri) obj4;
                Uri uriD = lm6.d(uri);
                Application application = (Application) ((lm6) obj2).b;
                File file = new File(application.getCacheDir(), "metadata-toolbox");
                file.mkdirs();
                String str3 = (String) obj3;
                String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(application.getContentResolver().getType(uri));
                if (extensionFromMimeType == null) {
                    extensionFromMimeType = "jpg";
                }
                File file2 = new File(file, d6e.o(str3, ".", extensionFromMimeType));
                try {
                    ect ectVar = gct.c;
                    InputStream inputStreamOpenInputStream = application.getContentResolver().openInputStream(uriD);
                    if (inputStreamOpenInputStream == null) {
                        throw new IllegalStateException(("Cannot open input stream for image uri " + uriD).toString());
                    }
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        try {
                            jq6.u(inputStreamOpenInputStream, fileOutputStream);
                            fileOutputStream.close();
                            inputStreamOpenInputStream.close();
                            boolean z2 = !Intrinsics.f(uriD, uri);
                            if (application.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") != 0) {
                                z = false;
                            }
                            fctVar = new im6(file2, z2, z);
                            Throwable thB = gct.b(fctVar);
                            if (thB != null && (thB instanceof CancellationException)) {
                                throw thB;
                            }
                            if (gct.b(fctVar) != null) {
                                file2.delete();
                            }
                            return new gct(fctVar);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                vbh.o(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            vbh.o(inputStreamOpenInputStream, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th5);
                }
                break;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Application application2 = ((vm6) obj2).a;
                File file3 = new File(application2.getFilesDir(), "review-videos");
                file3.mkdirs();
                String str4 = (String) obj4;
                Uri uri2 = (Uri) obj3;
                String extensionFromMimeType2 = MimeTypeMap.getSingleton().getExtensionFromMimeType(application2.getContentResolver().getType(uri2));
                if (extensionFromMimeType2 == null) {
                    extensionFromMimeType2 = "mp4";
                }
                File file4 = new File(file3, d6e.o(str4, ".", extensionFromMimeType2));
                try {
                    ect ectVar3 = gct.c;
                    InputStream inputStreamOpenInputStream2 = application2.getContentResolver().openInputStream(uri2);
                    if (inputStreamOpenInputStream2 == null) {
                        throw new IllegalStateException(("Cannot open input stream for video uri " + uri2).toString());
                    }
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file4);
                        try {
                            jq6.u(inputStreamOpenInputStream2, fileOutputStream2);
                            fileOutputStream2.close();
                            inputStreamOpenInputStream2.close();
                            fctVar2 = file4;
                            Throwable thB2 = gct.b(fctVar2);
                            if (thB2 != null && (thB2 instanceof CancellationException)) {
                                throw thB2;
                            }
                            if (gct.b(fctVar2) != null) {
                                file4.delete();
                            }
                            return new gct(fctVar2);
                        } catch (Throwable th6) {
                            try {
                                throw th6;
                            } catch (Throwable th7) {
                                vbh.o(fileOutputStream2, th6);
                                throw th7;
                            }
                        }
                    } catch (Throwable th8) {
                        try {
                            throw th8;
                        } catch (Throwable th9) {
                            vbh.o(inputStreamOpenInputStream2, th8);
                            throw th9;
                        }
                    }
                } catch (Throwable th10) {
                    ect ectVar4 = gct.c;
                    fctVar2 = new fct(th10);
                }
                break;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                to6 to6Var = (to6) this.i;
                yo6 yo6Var = yo6.UNDISPATCHED;
                wsq wsqVar = (wsq) obj2;
                ln1.f0(to6Var, null, yo6Var, new nn6(wsqVar, (aky) obj4, r10, b4), 1);
                ln1.f0(to6Var, null, yo6Var, new l26(wsqVar, (lly) obj3, (Continuation) r10, b2), 1);
                return Unit.a;
            case 5:
                to6 to6Var2 = (to6) this.i;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                List listJ = iz4.j(jt7.RoutePreview, jt7.PhotoTour);
                n640 n640Var = (n640) obj2;
                tfg tfgVar = (tfg) obj4;
                it7 it7Var = (it7) obj3;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, listJ));
                Iterator it = listJ.iterator();
                while (it.hasNext()) {
                    arrayList2.add(ln1.i(to6Var2, null, new s36((Object) n640Var, (Object) tfgVar, (Object) it7Var, it.next(), (Continuation) null, (byte) 7), 3));
                }
                return arrayList2;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                iw8 iw8Var = (iw8) obj2;
                nhy nhyVar = (nhy) obj4;
                InputStream inputStream = (InputStream) obj3;
                try {
                    ect ectVar5 = gct.c;
                    Serializable serializableB = koe.b(iw8Var.e, nhyVar);
                    if (serializableB instanceof fct) {
                        serializableB = null;
                    }
                    String str5 = (String) serializableB;
                    if (str5 != null) {
                        try {
                            File file5 = new File(str5);
                            FileOutputStream fileOutputStream3 = new FileOutputStream(file5);
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i2 = inputStream.read(bArr);
                                    if (i2 != -1) {
                                        fileOutputStream3.write(bArr, 0, i2);
                                    } else {
                                        fileOutputStream3.flush();
                                        fileOutputStream3.close();
                                        inputStream.close();
                                        fctVar3 = file5;
                                    }
                                    try {
                                        throw th;
                                    } catch (Throwable th11) {
                                        vbh.o(inputStream, th);
                                        throw th11;
                                    }
                                }
                            } catch (Throwable th12) {
                                try {
                                    throw th12;
                                } catch (Throwable th13) {
                                    vbh.o(fileOutputStream3, th12);
                                    throw th13;
                                }
                            }
                        } catch (Throwable th14) {
                            throw th14;
                        }
                    }
                    fctVar3 = null;
                } catch (Throwable th15) {
                    ect ectVar6 = gct.c;
                    fctVar3 = new fct(th15);
                }
                Throwable thB3 = gct.b(fctVar3);
                if (thB3 == null) {
                    return (File) fctVar3;
                }
                tfj.h(iw8Var.c.a(), "ARFinder-DEM--DemTerrainRepositoryImpl", "Problem getting response png file", thB3, null, null, 24);
                return null;
            case 7:
                udc udcVar = (udc) this.i;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (udcVar != null) {
                    if (udcVar instanceof rdc) {
                        ((Function1) obj2).invoke(((rdc) udcVar).a);
                    } else if (udcVar instanceof sdc) {
                        Context context = (Context) obj4;
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(u.j("https://play.google.com/store/account/subscriptions?sku=", ((sdc) udcVar).a, "&package=", context.getPackageName()))));
                    } else if (udcVar instanceof tdc) {
                        ((uhl) obj3).setValue(Boolean.TRUE);
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 8:
                String str6 = (String) obj2;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dxc dxcVar = (dxc) this.i;
                zgj zgjVar = dxcVar.e;
                if (zgjVar != null) {
                    zgjVar.debug("--> remove file: " + CollectionsKt.G0(2, StringsKt__StringsKt.split$default(str6, new String[]{"-"}, false, 0, 6, null)) + ", dropped events: " + ((ArrayList) obj4).size() + ", retry events: " + ((ArrayList) obj3).size());
                }
                l91 l91Var = (l91) dxcVar.a;
                l91Var.getClass();
                l91Var.d.h(str6);
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                b bVar = (b) this.i;
                ?? r0 = bVar.e;
                x2a x2aVar = (x2a) obj4;
                n3l n3lVar = (n3l) obj3;
                r0.getClass();
                xwt xwtVar = (xwt) CollectionsKt.firstOrNull(((b40) obj2).getRoutes());
                Continuation continuation = null;
                if (xwtVar == null || (lineSegments = xwtVar.getLineSegments()) == null) {
                    arrayList = y9a.b;
                } else {
                    arrayList = new ArrayList();
                    for (bci bciVar : lineSegments) {
                        LineString lineStringDecodeToLineString = (bciVar == null || (polyline = bciVar.getPolyline()) == null) ? null : iuq.decodeToLineString(polyline);
                        if (lineStringDecodeToLineString != null) {
                            arrayList.add(lineStringDecodeToLineString);
                        }
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = ((Iterable) arrayList).iterator();
                while (it2.hasNext()) {
                    oz4.w(arrayList3, ((LineString) it2.next()).coordinates());
                }
                LineString lineStringQ = s7j.Q(arrayList3);
                hjd hjdVarH = lineStringQ != null ? r0.h(lineStringQ, arrayList, x2aVar, n3lVar) : null;
                FlyoverArgs flyoverArgsF6 = bVar.F6();
                if (flyoverArgsF6 == null) {
                    str = "";
                } else if (flyoverArgsF6 instanceof FlyoverArgs.Trail) {
                    str = ((FlyoverArgs.Trail) flyoverArgsF6).c;
                } else if (flyoverArgsF6 instanceof FlyoverArgs.CustomRoute) {
                    str = ((FlyoverArgs.CustomRoute) flyoverArgsF6).c;
                } else {
                    if (!(flyoverArgsF6 instanceof FlyoverArgs.TemporaryCustomRoute)) {
                        k530.a();
                        return null;
                    }
                    str = ((FlyoverArgs.TemporaryCustomRoute) flyoverArgsF6).c;
                }
                FlyoverArgs flyoverArgsF7 = bVar.F6();
                if (flyoverArgsF7 != null) {
                    if (flyoverArgsF7 instanceof FlyoverArgs.Trail) {
                        str2 = ((FlyoverArgs.Trail) flyoverArgsF7).d;
                    } else if (flyoverArgsF7 instanceof FlyoverArgs.CustomRoute) {
                        str2 = ((FlyoverArgs.CustomRoute) flyoverArgsF7).d;
                    } else {
                        if (!(flyoverArgsF7 instanceof FlyoverArgs.TemporaryCustomRoute)) {
                            k530.a();
                            return null;
                        }
                        str2 = ((FlyoverArgs.TemporaryCustomRoute) flyoverArgsF7).d;
                    }
                }
                f04 f04VarB6 = bVar.B6(str, str2);
                if (hjdVarH != null) {
                    ln1.f0(a930.G(bVar), null, null, new snc(bVar, hjdVarH, f04VarB6, continuation, (byte) 3), 3);
                } else {
                    mr4 mr4VarG = a930.G(bVar);
                    ijc ijcVar = bVar.k;
                    ijcVar.getClass();
                    ijc.f(ijcVar, mr4VarG, gld.a);
                    bVar.K6(mr4VarG, false);
                }
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Object obj5 = this.i;
                uqg uqgVar = (uqg) obj2;
                String str7 = (String) obj4;
                grg grgVar = (grg) obj3;
                Throwable thB4 = gct.b(obj5);
                if (thB4 == null) {
                    uqgVar.I6(false);
                    dpg dpgVar = uqgVar.h;
                    String str8 = grgVar.c;
                    dpgVar.getClass();
                    Activity activity = dpgVar.a;
                    str7.getClass();
                    str8.getClass();
                    d0f.V0(activity, null, null, null, new lie(activity).c((Uri) obj5, str8, str7), new cpg(b4), new alg(b3), 14);
                } else {
                    uqgVar.I6(false);
                    tfj.k(uqgVar.k, "InspirationalContentViewModel", d6e.i(grgVar.a, "failed to share challenge link with image. Challenge Id: "), thB4, null, null, 24);
                    uqgVar.h.a(str7);
                }
                return Unit.a;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                mpj mpjVar = (mpj) ((nqw) ((hpj) this.i).c).getValue();
                if (mpjVar != null) {
                    uhl uhlVar = (uhl) obj4;
                    uhl uhlVar2 = (uhl) obj3;
                    boolean zBooleanValue = mpjVar.a;
                    boolean zBooleanValue2 = mpjVar.b;
                    Boolean bool = (Boolean) ((uhl) obj2).getValue();
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                    Boolean bool2 = (Boolean) uhlVar.getValue();
                    if (bool2 != null) {
                        zBooleanValue2 = bool2.booleanValue();
                    }
                    uhlVar2.setValue(new mpj(zBooleanValue, zBooleanValue2));
                }
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                p8b p8bVar = ((sfk) this.i).E;
                b40 b40Var = (b40) obj2;
                String dataUid = b40Var.getDataUid();
                long remoteId = b40Var.getRemoteId();
                double dDistanceInMiles = i50.distanceInMiles(b40Var);
                String name = b40Var.getName();
                lqc lqcVar = (lqc) obj4;
                lqc lqcVar2 = (lqc) obj3;
                p8bVar.getClass();
                dataUid.getClass();
                p8bVar.a.b(new krm(name, dataUid, String.valueOf(remoteId), lqcVar2 != null ? Double.valueOf(lqcVar2.a) : 0, Double.valueOf(dDistanceInMiles), lqcVar != null ? Double.valueOf(lqcVar.a) : null));
                return Unit.a;
            case 13:
                dok dokVar = (dok) this.i;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((Function1) obj2).invoke(new fp9(((j39) obj4).p0(dokVar.a)));
                ((Function1) obj3).invoke(dokVar);
                return Unit.a;
            case 14:
                ng20 ng20Var = (ng20) this.i;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = ((xil) obj2).c;
                String str9 = (String) obj4;
                File file6 = (File) obj3;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, sjk.i((Map) value, new Pair(new vi20(str9), new be(file6, ng20Var)))));
                return Unit.a;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                wkb wkbVar = (wkb) this.i;
                if (wkbVar == null || !((wkbVar instanceof ukb) || (wkbVar instanceof vkb))) {
                    k530.a();
                    return null;
                }
                vkb vkbVar = wkbVar instanceof vkb ? (vkb) wkbVar : null;
                ((uhl) obj3).setValue(Boolean.valueOf(((Boolean) ((uhl) obj2).getValue()).booleanValue() && ((Boolean) ((uhl) obj4).getValue()).booleanValue() && (((vkbVar == null || (list = vkbVar.a) == null) ? 0 : list.size()) > 1)));
                return Unit.a;
            case 16:
                ghl ghlVar = (ghl) this.i;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                String str10 = (String) obj4;
                List listI = etp.i(ghlVar, str10);
                String str11 = (String) obj3;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj6 : listI) {
                    if (!Intrinsics.f(((nsp) obj6).a, str11)) {
                        arrayList4.add(obj6);
                    }
                }
                d0r d0rVarH = etp.h(str10);
                if (arrayList4.isEmpty()) {
                    ghlVar.d(d0rVarH);
                } else {
                    t8h t8hVar = u8h.d;
                    t8hVar.getClass();
                    ghlVar.f(d0rVarH, t8hVar.c(new a52(nsp.Companion.serializer(), (byte) 0), arrayList4));
                }
                return Unit.a;
            case 17:
                dzp dzpVar = (dzp) this.i;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((Boolean) ((uhl) obj3).getValue()).booleanValue()) {
                    dzpVar.f.a.b(new myz(dzpVar.h));
                    Context context2 = (Context) obj4;
                    context2.getClass();
                    ((foj) obj2).a(((car) dzpVar.d).b(context2, UpsellTrigger.Feature.Paywall.PermitDetailsCta), null);
                }
                return Unit.a;
            case 18:
                String str12 = (String) this.i;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                cv5 cv5Var = RecordingDetailFragment.P;
                if (((jbs) ((uhl) obj4).getValue()) != null && str12 != null) {
                    ln1.f0(vbh.B(((RecordingDetailFragment) obj2).getLifecycle()), null, null, new riq(obj3, (Object) str12, (Continuation) r10, (byte) 14), 3);
                }
                return Unit.a;
            case 19:
                crs crsVar = (crs) this.i;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (crsVar instanceof zqs) {
                    Context context3 = (Context) obj2;
                    String string = context3.getString(((zqs) crsVar).a);
                    string.getClass();
                    l3j.M(context3, Uri.parse(string), 60);
                } else if (Intrinsics.f(crsVar, ars.a)) {
                    ((Function0) obj3).invoke();
                } else {
                    if (!Intrinsics.f(crsVar, brs.a)) {
                        k530.a();
                        return null;
                    }
                    ((Function0) obj4).invoke();
                }
                return Unit.a;
            case 20:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                for (aqd aqdVar : ((elj) this.i).f.values()) {
                    Context context4 = (Context) obj2;
                    aqdVar.getClass();
                    try {
                        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context4.getAssets(), d6e.o((String) obj4, aqdVar.a, (String) obj3));
                        try {
                            typefaceCreateFromAsset.getClass();
                            String str13 = aqdVar.c;
                            str13.getClass();
                            boolean zL = StringsKt.L(str13, "Italic", false);
                            boolean zL2 = StringsKt.L(str13, "Bold", false);
                            if (zL && zL2) {
                                i = 3;
                            } else if (zL) {
                                i = 2;
                            } else {
                                i = zL2 ? 1 : 0;
                            }
                            if (typefaceCreateFromAsset.getStyle() != i) {
                                typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i);
                            }
                            aqdVar.d = typefaceCreateFromAsset;
                        } catch (Exception unused) {
                            ygj.a.getClass();
                            h82 h82Var = fnh.a;
                        }
                    } catch (Exception unused2) {
                        ygj.a.getClass();
                        h82 h82Var2 = fnh.a;
                    }
                }
                return Unit.a;
            case 21:
                fet fetVar = (fet) this.i;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tmt tmtVar = (tmt) obj2;
                emt emtVar = (emt) tmtVar.U4().b.get(new Long(fetVar.getRemoteId()));
                if (emtVar != null) {
                    return emtVar;
                }
                tmtVar.c.I4(new wbl(tmtVar, (omt) obj4, fetVar, (Context) obj3, (byte) 15));
                Object obj7 = tmtVar.U4().b.get(new Long(fetVar.getRemoteId()));
                obj7.getClass();
                return (emt) obj7;
            case 22:
                to6 to6Var3 = (to6) this.i;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ArrayList arrayListR0 = CollectionsKt.R0((List) obj2, 10, 10, true);
                siv sivVar = (siv) obj4;
                c0u c0uVar = (c0u) obj3;
                ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayListR0));
                Iterator it3 = arrayListR0.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(ln1.f0(to6Var3, null, null, new x61((Object) sivVar, (Object) c0uVar, it3.next(), (Continuation) null, (byte) 12), 3));
                }
                return arrayList5;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                File file7 = (File) this.i;
                y.e("SaveShareablePhotoUseCase", "MergeImages - Saving shareable photo to file: " + file7.getAbsolutePath());
                FileOutputStream fileOutputStream4 = new FileOutputStream(file7);
                try {
                    ((Bitmap) obj4).compress(((yhu) obj3).getCompressFormat(), 100, fileOutputStream4);
                    fileOutputStream4.flush();
                    fileOutputStream4.getFD().sync();
                    Unit unit = Unit.a;
                    fileOutputStream4.close();
                    y.e("SaveShareablePhotoUseCase", "MergeImages - getting URI for file: " + file7.getAbsolutePath());
                    Uri uriC = FileProvider.c((Application) ((zxm) obj2).c, "com.qazaqtour.qazaqtour.provider", file7);
                    y.e("SaveShareablePhotoUseCase", "MergeImages - URI for file: " + uriC);
                    return uriC;
                } catch (Throwable th16) {
                    try {
                        throw th16;
                    } catch (Throwable th17) {
                        vbh.o(fileOutputStream4, th16);
                        throw th17;
                    }
                }
            case 24:
                String str14 = (String) obj4;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                nqu nquVar2 = (nqu) this.i;
                tfg tfgVar2 = (tfg) obj2;
                if (!tfgVar2.b.contains(nquVar2)) {
                    nquVar2 = null;
                }
                if (nquVar2 == null) {
                    nquVar2 = (nqu) CollectionsKt.U(tfgVar2);
                }
                if (Intrinsics.f(str14, "saved/lists")) {
                    nquVar = nqu.Lists;
                } else if (Intrinsics.f(str14, "saved/downloaded_maps")) {
                    nquVar = nqu.DownloadedMaps;
                } else if (Intrinsics.f(str14, "saved/parks")) {
                    nquVar = nqu.Parks;
                } else if (Intrinsics.f(str14, "saved/areas")) {
                    nquVar = nqu.Areas;
                } else if (Intrinsics.f(str14, "saved/downloads")) {
                    nquVar = nqu.SavedTabDownloads;
                } else {
                    nquVar = Intrinsics.f(str14, "saved/invites") ? nqu.Invites : null;
                }
                if (str14 != null && nquVar2 != nquVar) {
                    dol dolVar = (dol) obj3;
                    nquVar2.getClass();
                    switch (vnu.a[nquVar2.ordinal()]) {
                        case 1:
                        case 7:
                        case 8:
                            bouVar = ynu.a;
                            break;
                        case 2:
                            bouVar = wnu.a;
                            break;
                        case 3:
                            bouVar = znu.a;
                            break;
                        case 4:
                            bouVar = unu.a;
                            break;
                        case 5:
                            bouVar = aou.a;
                            break;
                        case 6:
                            bouVar = xnu.a;
                            break;
                        default:
                            k530.a();
                            return null;
                    }
                    String strA = bouVar.a();
                    wl wlVar = new wl(tfgVar2, b2);
                    dolVar.getClass();
                    dolVar.b.A(strA, wlVar);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Function0 function0 = (Function0) obj3;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Uri uri3 = (Uri) this.i;
                if (uri3 != null) {
                    wiv wivVar = (wiv) obj2;
                    Context context5 = (Context) obj4;
                    String str15 = wiv.h;
                    try {
                        context5.startActivity(Intent.createChooser(wivVar.a(uri3), wivVar.a.getResources().getString(R.string.send_mail)));
                    } catch (ActivityNotFoundException e) {
                        tfj.k(wivVar.d.a(), "SendAtzipFile", "No activity available to send atzip", e, null, null, 24);
                        function0.invoke();
                    }
                    break;
                } else {
                    function0.invoke();
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ghl ghlVar2 = (ghl) this.i;
                d0r d0rVar = (d0r) obj4;
                if (obj2 != null) {
                    ghlVar2.e(d0rVar, obj2);
                } else {
                    ghlVar2.d(d0rVar);
                }
                d0r d0rVar2 = dvv.c;
                ((dvv) obj3).c(ghlVar2);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                g3w g3wVar = (g3w) this.i;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((mxt) obj2).u((mk1) obj4, g3wVar, (hd30) obj3);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                y yVar = (y) obj2;
                MapIdentifier mapIdentifier = (MapIdentifier) obj4;
                Object obj8 = (Context) obj3;
                yVar.getClass();
                mapIdentifier.getClass();
                obj8.getClass();
                if (yVar.F("MapLayerMenuSheetFragment") == null) {
                    MapOptionsArgs.MapDetailArgs mapDetailArgs = new MapOptionsArgs.MapDetailArgs(y9a.b, false, false);
                    MapOptionsArgs.MapTypeArgs mapTypeArgs = new MapOptionsArgs.MapTypeArgs(mapIdentifier, "");
                    f0k f0kVar = obj8 instanceof f0k ? (f0k) obj8 : null;
                    if (f0kVar == null || (mapPageContextJ = f0kVar.getA2()) == null) {
                        mapPageContextJ = MapPageContext.Unknown;
                    }
                    MapOptionsArgs mapOptionsArgs = new MapOptionsArgs(true, false, mapDetailArgs, mapTypeArgs, false, false, false, mapPageContextJ, null, false);
                    a aVar = new a(yVar);
                    MapLayerMenuSheetFragment mapLayerMenuSheetFragment = new MapLayerMenuSheetFragment();
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("ShowMapOptionsArgs", mapOptionsArgs);
                    mapLayerMenuSheetFragment.setArguments(bundle);
                    aVar.j(android.R.id.content, mapLayerMenuSheetFragment, "MapLayerMenuSheetFragment", 1);
                    aVar.d("MapLayerMenuSheetFragment");
                    aVar.h(true, true);
                }
                return Unit.a;
            default:
                to6 to6Var4 = (to6) this.i;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hgw hgwVar = (hgw) obj2;
                int iIndexOf = ((tfg) obj4).indexOf(obj3);
                hgwVar.getClass();
                to6Var4.getClass();
                ln1.f0(to6Var4, null, null, new ggw(iIndexOf, hgwVar, null), 3);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zx5(Context context, Function0 function0, Function0 function1, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 19;
        this.j = context;
        this.l = function0;
        this.k = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zx5(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
        this.l = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zx5(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
    }
}
