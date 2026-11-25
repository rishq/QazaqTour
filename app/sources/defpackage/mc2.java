package defpackage;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import androidx.work.impl.WorkDatabase_Impl;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.notifications.NotificationsInboxFragment;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.ZipOutputStream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mc2 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mc2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
        this.l = obj4;
        this.m = obj5;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        Object obj3 = this.l;
        Object obj4 = this.k;
        Object obj5 = this.j;
        switch (b) {
            case 0:
                mc2 mc2Var = new mc2((File) obj5, (File) obj4, (lvw) obj3, (mpd) obj2, continuation, (byte) 0);
                mc2Var.i = obj;
                return mc2Var;
            case 1:
                mc2 mc2Var2 = new mc2((ol3) obj5, (w4n) obj4, (ge) obj3, (ga) obj2, continuation, (byte) 1);
                mc2Var2.i = obj;
                return mc2Var2;
            case 2:
                return new mc2((w5x) this.i, (rj7) obj5, (uhl) obj4, (uhl) obj3, (hqw) obj2, continuation, (byte) 2);
            case 3:
                mc2 mc2Var3 = new mc2((s6w) obj5, (rj7) obj4, (uhl) obj3, (hqw) obj2, continuation, (byte) 3);
                mc2Var3.i = obj;
                return mc2Var3;
            case 4:
                mc2 mc2Var4 = new mc2((hb1) obj5, (zb30) obj4, (yu9) obj3, (hb1) obj2, continuation, (byte) 4);
                mc2Var4.i = obj;
                return mc2Var4;
            case 5:
                return new mc2((olw) this.i, (cx0) obj5, (bdj) obj4, (s0k) obj3, (ol0) obj2, continuation, (byte) 5);
            case 6:
                mc2 mc2Var5 = new mc2((f7k) obj5, (qlo) obj4, (aho) obj3, (v6k) obj2, continuation, (byte) 6);
                mc2Var5.i = obj;
                return mc2Var5;
            case 7:
                return new mc2((uhl) this.i, (u8h) obj5, (egh) obj4, (Function1) obj3, (nml) obj2, continuation, (byte) 7);
            case 8:
                return new mc2((f7w) this.i, (ks) obj5, (thm) obj4, (Function0) obj3, (uhl) obj2, continuation, (byte) 8);
            case 9:
                mc2 mc2Var6 = new mc2(continuation, (xme) obj5, (pw9) obj4, (w7i) obj3, (l8i) obj2);
                mc2Var6.i = obj;
                return mc2Var6;
            case 10:
                mc2 mc2Var7 = new mc2((etp) obj5, (String) obj4, (String) obj3, (nsp) obj2, continuation, (byte) 10);
                mc2Var7.i = obj;
                return mc2Var7;
            case 11:
                return new mc2((View) this.i, (Pair) obj5, (en20) obj4, (List) obj3, (zgj) obj2, continuation, (byte) 11);
            case 12:
                return new mc2((tg30) this.i, (List) obj5, (Bitmap) obj4, (Point) obj3, (ji30) obj2, continuation, (byte) 12);
            default:
                return new mc2((Activity) this.i, (o8o) obj5, (eg30) obj4, (hpk) obj3, (URL) obj2, continuation, HttpConstants.CR);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((mc2) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((mc2) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((mc2) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((mc2) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((mc2) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((mc2) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((mc2) create((t1r) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((mc2) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((mc2) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((mc2) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((mc2) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((mc2) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((mc2) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((mc2) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:98:0x0381  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        Object objB;
        ax9 ax9Var;
        byte b = this.h;
        final byte b2 = 0;
        int i = 1;
        boolean z = true;
        ax9 ax9Var2 = null;
        byte b3 = 3;
        Object obj2 = this.m;
        Object obj3 = this.j;
        Object obj4 = this.k;
        Object obj5 = this.l;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                File file = (File) obj3;
                File file2 = (File) obj4;
                kvw kvwVar = ((lvw) obj5).d;
                try {
                    ect ectVar = gct.c;
                    if (!file.exists() || !file.isDirectory()) {
                        throw new IllegalArgumentException(("Source directory must exist and be a directory " + file.getAbsolutePath()).toString());
                    }
                    File parentFile = file2.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    if (file2.exists()) {
                        file2.delete();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream);
                        try {
                            File parentFile2 = file.getParentFile();
                            if (parentFile2 == null) {
                                throw new IllegalArgumentException("source dir must have parent");
                            }
                            mpd.d(zipOutputStream, parentFile2, file);
                            Unit unit = Unit.a;
                            zipOutputStream.close();
                            fileOutputStream.close();
                            tfj.b(kvwVar, "AtzipWriter", "Wrote .atzip " + file2.getAbsolutePath(), null, 12);
                            fctVar = file2;
                            Throwable thB = gct.b(fctVar);
                            if (thB != null) {
                                tfj.k(kvwVar, "AtzipWriter", "Failed to write .atzip:", thB, null, null, 24);
                            }
                            return new gct(fctVar);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                vbh.o(zipOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            vbh.o(fileOutputStream, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th5);
                }
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                to6 to6Var = (to6) this.i;
                ol3 ol3Var = (ol3) obj3;
                Continuation continuation = null;
                ln1.f0(to6Var, null, null, new p1((Object) ol3Var, obj4, obj5, continuation, (byte) 16), 3);
                return ln1.f0(to6Var, null, null, new le3(ol3Var, (ga) obj2, continuation, b3), 3);
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                f7w f7wVar = ((ll7) ((w5x) this.i).getValue()).f;
                if (f7wVar != null && (((rj7) obj3).c instanceof ij7)) {
                    ((uhl) obj4).setValue(f7wVar);
                    ((hqw) obj2).h(((Number) ((uhl) obj5).getValue()).intValue());
                }
                return Unit.a;
            case 3:
                to6 to6Var2 = (to6) this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                s6w s6wVar = (s6w) obj3;
                rj7 rj7Var = (rj7) obj4;
                Continuation continuation2 = null;
                ln1.f0(to6Var2, null, null, new t36((Object) s6wVar, (Object) rj7Var, obj5, continuation2, (byte) 5), 3);
                ln1.f0(to6Var2, null, null, new t36((Object) s6wVar, (Object) rj7Var, obj2, continuation2, (byte) 6), 3);
                return Unit.a;
            case 4:
                to6 to6Var3 = (to6) this.i;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                zb30 zb30Var = (zb30) obj4;
                yu9 yu9Var = (yu9) obj5;
                Continuation continuation3 = null;
                ln1.f0(to6Var3, null, null, new gai((hb1) obj3, zb30Var, yu9Var, continuation3, (byte) 0), 3);
                ln1.f0(to6Var3, null, null, new gai((hb1) obj2, zb30Var, yu9Var, continuation3, (byte) 1), 3);
                return Unit.a;
            case 5:
                s0k s0kVar = (s0k) obj5;
                bdj bdjVar = (bdj) obj4;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                cx0 cx0Var = ((olw) this.i) != null ? cx0.Smart : (cx0) obj3;
                ((duy) bdjVar.e).getClass();
                ol0 ol0Var = (ol0) obj2;
                adj adjVar = new adj(System.currentTimeMillis(), (s0k) obj5, (olw) this.i, ol0Var, cx0Var);
                bdjVar.f.put(new Long(s0kVar.a), adjVar);
                sre sreVarM = bdjVar.c.m();
                qn0 qn0Var = sreVarM.a;
                bdjVar.b.b(new g1k(new Long(adjVar.f), Boolean.valueOf(adjVar.g), t2j.S(s0kVar.c), s0kVar.j, String.valueOf(s0kVar.a), String.valueOf(s0kVar.l), s0kVar.c, ol0Var, sreVarM.b, qn0Var, adjVar.h, cx0Var));
                return Unit.a;
            case 6:
                t1r t1rVar = (t1r) this.i;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                f7k f7kVar = (f7k) obj3;
                ln1.f0(a930.G(f7kVar), null, null, new zc6((qlo) obj4, (zgo) ((aho) obj5), f7kVar, t1rVar.a, (v6k) obj2, null), 3);
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                String str = (String) ((uhl) this.i).getValue();
                if (str != null && (objB = ((u8h) obj3).b((egh) obj4, str)) != null) {
                    ((Function1) obj5).invoke(objB);
                    ((nml) obj2).a().b("feature_benefits_dismissed_result");
                }
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                f7w f7wVar2 = (f7w) this.i;
                if (f7wVar2 != null) {
                    thm thmVar = (thm) obj4;
                    Function0 function0 = (Function0) obj5;
                    uhl uhlVar = (uhl) obj2;
                    if (f7wVar2 != ((ks) obj3).g()) {
                        uhlVar.setValue(f7wVar2);
                        thmVar.getClass();
                        ks ksVar = thmVar.a;
                        ksVar.getClass();
                        if (((Integer) ksVar.h().get(f7wVar2)) != null) {
                            thmVar.a(f7wVar2);
                        }
                    }
                    function0.invoke();
                }
                return Unit.a;
            case 9:
                Object obj6 = this.i;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                final xme xmeVar = (xme) obj3;
                a9n a9nVar = ((idn) obj6).a;
                if (a9nVar.equals(fb20.l)) {
                    ax9Var = new ax9(R.drawable.illustration_denali_tent, R.string.notifications_no_service_null_state_title, R.string.notifications_no_service_null_state_message, null, new tw9(R.string.retry, new Function0() { // from class: vcn
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b4 = b2;
                            xme xmeVar2 = xmeVar;
                            switch (b4) {
                                case 0:
                                    tcn tcnVar = (tcn) xmeVar2.b;
                                    tcnVar.c.b(gf0.Retry, kf0.NoService);
                                    ((NotificationsInboxFragment) tcnVar.b.d).b();
                                    break;
                                case 1:
                                    tcn tcnVar2 = (tcn) xmeVar2.b;
                                    tcnVar2.c.b(gf0.ConnectWithFriends, kf0.NoContent);
                                    ((b55) ((lnc) tcnVar2.b.c)).e();
                                    break;
                                default:
                                    tcn tcnVar3 = (tcn) xmeVar2.b;
                                    tcnVar3.c.b(gf0.Retry, kf0.ServerError);
                                    ((NotificationsInboxFragment) tcnVar3.b.d).b();
                                    break;
                            }
                            return Unit.a;
                        }
                    }), 40);
                } else {
                    if (!a9nVar.equals(gjk.m)) {
                        if (a9nVar.equals(e3o.m)) {
                            final byte b4 = 2;
                            ax9Var = new ax9(R.drawable.illustration_denali_tent, R.string.notifications_error_null_state_title, R.string.notifications_error_null_state_message, null, new tw9(R.string.retry, new Function0() { // from class: vcn
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b5 = b4;
                                    xme xmeVar2 = xmeVar;
                                    switch (b5) {
                                        case 0:
                                            tcn tcnVar = (tcn) xmeVar2.b;
                                            tcnVar.c.b(gf0.Retry, kf0.NoService);
                                            ((NotificationsInboxFragment) tcnVar.b.d).b();
                                            break;
                                        case 1:
                                            tcn tcnVar2 = (tcn) xmeVar2.b;
                                            tcnVar2.c.b(gf0.ConnectWithFriends, kf0.NoContent);
                                            ((b55) ((lnc) tcnVar2.b.c)).e();
                                            break;
                                        default:
                                            tcn tcnVar3 = (tcn) xmeVar2.b;
                                            tcnVar3.c.b(gf0.Retry, kf0.ServerError);
                                            ((NotificationsInboxFragment) tcnVar3.b.d).b();
                                            break;
                                    }
                                    return Unit.a;
                                }
                            }), 40);
                        } else if (!a9nVar.equals(z8n.b)) {
                            k530.a();
                            return null;
                        }
                        if (ax9Var2 != null) {
                            p9q.s((pw9) obj4, ax9Var2, (w7i) obj5, szr.x((l8i) obj2));
                        }
                        return Unit.a;
                    }
                    final boolean z2 = z ? 1 : 0;
                    ax9Var = new ax9(R.drawable.illustration_denali_shroom, R.string.notifications_null_state_title, R.string.notifications_null_state_message, null, new tw9(R.string.connect_with_friends, new Function0() { // from class: vcn
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b5 = z2;
                            xme xmeVar2 = xmeVar;
                            switch (b5) {
                                case 0:
                                    tcn tcnVar = (tcn) xmeVar2.b;
                                    tcnVar.c.b(gf0.Retry, kf0.NoService);
                                    ((NotificationsInboxFragment) tcnVar.b.d).b();
                                    break;
                                case 1:
                                    tcn tcnVar2 = (tcn) xmeVar2.b;
                                    tcnVar2.c.b(gf0.ConnectWithFriends, kf0.NoContent);
                                    ((b55) ((lnc) tcnVar2.b.c)).e();
                                    break;
                                default:
                                    tcn tcnVar3 = (tcn) xmeVar2.b;
                                    tcnVar3.c.b(gf0.Retry, kf0.ServerError);
                                    ((NotificationsInboxFragment) tcnVar3.b.d).b();
                                    break;
                            }
                            return Unit.a;
                        }
                    }), 40);
                }
                ax9Var2 = ax9Var;
                if (ax9Var2 != null) {
                    p9q.s((pw9) obj4, ax9Var2, (w7i) obj5, szr.x((l8i) obj2));
                }
                return Unit.a;
            case 10:
                nsp nspVar = (nsp) obj2;
                ghl ghlVar = (ghl) this.i;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                String str2 = (String) obj4;
                List listI = etp.i(ghlVar, str2);
                String str3 = (String) obj5;
                if (str3 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj7 : listI) {
                        if (!Intrinsics.f(((nsp) obj7).a, str3)) {
                            arrayList.add(obj7);
                        }
                    }
                    listI = arrayList;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj8 : listI) {
                    if (!Intrinsics.f(((nsp) obj8).a, nspVar.a)) {
                        arrayList2.add(obj8);
                    }
                }
                ArrayList arrayListT0 = CollectionsKt.t0(arrayList2, nspVar);
                d0r d0rVarH = etp.h(str2);
                t8h t8hVar = u8h.d;
                t8hVar.getClass();
                ghlVar.f(d0rVarH, t8hVar.c(new a52(nsp.Companion.serializer(), (byte) 0), arrayListT0));
                return Unit.a;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return f9j.t((zgj) obj2, (en20) obj4, (View) this.i, (List) obj5, (Pair) obj3);
            case 12:
                List list = (List) obj3;
                tg30 tg30Var = (tg30) this.i;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                els elsVarC = d6e.c(obj);
                try {
                    f000 f000Var = tg30Var.r;
                    ll30 ll30Var = ll30.FRAME;
                    Bitmap bitmap = (Bitmap) obj4;
                    Point point = (Point) obj5;
                    ji30 ji30Var = (ji30) obj2;
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Bitmap.Config config = bitmap.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    config.getClass();
                    elsVarC.b = bitmap.copy(config, true);
                    tg30Var.p(bitmap);
                    Bitmap bitmap2 = (Bitmap) elsVarC.b;
                    if (bitmap2 == null) {
                        dl30.i(tg30Var.u, "Failed to copy bitmap", "bitmap.copy() returned null", null, null, 60);
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            tg30Var.p(((dg30) it.next()).a);
                        }
                        countDownLatch.countDown();
                    } else {
                        Canvas canvas = new Canvas(bitmap2);
                        if (point != null) {
                            try {
                                float f = point.x + 16.0f;
                                float f2 = point.y + 16.0f;
                                float fFloatValue = ((Number) tg30Var.f.getValue()).floatValue() * 32.0f;
                                canvas.drawCircle(f, f2, fFloatValue, tg30Var.j);
                                canvas.drawCircle(f, f2, fFloatValue, tg30Var.k);
                            } catch (Exception e) {
                                dl30.i(tg30Var.u, "Error drawing touch on canvas", e.getMessage(), null, null, 60);
                            }
                        }
                        tg30Var.q(canvas, list);
                        if (ji30Var != null) {
                            try {
                                Point point2 = ji30Var.a;
                                float f3 = point2.x;
                                float f4 = point2.y;
                                Point point3 = ji30Var.b;
                                canvas.drawLine(f3, f4, point3.x, point3.y, tg30Var.l);
                            } catch (Exception e2) {
                                dl30.i(tg30Var.u, "Error drawing swipe on canvas", e2.getMessage(), null, null, 60);
                            }
                        }
                        if (bitmap2.getWidth() == 0 || bitmap2.getHeight() == 0) {
                            dl30.i(tg30Var.u, "Invalid bitmap dimensions", "width=" + bitmap2.getWidth() + ", height=" + bitmap2.getHeight(), null, null, 60);
                            tg30Var.p(bitmap2);
                            countDownLatch.countDown();
                        } else {
                            tg30Var.t(bitmap2);
                            countDownLatch.countDown();
                        }
                    }
                    ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                    executorServiceNewSingleThreadExecutor.execute(new tl30(countDownLatch, f000Var, jCurrentTimeMillis, ll30Var, (byte) 0));
                    executorServiceNewSingleThreadExecutor.shutdown();
                    break;
                } catch (Exception e3) {
                    dl30 dl30Var = tg30Var.u;
                    String message = e3.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    dl30.i(dl30Var, "Error processing privacy-safe screenshot", null, message, lza.b(e3), 50);
                    Bitmap bitmap3 = (Bitmap) elsVarC.b;
                    if (bitmap3 != null) {
                        tg30Var.p(bitmap3);
                    }
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        tg30Var.p(((dg30) it2.next()).a);
                    }
                }
                return Unit.a;
            default:
                eg30 eg30Var = (eg30) obj4;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                pi30 pi30Var = pi30.b;
                ComponentCallbacks2 componentCallbacks2M = pi30.m();
                if (componentCallbacks2M instanceof l8i) {
                    y830 y830VarD = y830.d((Activity) this.i);
                    UUID uuid = ((o8o) obj3).a;
                    x930 x930VarE = y830VarD.c.E();
                    List<String> listSingletonList = Collections.singletonList(uuid.toString());
                    x930VarE.getClass();
                    StringBuilder sbN = coi.n("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
                    int size = listSingletonList.size();
                    p45.l(size, sbN);
                    sbN.append(")");
                    ivt ivtVarA = ivt.a(size, sbN.toString());
                    for (String str4 : listSingletonList) {
                        if (str4 == null) {
                            ivtVarA.t(i);
                        } else {
                            ivtVarA.r0(i, str4);
                        }
                        i++;
                    }
                    xzg xzgVarK = ((WorkDatabase_Impl) x930VarE.a).k();
                    String[] strArr = {"WorkTag", "WorkProgress", "workspec"};
                    w930 w930Var = new w930(x930VarE, ivtVarA, b2);
                    xzgVarK.b.A(strArr);
                    z930 z930Var = xzgVarK.h;
                    z930Var.getClass();
                    uut uutVar = new uut((bvt) z930Var.c, z930Var, strArr, w930Var);
                    ypu ypuVar = new ypu((byte) 9);
                    iey ieyVar = y830VarD.d;
                    Object obj9 = new Object();
                    mtk mtkVar = new mtk();
                    mtkVar.l(uutVar, new hri(ieyVar, obj9, ypuVar, mtkVar));
                    mtkVar.e((l8i) componentCallbacks2M, new ixd(new cc1((hpk) obj5, eg30Var, (URL) obj2, HttpConstants.CR), (byte) 6));
                } else {
                    eg30Var.invoke(new wi30(new IllegalStateException("Current activity is not a LifecycleOwner")));
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mc2(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.m = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc2(Continuation continuation, xme xmeVar, pw9 pw9Var, w7i w7iVar, l8i l8iVar) {
        super(2, continuation);
        this.h = (byte) 9;
        this.j = xmeVar;
        this.k = pw9Var;
        this.l = w7iVar;
        this.m = l8iVar;
    }
}
