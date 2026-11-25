package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.y;
import ch.qos.logback.core.joran.action.Action;
import com.qazaqtour.model.MapIdentifier;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ba2 extends lwx implements Function1 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public Object j;
    public Object k;
    public Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba2(da2 da2Var, MapIdentifier mapIdentifier, l8i l8iVar, y yVar, Activity activity, Function1 function1, cm9 cm9Var, Function0 function0, Continuation continuation) {
        super(1, continuation);
        this.j = da2Var;
        this.k = mapIdentifier;
        this.l = l8iVar;
        this.m = yVar;
        this.n = activity;
        this.o = function1;
        this.p = cm9Var;
        this.q = function0;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        Object obj = this.q;
        Object obj2 = this.p;
        Object obj3 = this.o;
        Object obj4 = this.n;
        Object obj5 = this.m;
        switch (b) {
            case 0:
                return new ba2((da2) this.j, (MapIdentifier) this.k, (l8i) this.l, (y) obj5, (Activity) obj4, (Function1) obj3, (cm9) obj2, (Function0) obj, continuation);
            default:
                return new ba2((laz) obj5, (File) obj4, (Context) obj3, (Uri) obj2, (euw) obj, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((ba2) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objG;
        usk uskVarS;
        usk uskVarS2;
        usk uskVarS3;
        lvw lvwVar;
        String str;
        Object objA;
        byte b = this.h;
        Object obj2 = this.q;
        Object obj3 = this.p;
        Object obj4 = this.m;
        Object obj5 = this.o;
        Object obj6 = this.n;
        switch (b) {
            case 0:
                da2 da2Var = (da2) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    gw7 gw7Var = da2Var.e;
                    MapIdentifier mapIdentifier = (MapIdentifier) this.k;
                    this.i = true;
                    objG = gw7Var.g(mapIdentifier, this);
                    if (objG == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objG = obj;
                }
                b2d b2dVar = (b2d) objG;
                ((b2dVar.a == null && b2dVar.b == null && b2dVar.c == null) ? new aa2(da2Var, (MapIdentifier) this.k, (cm9) obj3, (Activity) obj6, (l8i) this.l, (Function0) obj2, (Function1) obj5, (byte) 0) : new z92((l8i) this.l, da2Var, (MapIdentifier) this.k, (y) obj4, (Activity) obj6, (Function1) obj5)).invoke();
                return Unit.a;
            default:
                laz lazVar = (laz) obj4;
                File file = (File) obj6;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    Context context = (Context) obj5;
                    Uri uri = (Uri) obj3;
                    ofy ofyVar = lazVar.a;
                    ofy ofyVar2 = lazVar.a;
                    ruw ruwVar = lazVar.c;
                    eaz eazVar = lazVar.b;
                    ruw ruwVar2 = new ruw("uploadGpx_copyUriToTemp", ruwVar);
                    lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar2);
                    phd.r("uploadGpx_copyUriToTemp", ofyVar.o(), eazVar, ruwVar2);
                    try {
                        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream == null) {
                            throw new IllegalArgumentException("Cannot open input stream for URI: " + uri);
                        }
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                jq6.u(inputStreamOpenInputStream, fileOutputStream);
                                fileOutputStream.close();
                                inputStreamOpenInputStream.close();
                                phd.k("uploadGpx_copyUriToTemp", ofyVar.o(), eazVar, ruwVar2);
                                s6t s6tVar = t6t.Companion;
                                Pattern pattern = usk.e;
                                try {
                                    uskVarS = eo1.s(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
                                } catch (IllegalArgumentException unused) {
                                    uskVarS = null;
                                }
                                s6tVar.getClass();
                                yfl yflVarZ = x9j.z("presentation_type", null, s6t.b("track", uskVarS));
                                s6t s6tVar2 = t6t.Companion;
                                Pattern pattern2 = usk.e;
                                try {
                                    uskVarS2 = eo1.s(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
                                } catch (IllegalArgumentException unused2) {
                                    uskVarS2 = null;
                                }
                                s6tVar2.getClass();
                                yfl yflVarZ2 = x9j.z("smooth", null, s6t.b("on", uskVarS2));
                                s6t s6tVar3 = t6t.Companion;
                                Pattern pattern3 = usk.e;
                                try {
                                    uskVarS3 = eo1.s(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
                                } catch (IllegalArgumentException unused3) {
                                    uskVarS3 = null;
                                }
                                s6tVar3.getClass();
                                usk uskVarS4 = null;
                                yfl yflVarZ3 = x9j.z("create_as_map", null, s6t.b("true", uskVarS3));
                                String name = file.getName();
                                s6t s6tVar4 = t6t.Companion;
                                Pattern pattern4 = usk.e;
                                try {
                                    uskVarS4 = eo1.s("application/gpx+xml");
                                    break;
                                } catch (IllegalArgumentException unused4) {
                                }
                                s6tVar4.getClass();
                                yfl yflVarZ4 = x9j.z(Action.FILE_ATTRIBUTE, name, new p6t(uskVarS4, file));
                                euw euwVar = (euw) obj2;
                                ruw ruwVar3 = new ruw("uploadGpx_request", ruwVar);
                                lvw lvwVar3 = new lvw(ofyVar2, eazVar, ruwVar3);
                                phd.r("uploadGpx_request", ofyVar2.o(), eazVar, ruwVar3);
                                try {
                                    mna mnaVar = (mna) euwVar.c;
                                    this.j = lazVar;
                                    this.k = "uploadGpx_request";
                                    this.l = lvwVar3;
                                    this.i = true;
                                    objA = mnaVar.a(yflVarZ, yflVarZ2, yflVarZ3, yflVarZ4, this);
                                    if (objA == vo6Var2) {
                                        return vo6Var2;
                                    }
                                    lvwVar = lvwVar3;
                                    str = "uploadGpx_request";
                                } catch (Throwable th) {
                                    th = th;
                                    lvwVar = lvwVar3;
                                    str = "uploadGpx_request";
                                    phd.l(str, str, lazVar.a.o(), lazVar.b, lvwVar.c);
                                    throw th;
                                }
                                break;
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    vbh.o(fileOutputStream, th2);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                vbh.o(inputStreamOpenInputStream, th4);
                                throw th5;
                            }
                        }
                    } catch (Throwable th6) {
                        phd.k("uploadGpx_copyUriToTemp", ofyVar.o(), eazVar, lvwVar2.c);
                        throw th6;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    lvwVar = (lvw) this.l;
                    str = (String) this.k;
                    lazVar = (laz) this.j;
                    try {
                        hzg.W(obj);
                        objA = obj;
                    } catch (Throwable th7) {
                        th = th7;
                        phd.l(str, str, lazVar.a.o(), lazVar.b, lvwVar.c);
                        throw th;
                    }
                }
                lbt lbtVar = (lbt) objA;
                phd.l(str, str, lazVar.a.o(), lazVar.b, lvwVar.c);
                return lbtVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba2(laz lazVar, File file, Context context, Uri uri, euw euwVar, Continuation continuation) {
        super(1, continuation);
        this.m = lazVar;
        this.n = file;
        this.o = context;
        this.p = uri;
        this.q = euwVar;
    }
}
