package defpackage;

import android.graphics.Bitmap;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailActivity;
import com.qazaqtour.cmty.collab.lists.ui.ListLeaveArguments;
import com.qazaqtour.infra.map.area.download.AreaImagePreCacheWorker;
import com.qazaqtour.observations.ui.workerscheduler.ObservationOfflineWorker;
import com.amplitude.android.plugins.AndroidLifecyclePlugin;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x61 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public Object i;
    public byte j;
    public Object k;
    public Object l;
    public Object m;
    public Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x61(uw00 uw00Var, Function1 function1, String str, Boolean bool, qu00 qu00Var, Continuation continuation) {
        super(2, continuation);
        this.h = HttpConstants.CR;
        this.m = uw00Var;
        this.i = function1;
        this.k = str;
        this.n = bool;
        this.o = qu00Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a7 A[Catch: all -> 0x012b, TryCatch #0 {all -> 0x012b, blocks: (B:7:0x0023, B:32:0x009f, B:34:0x00a7, B:35:0x00b8, B:37:0x00be, B:39:0x00ce, B:40:0x00d0, B:44:0x00e0, B:48:0x00eb, B:51:0x00f9, B:53:0x0125, B:50:0x00f6, B:12:0x003c, B:19:0x0069, B:21:0x0071, B:23:0x0075, B:25:0x007d, B:28:0x0087, B:52:0x0113, B:15:0x004b), top: B:58:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00be A[Catch: all -> 0x012b, TryCatch #0 {all -> 0x012b, blocks: (B:7:0x0023, B:32:0x009f, B:34:0x00a7, B:35:0x00b8, B:37:0x00be, B:39:0x00ce, B:40:0x00d0, B:44:0x00e0, B:48:0x00eb, B:51:0x00f9, B:53:0x0125, B:50:0x00f6, B:12:0x003c, B:19:0x0069, B:21:0x0071, B:23:0x0075, B:25:0x007d, B:28:0x0087, B:52:0x0113, B:15:0x004b), top: B:58:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ce A[Catch: all -> 0x012b, TryCatch #0 {all -> 0x012b, blocks: (B:7:0x0023, B:32:0x009f, B:34:0x00a7, B:35:0x00b8, B:37:0x00be, B:39:0x00ce, B:40:0x00d0, B:44:0x00e0, B:48:0x00eb, B:51:0x00f9, B:53:0x0125, B:50:0x00f6, B:12:0x003c, B:19:0x0069, B:21:0x0071, B:23:0x0075, B:25:0x007d, B:28:0x0087, B:52:0x0113, B:15:0x004b), top: B:58:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00df  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f6 A[Catch: all -> 0x012b, TryCatch #0 {all -> 0x012b, blocks: (B:7:0x0023, B:32:0x009f, B:34:0x00a7, B:35:0x00b8, B:37:0x00be, B:39:0x00ce, B:40:0x00d0, B:44:0x00e0, B:48:0x00eb, B:51:0x00f9, B:53:0x0125, B:50:0x00f6, B:12:0x003c, B:19:0x0069, B:21:0x0071, B:23:0x0075, B:25:0x007d, B:28:0x0087, B:52:0x0113, B:15:0x004b), top: B:58:0x000d }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v17, types: [y9a] */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.List] */
    private final Object b(Object obj) {
        x3b x3bVar;
        z340 z340Var;
        Object fctVar;
        b5b b5bVar;
        List list;
        List list2;
        ?? arrayList;
        String str;
        bah bahVar;
        bah bahVar2;
        String str2;
        String str3;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.j;
        try {
            if (b == 0) {
                hzg.W(obj);
                z340 z340Var2 = (z340) this.n;
                x3bVar = (x3b) this.o;
                ect ectVar = gct.c;
                i5b i5bVar = (i5b) z340Var2.c;
                String str4 = x3bVar.a;
                this.i = null;
                this.k = z340Var2;
                this.l = x3bVar;
                this.m = null;
                this.j = (byte) 1;
                h5b h5bVar = i5b.a;
                Object objA = i5bVar.a(str4, 1, this);
                if (objA != vo6Var) {
                    z340Var = z340Var2;
                    obj = objA;
                }
                return vo6Var;
            }
            if (b == 1) {
                x3bVar = (x3b) this.l;
                z340Var = (z340) this.k;
                hzg.W(obj);
            } else {
                if (b != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b5bVar = (b5b) this.m;
                hzg.W(obj);
            }
            list2 = (List) ((lbt) obj).b;
            if (list2 != null) {
                List<ad20> list3 = list2;
                arrayList = new ArrayList(jz4.q(10, list3));
                for (ad20 ad20Var : list3) {
                    String str5 = ad20Var.a;
                    str = ad20Var.b;
                    if (StringsKt.T(str)) {
                        str = ad20Var.a;
                    }
                    String str6 = str;
                    int i = ad20Var.e;
                    bahVar = ad20Var.c;
                    if (bahVar.b.isEmpty()) {
                        bahVar2 = null;
                    } else {
                        bahVar2 = bahVar;
                    }
                    str2 = ad20Var.d;
                    if (StringsKt.T(str2)) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    arrayList.add(new xc20(str5, str6, i, bahVar2, str3));
                }
            } else {
                arrayList = y9a.b;
            }
            ?? r8 = arrayList;
            ect ectVar2 = gct.c;
            b5bVar.getClass();
            r8.getClass();
            fctVar = new d4b(b5bVar.b, b5bVar.c, b5bVar.d, b5bVar.f, b5bVar.g, b5bVar.h, r8);
            return new gct(fctVar);
            lbt lbtVar = (lbt) obj;
            e5b e5bVar = (e5b) lbtVar.b;
            b5b b5bVar2 = (e5bVar == null || (list = e5bVar.a) == null) ? null : (b5b) CollectionsKt.U(list);
            if (lbtVar.a.b() && b5bVar2 != null) {
                i5b i5bVar2 = (i5b) z340Var.c;
                String str7 = b5bVar2.a;
                this.i = null;
                this.k = null;
                this.l = null;
                this.m = b5bVar2;
                this.j = (byte) 2;
                obj = i5bVar2.c(str7, this);
                if (obj != vo6Var) {
                    b5bVar = b5bVar2;
                    list2 = (List) ((lbt) obj).b;
                    if (list2 != null) {
                        List<ad20> list4 = list2;
                        arrayList = new ArrayList(jz4.q(10, list4));
                        while (r13.hasNext()) {
                            String str8 = ad20Var.a;
                            str = ad20Var.b;
                            if (StringsKt.T(str)) {
                                str = ad20Var.a;
                            }
                            String str9 = str;
                            int i2 = ad20Var.e;
                            bahVar = ad20Var.c;
                            if (bahVar.b.isEmpty()) {
                                bahVar2 = null;
                            } else {
                                bahVar2 = bahVar;
                            }
                            str2 = ad20Var.d;
                            if (StringsKt.T(str2)) {
                                str3 = null;
                            } else {
                                str3 = str2;
                            }
                            arrayList.add(new xc20(str8, str9, i2, bahVar2, str3));
                        }
                    } else {
                        arrayList = y9a.b;
                    }
                    ?? r9 = arrayList;
                    ect ectVar3 = gct.c;
                    b5bVar.getClass();
                    r9.getClass();
                    fctVar = new d4b(b5bVar.b, b5bVar.c, b5bVar.d, b5bVar.f, b5bVar.g, b5bVar.h, r9);
                }
                return vo6Var;
            }
            ect ectVar4 = gct.c;
            fctVar = new fct(new Throwable("No experiments found with id: ".concat(x3bVar.a)));
            return new gct(fctVar);
        } catch (Throwable th) {
            ect ectVar5 = gct.c;
            return new gct(new fct(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00d2 A[PHI: r2 r4 r10
  0x00d2: PHI (r2v12 java.io.File) = (r2v11 java.io.File), (r2v30 java.io.File) binds: [B:28:0x00cf, B:11:0x0038] A[DONT_GENERATE, DONT_INLINE]
  0x00d2: PHI (r4v6 java.io.File) = (r4v5 java.io.File), (r4v19 java.io.File) binds: [B:28:0x00cf, B:11:0x0038] A[DONT_GENERATE, DONT_INLINE]
  0x00d2: PHI (r10v5 byte) = (r10v4 byte), (r10v11 byte) binds: [B:28:0x00cf, B:11:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:36:0x011f  */
    private final Object e(Object obj) throws Exception {
        byte b;
        Object objK0;
        IOException iOException;
        File file;
        File file2;
        int iA;
        mq50 mq50Var;
        String name;
        File file3;
        byte b2;
        icg icgVar = (icg) this.i;
        emn emnVar = (emn) this.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b3 = this.j;
        Continuation continuation = null;
        try {
            if (b3 == 0) {
                hzg.W(obj);
                tfj.i(emnVar.s.a.a(), "ObservationPerformanceLogger", "Shutter capture photo", null, 12);
                try {
                    oon oonVar = emnVar.v;
                    non nonVar = (non) this.n;
                    non nonVar2 = (non) this.o;
                    this.j = (byte) 1;
                    b = 3;
                    objK0 = ln1.K0(oonVar.e, new x61((Object) oonVar, (Object) nonVar, (Object) nonVar2, (Object) icgVar, (Continuation) null, (byte) 9), this);
                    if (objK0 == vo6Var) {
                    }
                    return vo6Var;
                } catch (IOException e) {
                    iOException = e;
                    tfj.h(emnVar.w.a(), "ObservationCameraViewModel", "Failed to process observation image", iOException, null, null, 24);
                    Unit unit = Unit.a;
                    icgVar.close();
                    return unit;
                }
            }
            if (b3 == 1) {
                try {
                    hzg.W(obj);
                    objK0 = obj;
                    b = 3;
                } catch (IOException e2) {
                    iOException = e2;
                    tfj.h(emnVar.w.a(), "ObservationCameraViewModel", "Failed to process observation image", iOException, null, null, 24);
                    Unit unit2 = Unit.a;
                    icgVar.close();
                    return unit2;
                }
            } else {
                if (b3 == 2) {
                    file2 = (File) this.l;
                    file = (File) this.k;
                    hzg.W(obj);
                    b = 3;
                    iA = icgVar.S0().a();
                    this.k = file;
                    this.l = file2;
                    this.j = b;
                    if (emnVar.D6(file2, iA, this) != vo6Var) {
                        mq50Var = emnVar.c;
                        name = file.getName();
                        name.getClass();
                        this.k = file;
                        this.l = file2;
                        this.j = (byte) 4;
                        if (mq50Var.b(name, this) != vo6Var) {
                            file3 = file;
                        }
                    }
                    return vo6Var;
                }
                if (b3 == 3) {
                    file2 = (File) this.l;
                    file = (File) this.k;
                    hzg.W(obj);
                    b = 3;
                    mq50Var = emnVar.c;
                    name = file.getName();
                    name.getClass();
                    this.k = file;
                    this.l = file2;
                    this.j = (byte) 4;
                    if (mq50Var.b(name, this) != vo6Var) {
                        file3 = file;
                    }
                    return vo6Var;
                }
                if (b3 != 4) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                file2 = (File) this.l;
                File file4 = (File) this.k;
                hzg.W(obj);
                file3 = file4;
                b = 3;
            }
            tfj.i(emnVar.s.a.a(), "ObservationPerformanceLogger", "Shutter crop photo", null, 12);
            file3.getClass();
            file2.getClass();
            b2 = b;
            ln1.f0(a930.G(emnVar), null, null, new zz0((Object) emnVar, (Object) file3, (Object) file2, continuation, (byte) 11), b2);
            if (!Intrinsics.f(emnVar.x.a(), jxm.c)) {
                zxm zxmVar = emnVar.y;
                zxmVar.getClass();
                oh9 oh9Var = new oh9(ObservationOfflineWorker.class);
                hqn hqnVar = (hqn) zxmVar.d;
                Duration durationOfSeconds = Duration.ofSeconds(hqnVar.c);
                durationOfSeconds.getClass();
                oh9Var.k(durationOfSeconds);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                l0n l0nVar = l0n.CONNECTED;
                l0nVar.getClass();
                ((t930) oh9Var.b).j = new a96(l0nVar, false, false, false, false, -1L, -1L, CollectionsKt.Q0(linkedHashSet));
                yy2 yy2Var = yy2.LINEAR;
                Duration durationOfMinutes = Duration.ofMinutes(((Number) hqnVar.e.getValue(hqnVar, hqn.f[b2])).longValue());
                durationOfMinutes.getClass();
                yy2Var.getClass();
                oh9Var.a = true;
                t930 t930Var = (t930) oh9Var.b;
                t930Var.l = yy2Var;
                t930Var.d(xu9.a(durationOfMinutes));
                Pair[] pairArr = {new Pair("WORKER_CLASS_KEY", "ObservationOfflineWorker")};
                an1 an1Var = new an1((byte) 1);
                Pair pair = pairArr[0];
                an1Var.e(pair.c, (String) pair.b);
                ((t930) oh9Var.b).e = an1Var.b();
                ((y830) ((wvh) zxmVar.c).get()).c("ObservationOfflineWorker", v1b.KEEP, oh9Var.b());
            }
            return Unit.a;
            Pair pair2 = (Pair) objK0;
            icgVar.close();
            file = (File) pair2.b;
            file2 = (File) pair2.c;
            int iA2 = icgVar.S0().a();
            this.k = file;
            this.l = file2;
            this.j = (byte) 2;
            if (emnVar.D6(file, iA2, this) != vo6Var) {
                iA = icgVar.S0().a();
                this.k = file;
                this.l = file2;
                this.j = b;
                if (emnVar.D6(file2, iA, this) != vo6Var) {
                    mq50Var = emnVar.c;
                    name = file.getName();
                    name.getClass();
                    this.k = file;
                    this.l = file2;
                    this.j = (byte) 4;
                    if (mq50Var.b(name, this) != vo6Var) {
                        file3 = file;
                        tfj.i(emnVar.s.a.a(), "ObservationPerformanceLogger", "Shutter crop photo", null, 12);
                        file3.getClass();
                        file2.getClass();
                        b2 = b;
                        ln1.f0(a930.G(emnVar), null, null, new zz0((Object) emnVar, (Object) file3, (Object) file2, continuation, (byte) 11), b2);
                        if (!Intrinsics.f(emnVar.x.a(), jxm.c)) {
                            zxm zxmVar2 = emnVar.y;
                            zxmVar2.getClass();
                            oh9 oh9Var2 = new oh9(ObservationOfflineWorker.class);
                            hqn hqnVar2 = (hqn) zxmVar2.d;
                            Duration durationOfSeconds2 = Duration.ofSeconds(hqnVar2.c);
                            durationOfSeconds2.getClass();
                            oh9Var2.k(durationOfSeconds2);
                            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                            l0n l0nVar2 = l0n.CONNECTED;
                            l0nVar2.getClass();
                            ((t930) oh9Var2.b).j = new a96(l0nVar2, false, false, false, false, -1L, -1L, CollectionsKt.Q0(linkedHashSet2));
                            yy2 yy2Var2 = yy2.LINEAR;
                            Duration durationOfMinutes2 = Duration.ofMinutes(((Number) hqnVar2.e.getValue(hqnVar2, hqn.f[b2])).longValue());
                            durationOfMinutes2.getClass();
                            yy2Var2.getClass();
                            oh9Var2.a = true;
                            t930 t930Var2 = (t930) oh9Var2.b;
                            t930Var2.l = yy2Var2;
                            t930Var2.d(xu9.a(durationOfMinutes2));
                            Pair[] pairArr2 = {new Pair("WORKER_CLASS_KEY", "ObservationOfflineWorker")};
                            an1 an1Var2 = new an1((byte) 1);
                            Pair pair3 = pairArr2[0];
                            an1Var2.e(pair3.c, (String) pair3.b);
                            ((t930) oh9Var2.b).e = an1Var2.b();
                            ((y830) ((wvh) zxmVar2.c).get()).c("ObservationOfflineWorker", v1b.KEEP, oh9Var2.b());
                        }
                        return Unit.a;
                    }
                }
            }
            return vo6Var;
        } catch (Throwable th) {
            icgVar.close();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    private final Object f(Object obj) throws IOException {
        Object objC;
        File file;
        Object objC2;
        File file2;
        Object objC3;
        File file3;
        File file4;
        oon oonVar = (oon) this.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.j;
        if (b == 0) {
            hzg.W(obj);
            mq50 mq50Var = oonVar.a;
            this.j = (byte) 1;
            objC = mq50Var.c(this);
            if (objC != vo6Var) {
            }
            return vo6Var;
        }
        if (b == 1) {
            hzg.W(obj);
            objC = obj;
        } else {
            if (b == 2) {
                file = (File) this.k;
                hzg.W(obj);
                objC2 = obj;
                file2 = (File) objC2;
                mq50 mq50Var2 = oonVar.a;
                this.k = file;
                this.l = file2;
                this.j = (byte) 3;
                objC3 = mq50Var2.c(this);
                if (objC3 != vo6Var) {
                    file3 = file2;
                }
                return vo6Var;
            }
            if (b != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            File file5 = (File) this.l;
            file = (File) this.k;
            hzg.W(obj);
            objC3 = obj;
            file3 = file5;
        }
        file4 = file;
        File file6 = (File) objC3;
        if (file4 != null || file3 == null || file6 == null) {
            k530.n("Failed to create image files on disk");
            return null;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file4);
        try {
            khg.s((icg) this.o).compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            Unit unit = Unit.a;
            fileOutputStream.close();
            zz2 zz2Var = oonVar.b;
            non nonVar = (non) this.i;
            zz2Var.a(file4, file3, nonVar.a, nonVar.b, nonVar.c, nonVar.d);
            zz2 zz2Var2 = oonVar.b;
            non nonVar2 = (non) this.n;
            zz2Var2.a(file4, file6, nonVar2.a, nonVar2.b, nonVar2.c, nonVar2.d);
            if (oonVar.c.h(file6, file6, 1200, 1200) != null) {
                file4.delete();
                return new Pair(file3, file6);
            }
            k530.n("Failed to compress observation photo");
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(fileOutputStream, th);
                throw th2;
            }
        }
        file = (File) objC;
        mq50 mq50Var3 = oonVar.a;
        this.k = file;
        this.j = (byte) 2;
        objC2 = mq50Var3.c(this);
        if (objC2 != vo6Var) {
            file2 = (File) objC2;
            mq50 mq50Var4 = oonVar.a;
            this.k = file;
            this.l = file2;
            this.j = (byte) 3;
            objC3 = mq50Var4.c(this);
            if (objC3 != vo6Var) {
                file3 = file2;
                file4 = file;
                File file7 = (File) objC3;
                if (file4 != null) {
                }
                k530.n("Failed to create image files on disk");
                return null;
            }
        }
        return vo6Var;
    }

    private final Object g(Object obj) {
        RecordingDetailActivity recordingDetailActivity;
        b40 b40Var;
        Iterator it;
        Object next;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.j;
        if (b == 0) {
            hzg.W(obj);
            Set set = (Set) this.i;
            b40 b40Var2 = (b40) this.n;
            recordingDetailActivity = (RecordingDetailActivity) this.o;
            b40Var = b40Var2;
            it = set.iterator();
        } else {
            if (b != 1 && b != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = (Iterator) this.m;
            recordingDetailActivity = (RecordingDetailActivity) this.l;
            b40Var = (b40) this.k;
            hzg.W(obj);
        }
        while (it.hasNext()) {
            qt qtVar = (qt) it.next();
            if (qtVar != null) {
                if (qtVar instanceof nt) {
                    Long l = ((nt) qtVar).c;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        if (jLongValue != 0) {
                            de5 de5VarA0 = recordingDetailActivity.J().a0(jLongValue);
                            this.k = b40Var;
                            this.l = recordingDetailActivity;
                            this.m = it;
                            this.j = (byte) 1;
                            if (p45.m(de5VarA0, this) == vo6Var) {
                                return vo6Var;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                } else if (qtVar instanceof ot) {
                    Iterator<T> it2 = b40Var.getMapPhotos().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        pd00 trailPhoto = ((a8k) next).getTrailPhoto();
                        if (trailPhoto != null && trailPhoto.getRemoteId() == ((ot) qtVar).c) {
                            break;
                        }
                    }
                    a8k a8kVar = (a8k) next;
                    if (a8kVar != null) {
                        de5 de5VarA1 = recordingDetailActivity.J().a0(a8kVar.getLocalId());
                        this.k = b40Var;
                        this.l = recordingDetailActivity;
                        this.m = it;
                        this.j = (byte) 2;
                        if (p45.m(de5VarA1, this) == vo6Var) {
                            return vo6Var;
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00ac A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:7:0x0028, B:22:0x00a6, B:24:0x00ac, B:25:0x00c3), top: B:32:0x0028 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x00ac, please report this as an issue */
    private final Object h(Object obj) throws Throwable {
        c0u c0uVar;
        oiv oivVar;
        List list;
        Object obj2;
        Object objA;
        List list2;
        c0u c0uVar2;
        Throwable thB;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.j;
        Continuation continuation = null;
        try {
            if (b == 0) {
                hzg.W(obj);
                siv sivVar = (siv) this.i;
                c0u c0uVar3 = (c0u) this.n;
                List list3 = (List) this.o;
                this.k = sivVar;
                this.l = c0uVar3;
                this.m = list3;
                this.j = (byte) 1;
                if (sivVar.d(this) != vo6Var) {
                    c0uVar = c0uVar3;
                    oivVar = sivVar;
                    list = list3;
                }
                return vo6Var;
            }
            if (b != 1) {
                if (b != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list2 = (List) this.m;
                c0uVar2 = (c0u) this.l;
                obj2 = (oiv) this.k;
                try {
                    hzg.W(obj);
                    objA = ((gct) obj).b;
                    thB = gct.b(objA);
                    if (thB != null) {
                        tfj.k(c0uVar2.c, "RouteDirectionsRepositoryImpl", "Failed to get batch route directions for trailIds=" + list2, thB, null, null, 24);
                    }
                    tfj.i(c0uVar2.c, "RouteDirectionsRepositoryImpl", "BatchRouteDirections: Completed fetch for " + list2, null, 12);
                    Unit unit = Unit.a;
                    ((riv) obj2).h();
                    return Unit.a;
                } catch (Throwable th) {
                    th = th;
                    ((riv) obj2).h();
                    throw th;
                }
            }
            list = (List) this.m;
            c0uVar = (c0u) this.l;
            oivVar = (oiv) this.k;
            hzg.W(obj);
            tfj.i(c0uVar.c, "RouteDirectionsRepositoryImpl", "BatchRouteDirections: Launching fetch for batch " + list, null, 12);
            yza yzaVar = c0uVar.b;
            f4k f4kVar = new f4k((Object) c0uVar, (Object) list, continuation, (byte) 17);
            qb6 qb6Var = new qb6(c0uVar, null);
            this.k = oivVar;
            this.l = c0uVar;
            this.m = list;
            this.j = (byte) 2;
            objA = yzaVar.a(f4kVar, qb6Var, this);
            if (objA != vo6Var) {
                list2 = list;
                c0uVar2 = c0uVar;
                obj2 = oivVar;
                thB = gct.b(objA);
                if (thB != null) {
                    tfj.k(c0uVar2.c, "RouteDirectionsRepositoryImpl", "Failed to get batch route directions for trailIds=" + list2, thB, null, null, 24);
                }
                tfj.i(c0uVar2.c, "RouteDirectionsRepositoryImpl", "BatchRouteDirections: Completed fetch for " + list2, null, 12);
                Unit unit2 = Unit.a;
                ((riv) obj2).h();
                return Unit.a;
            }
            return vo6Var;
        } catch (Throwable th2) {
            th = th2;
            obj2 = oivVar;
            ((riv) obj2).h();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:103:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:105:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:107:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:108:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:110:0x03d4 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:111:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:116:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:118:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:120:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:122:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:125:0x0400  */
    /* JADX WARN: Code duplicated, block: B:129:0x040c  */
    /* JADX WARN: Code duplicated, block: B:131:0x0414  */
    /* JADX WARN: Code duplicated, block: B:132:0x0417  */
    /* JADX WARN: Code duplicated, block: B:135:0x0420  */
    /* JADX WARN: Code duplicated, block: B:136:0x0423  */
    /* JADX WARN: Code duplicated, block: B:137:0x0426  */
    /* JADX WARN: Code duplicated, block: B:139:0x042a  */
    /* JADX WARN: Code duplicated, block: B:141:0x0436  */
    /* JADX WARN: Code duplicated, block: B:142:0x0439  */
    /* JADX WARN: Code duplicated, block: B:144:0x0441  */
    /* JADX WARN: Code duplicated, block: B:145:0x0445  */
    /* JADX WARN: Code duplicated, block: B:147:0x045e  */
    /* JADX WARN: Code duplicated, block: B:157:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:39:0x0122  */
    /* JADX WARN: Code duplicated, block: B:41:0x0125  */
    /* JADX WARN: Code duplicated, block: B:45:0x0157  */
    /* JADX WARN: Code duplicated, block: B:48:0x0189  */
    /* JADX WARN: Code duplicated, block: B:49:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:53:0x022f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0238  */
    /* JADX WARN: Code duplicated, block: B:57:0x0247  */
    /* JADX WARN: Code duplicated, block: B:60:0x024c  */
    /* JADX WARN: Code duplicated, block: B:66:0x027a  */
    /* JADX WARN: Code duplicated, block: B:69:0x027f  */
    /* JADX WARN: Code duplicated, block: B:73:0x028a  */
    /* JADX WARN: Code duplicated, block: B:75:0x028e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0290  */
    /* JADX WARN: Code duplicated, block: B:78:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:79:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:83:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:84:0x030c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0349 A[LOOP:0: B:86:0x0343->B:88:0x0349, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x036a A[LOOP:1: B:90:0x0364->B:92:0x036a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x0386  */
    /* JADX WARN: Code duplicated, block: B:96:0x038c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x038e  */
    /* JADX WARN: Code duplicated, block: B:99:0x039d  */
    private final Object j(Object obj) {
        Object objInvoke;
        qz00 qz00Var;
        mz00 mz00Var;
        tc00 tc00Var;
        e6x e6xVar;
        Object value;
        Object objSend;
        qz00 qz00Var2;
        e6x e6xVar2;
        String str;
        Boolean bool;
        Object obj2;
        uw00 uw00Var;
        Object qv00Var;
        vok vokVarK;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList;
        Iterator it;
        vok vokVar;
        ArrayList arrayList2;
        Iterator it2;
        double d;
        int i;
        uoy uoyVarE;
        Integer num;
        uoy uoyVarE2;
        Boolean bool2;
        euw euwVar;
        qu00 qu00Var;
        mz00 mz00Var2;
        String str5;
        Long lValueOf;
        String str6;
        gx0 gx0Var;
        String str7;
        int iHashCode;
        Long lValueOf2;
        ArrayList arrayList3;
        Iterator it3;
        ArrayList arrayList4;
        Iterator it4;
        String str8;
        Long lValueOf3;
        qu00 qu00Var2 = (qu00) this.o;
        uw00 uw00Var2 = (uw00) this.m;
        sm3 sm3Var = uw00Var2.t;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.j;
        if (b == 0) {
            hzg.W(obj);
            this.j = (byte) 1;
            if (sm3Var.send(iw00.a, this) != vo6Var) {
            }
            return vo6Var;
        }
        if (b == 1) {
            hzg.W(obj);
        } else {
            if (b == 2) {
                hzg.W(obj);
                objInvoke = obj;
                qz00Var = (qz00) objInvoke;
                if (qz00Var instanceof mz00) {
                    mz00Var = (mz00) qz00Var;
                } else {
                    mz00Var = null;
                }
                if (mz00Var != null || qu00Var2 == null) {
                    mz00Var = null;
                }
                if (mz00Var != null) {
                    this.l = qz00Var;
                    this.j = (byte) 3;
                    hys hysVar = uw00Var2.e;
                    hysVar.getClass();
                    tc00Var = new tc00(mz00Var, (byte) 4);
                    e6xVar = (e6x) hysVar.d;
                    do {
                        value = e6xVar.getValue();
                    } while (!e6xVar.k(value, tc00Var.invoke(value)));
                    objSend = sm3Var.send(kw00.a, this);
                    if (objSend != vo6Var) {
                        objSend = Unit.a;
                    }
                    if (objSend != vo6Var) {
                        qz00Var2 = qz00Var;
                    }
                    return vo6Var;
                }
                e6xVar2 = uw00Var2.r;
                str = (String) this.k;
                bool = (Boolean) this.n;
                if (qz00Var != null) {
                    if (qz00Var instanceof pz00) {
                        pz00 pz00Var = (pz00) qz00Var;
                        uw00Var2.y = pz00Var;
                        uw00Var2.k.a.m(null, rt00.a);
                        uw00Var2.m.w(pz00Var);
                        yuf yufVar = uw00Var2.g;
                        yufVar.getClass();
                        vokVarK = ((n030) yufVar.c).k();
                        str2 = pz00Var.b;
                        str3 = pz00Var.c;
                        str4 = pz00Var.d;
                        List list = pz00Var.e;
                        arrayList = new ArrayList(jz4.q(10, list));
                        it = list.iterator();
                        while (it.hasNext()) {
                            nz00 nz00Var = (nz00) it.next();
                            int i2 = nz00Var.a;
                            String str9 = nz00Var.b;
                            Iterator it5 = it;
                            String str10 = nz00Var.c;
                            ArrayList arrayList5 = nz00Var.d;
                            vokVar = vokVarK;
                            String str11 = str2;
                            String str12 = str3;
                            arrayList2 = new ArrayList(jz4.q(10, arrayList5));
                            it2 = arrayList5.iterator();
                            while (it2.hasNext()) {
                                oz00 oz00Var = (oz00) it2.next();
                                y60 y60Var = oz00Var.a;
                                Iterator it6 = it2;
                                String str13 = oz00Var.b;
                                String str14 = oz00Var.c;
                                String str15 = oz00Var.d;
                                String str16 = str4;
                                double d2 = oz00Var.e;
                                sf9 sf9VarE = sm30.E(oz00Var.f);
                                String str17 = oz00Var.g;
                                d = oz00Var.h;
                                DecimalFormat decimalFormat = wv00.a;
                                i = vv00.a[vokVar.ordinal()];
                                if (i != 1) {
                                    String str18 = wv00.a.format(new xih(n3l.i(d)).getValue());
                                    str18.getClass();
                                    uoyVarE = dpy.e(R.string.distance_kilometers_label, new apy(str18));
                                } else {
                                    if (i == 2) {
                                        k530.a();
                                        return null;
                                    }
                                    String str19 = wv00.a.format(new w3l(n3l.j(d)).getValue());
                                    str19.getClass();
                                    uoyVarE = dpy.e(R.string.distance_miles_label, new apy(str19));
                                }
                                uoy uoyVar = uoyVarE;
                                String str20 = oz00Var.i;
                                num = oz00Var.j;
                                if (num != null) {
                                    int iIntValue = num.intValue();
                                    uoyVarE2 = dpy.e(R.string.time_hours_minutes_label, dpy.f(String.valueOf(iIntValue / 60)), dpy.f(String.valueOf(iIntValue % 60)));
                                } else {
                                    uoyVarE2 = null;
                                }
                                arrayList2.add(new uv00(y60Var, str13, str14, str15, d2, sf9VarE, str17, uoyVar, str20, uoyVarE2, isg.c0(oz00Var.k), oz00Var.l, oz00Var.m));
                                it2 = it6;
                                str4 = str16;
                                qu00Var2 = qu00Var2;
                                uw00Var2 = uw00Var2;
                            }
                            arrayList.add(new gv00(i2, str9, str10, isg.c0(arrayList2)));
                            it = it5;
                            vokVarK = vokVar;
                            str2 = str11;
                            str3 = str12;
                            str4 = str4;
                            qu00Var2 = qu00Var2;
                            uw00Var2 = uw00Var2;
                        }
                        qu00Var2 = qu00Var2;
                        uw00Var = uw00Var2;
                        obj2 = null;
                        qv00Var = new sv00(new dv00(str2, str3, str4, isg.c0(arrayList), isg.c0(pz00Var.f)), null, false, jaa.b);
                    } else {
                        qu00Var2 = qu00Var2;
                        uw00Var = uw00Var2;
                        obj2 = null;
                        if (qz00Var instanceof mz00) {
                            qv00Var = new qv00(str, bool);
                        }
                    }
                    e6xVar2.getClass();
                    e6xVar2.m(obj2, qv00Var);
                    uw00Var2 = uw00Var;
                } else {
                    obj2 = null;
                }
                k530.a();
                return obj2;
                bool2 = (Boolean) this.n;
                euwVar = uw00Var2.q;
                if (qz00Var != null) {
                    if (qz00Var instanceof pz00) {
                        if (qu00Var2 != null) {
                            pz00 pz00Var2 = (pz00) qz00Var;
                            euwVar.getClass();
                            hz0 hz0Var = (hz0) euwVar.c;
                            qu00 qu00Var3 = qu00Var2;
                            str8 = qu00Var3.d;
                            if (str8 != null) {
                                lValueOf3 = Long.valueOf(str8.length());
                            } else {
                                lValueOf3 = null;
                            }
                            hz0Var.b(new mx00(lValueOf3, f9j.B(qu00Var3.a), Long.valueOf(pz00Var2.e.size()), (ae0) euwVar.d, pz00Var2.g, (Long) euwVar.e, (Long) euwVar.f, Long.valueOf(f9j.K(pz00Var2)), f9j.G(qu00Var3), pz00Var2.a));
                        }
                        pz00 pz00Var3 = (pz00) qz00Var;
                        if (Intrinsics.f(bool2, Boolean.TRUE)) {
                            ws10 ws10Var = uw00Var2.o.a.k;
                            ws10Var.getClass();
                            lValueOf2 = Long.valueOf(ws10Var.p());
                        } else {
                            lValueOf2 = null;
                        }
                        euwVar.getClass();
                        List list2 = pz00Var3.e;
                        hz0 hz0Var2 = (hz0) euwVar.c;
                        Long lValueOf4 = Long.valueOf(list2.size());
                        ae0 ae0Var = (ae0) euwVar.d;
                        Long l = (Long) euwVar.e;
                        Long l2 = (Long) euwVar.f;
                        Long lValueOf5 = Long.valueOf(f9j.K(pz00Var3));
                        arrayList3 = new ArrayList();
                        it3 = list2.iterator();
                        while (it3.hasNext()) {
                            oz4.w(arrayList3, ((nz00) it3.next()).d);
                        }
                        arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                        it4 = arrayList3.iterator();
                        while (it4.hasNext()) {
                            arrayList4.add(String.valueOf(((oz00) it4.next()).a.b));
                        }
                        hz0Var2.b(new dy00(lValueOf4, ae0Var, bool2, l, lValueOf2, l2, lValueOf5, arrayList4, pz00Var3.a));
                    } else {
                        qu00Var = qu00Var2;
                        if (qz00Var instanceof mz00) {
                            if (qu00Var != null) {
                                mz00Var2 = (mz00) qz00Var;
                                euwVar.getClass();
                                hz0 hz0Var3 = (hz0) euwVar.c;
                                str5 = qu00Var.d;
                                if (str5 != null) {
                                    lValueOf = Long.valueOf(str5.length());
                                } else {
                                    lValueOf = null;
                                }
                                List listB = f9j.B(qu00Var.a);
                                ae0 ae0Var2 = (ae0) euwVar.d;
                                if (mz00Var2.equals(lz00.a)) {
                                    gx0Var = gx0.TimeOut;
                                } else if (mz00Var2.equals(iz00.a)) {
                                    gx0Var = gx0.RateLimit;
                                } else if (!mz00Var2.equals(hz00.a) || mz00Var2.equals(gz00.a)) {
                                    gx0Var = gx0.Generic;
                                } else if (mz00Var2 instanceof jz00) {
                                    str7 = ((jz00) mz00Var2).a;
                                    if (str7 == null) {
                                        gx0Var = gx0.Unknown;
                                    } else {
                                        iHashCode = str7.hashCode();
                                        if (iHashCode != -1093641006) {
                                            if (iHashCode != -416182837) {
                                                if (iHashCode != -224417363 && str7.equals("not_enough_data")) {
                                                    gx0Var = gx0.NotEnoughData;
                                                } else {
                                                    gx0Var = gx0.Unknown;
                                                }
                                            } else if (str7.equals("not_trip_planning")) {
                                                gx0Var = gx0.NotATrip;
                                            } else {
                                                gx0Var = gx0.Unknown;
                                            }
                                        } else if (str7.equals("duration_too_long")) {
                                            gx0Var = gx0.DatesTooLong;
                                        } else {
                                            gx0Var = gx0.Unknown;
                                        }
                                    }
                                } else {
                                    if (!(mz00Var2 instanceof kz00)) {
                                        k530.a();
                                        return null;
                                    }
                                    str6 = ((kz00) mz00Var2).a;
                                    if (Intrinsics.f(str6, RtspHeaders.Values.TIMEOUT)) {
                                        gx0Var = gx0.TimeOut;
                                    } else if (Intrinsics.f(str6, "task_failure")) {
                                        gx0Var = gx0.Generic;
                                    } else {
                                        gx0Var = gx0.Unknown;
                                    }
                                }
                                hz0Var3.b(new lx00(lValueOf, listB, ae0Var2, gx0Var, (Long) euwVar.e, (Long) euwVar.f, f9j.G(qu00Var)));
                            }
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            }
            if (b != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qz00Var2 = (qz00) this.l;
            hzg.W(obj);
        }
        qz00Var = qz00Var2;
        bool2 = (Boolean) this.n;
        euwVar = uw00Var2.q;
        if (qz00Var != null) {
            if (qz00Var instanceof pz00) {
                if (qu00Var2 != null) {
                    pz00 pz00Var4 = (pz00) qz00Var;
                    euwVar.getClass();
                    hz0 hz0Var4 = (hz0) euwVar.c;
                    qu00 qu00Var4 = qu00Var2;
                    str8 = qu00Var4.d;
                    if (str8 != null) {
                        lValueOf3 = Long.valueOf(str8.length());
                    } else {
                        lValueOf3 = null;
                    }
                    hz0Var4.b(new mx00(lValueOf3, f9j.B(qu00Var4.a), Long.valueOf(pz00Var4.e.size()), (ae0) euwVar.d, pz00Var4.g, (Long) euwVar.e, (Long) euwVar.f, Long.valueOf(f9j.K(pz00Var4)), f9j.G(qu00Var4), pz00Var4.a));
                }
                pz00 pz00Var5 = (pz00) qz00Var;
                if (Intrinsics.f(bool2, Boolean.TRUE)) {
                    ws10 ws10Var2 = uw00Var2.o.a.k;
                    ws10Var2.getClass();
                    lValueOf2 = Long.valueOf(ws10Var2.p());
                } else {
                    lValueOf2 = null;
                }
                euwVar.getClass();
                List list3 = pz00Var5.e;
                hz0 hz0Var5 = (hz0) euwVar.c;
                Long lValueOf6 = Long.valueOf(list3.size());
                ae0 ae0Var3 = (ae0) euwVar.d;
                Long l3 = (Long) euwVar.e;
                Long l4 = (Long) euwVar.f;
                Long lValueOf7 = Long.valueOf(f9j.K(pz00Var5));
                arrayList3 = new ArrayList();
                it3 = list3.iterator();
                while (it3.hasNext()) {
                    oz4.w(arrayList3, ((nz00) it3.next()).d);
                }
                arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(String.valueOf(((oz00) it4.next()).a.b));
                }
                hz0Var5.b(new dy00(lValueOf6, ae0Var3, bool2, l3, lValueOf2, l4, lValueOf7, arrayList4, pz00Var5.a));
            } else {
                qu00Var = qu00Var2;
                if (qz00Var instanceof mz00) {
                    if (qu00Var != null) {
                        mz00Var2 = (mz00) qz00Var;
                        euwVar.getClass();
                        hz0 hz0Var6 = (hz0) euwVar.c;
                        str5 = qu00Var.d;
                        if (str5 != null) {
                            lValueOf = Long.valueOf(str5.length());
                        } else {
                            lValueOf = null;
                        }
                        List listB2 = f9j.B(qu00Var.a);
                        ae0 ae0Var4 = (ae0) euwVar.d;
                        if (mz00Var2.equals(lz00.a)) {
                            gx0Var = gx0.TimeOut;
                        } else if (mz00Var2.equals(iz00.a)) {
                            gx0Var = gx0.RateLimit;
                        } else if (!mz00Var2.equals(hz00.a)) {
                            gx0Var = gx0.Generic;
                        } else if (mz00Var2 instanceof jz00) {
                            str7 = ((jz00) mz00Var2).a;
                            if (str7 == null) {
                                gx0Var = gx0.Unknown;
                            } else {
                                iHashCode = str7.hashCode();
                                if (iHashCode != -1093641006) {
                                    if (iHashCode != -416182837) {
                                        if (iHashCode != -224417363) {
                                            gx0Var = gx0.Unknown;
                                        } else {
                                            gx0Var = gx0.NotEnoughData;
                                        }
                                    } else if (str7.equals("not_trip_planning")) {
                                        gx0Var = gx0.NotATrip;
                                    } else {
                                        gx0Var = gx0.Unknown;
                                    }
                                } else if (str7.equals("duration_too_long")) {
                                    gx0Var = gx0.Unknown;
                                } else {
                                    gx0Var = gx0.DatesTooLong;
                                }
                            }
                        } else {
                            if (!(mz00Var2 instanceof kz00)) {
                                k530.a();
                                return null;
                            }
                            str6 = ((kz00) mz00Var2).a;
                            if (Intrinsics.f(str6, RtspHeaders.Values.TIMEOUT)) {
                                gx0Var = gx0.TimeOut;
                            } else if (Intrinsics.f(str6, "task_failure")) {
                                gx0Var = gx0.Generic;
                            } else {
                                gx0Var = gx0.Unknown;
                            }
                        }
                        hz0Var6.b(new lx00(lValueOf, listB2, ae0Var4, gx0Var, (Long) euwVar.e, (Long) euwVar.f, f9j.G(qu00Var)));
                    }
                }
            }
            return Unit.a;
        }
        k530.a();
        return null;
        Function1 function1 = (Function1) this.i;
        this.j = (byte) 2;
        objInvoke = function1.invoke(this);
        if (objInvoke != vo6Var) {
            qz00Var = (qz00) objInvoke;
            if (qz00Var instanceof mz00) {
                mz00Var = (mz00) qz00Var;
            } else {
                mz00Var = null;
            }
            if (mz00Var != null) {
                mz00Var = null;
            } else {
                mz00Var = null;
            }
            if (mz00Var != null) {
                e6xVar2 = uw00Var2.r;
                str = (String) this.k;
                bool = (Boolean) this.n;
                if (qz00Var != null) {
                    if (qz00Var instanceof pz00) {
                        pz00 pz00Var6 = (pz00) qz00Var;
                        uw00Var2.y = pz00Var6;
                        uw00Var2.k.a.m(null, rt00.a);
                        uw00Var2.m.w(pz00Var6);
                        yuf yufVar2 = uw00Var2.g;
                        yufVar2.getClass();
                        vokVarK = ((n030) yufVar2.c).k();
                        str2 = pz00Var6.b;
                        str3 = pz00Var6.c;
                        str4 = pz00Var6.d;
                        List list4 = pz00Var6.e;
                        arrayList = new ArrayList(jz4.q(10, list4));
                        it = list4.iterator();
                        while (it.hasNext()) {
                            nz00 nz00Var2 = (nz00) it.next();
                            int i3 = nz00Var2.a;
                            String str21 = nz00Var2.b;
                            Iterator it7 = it;
                            String str110 = nz00Var2.c;
                            ArrayList arrayList6 = nz00Var2.d;
                            vokVar = vokVarK;
                            String str111 = str2;
                            String str112 = str3;
                            arrayList2 = new ArrayList(jz4.q(10, arrayList6));
                            it2 = arrayList6.iterator();
                            while (it2.hasNext()) {
                                oz00 oz00Var2 = (oz00) it2.next();
                                y60 y60Var2 = oz00Var2.a;
                                Iterator it8 = it2;
                                String str113 = oz00Var2.b;
                                String str114 = oz00Var2.c;
                                String str115 = oz00Var2.d;
                                String str116 = str4;
                                double d3 = oz00Var2.e;
                                sf9 sf9VarE2 = sm30.E(oz00Var2.f);
                                String str117 = oz00Var2.g;
                                d = oz00Var2.h;
                                DecimalFormat decimalFormat2 = wv00.a;
                                i = vv00.a[vokVar.ordinal()];
                                if (i != 1) {
                                    String str118 = wv00.a.format(new xih(n3l.i(d)).getValue());
                                    str118.getClass();
                                    uoyVarE = dpy.e(R.string.distance_kilometers_label, new apy(str118));
                                } else {
                                    if (i == 2) {
                                        k530.a();
                                        return null;
                                    }
                                    String str119 = wv00.a.format(new w3l(n3l.j(d)).getValue());
                                    str119.getClass();
                                    uoyVarE = dpy.e(R.string.distance_miles_label, new apy(str119));
                                }
                                uoy uoyVar2 = uoyVarE;
                                String str22 = oz00Var2.i;
                                num = oz00Var2.j;
                                if (num != null) {
                                    int iIntValue2 = num.intValue();
                                    uoyVarE2 = dpy.e(R.string.time_hours_minutes_label, dpy.f(String.valueOf(iIntValue2 / 60)), dpy.f(String.valueOf(iIntValue2 % 60)));
                                } else {
                                    uoyVarE2 = null;
                                }
                                arrayList2.add(new uv00(y60Var2, str113, str114, str115, d3, sf9VarE2, str117, uoyVar2, str22, uoyVarE2, isg.c0(oz00Var2.k), oz00Var2.l, oz00Var2.m));
                                it2 = it8;
                                str4 = str116;
                                qu00Var2 = qu00Var2;
                                uw00Var2 = uw00Var2;
                            }
                            arrayList.add(new gv00(i3, str21, str110, isg.c0(arrayList2)));
                            it = it7;
                            vokVarK = vokVar;
                            str2 = str111;
                            str3 = str112;
                            str4 = str4;
                            qu00Var2 = qu00Var2;
                            uw00Var2 = uw00Var2;
                        }
                        qu00Var2 = qu00Var2;
                        uw00Var = uw00Var2;
                        obj2 = null;
                        qv00Var = new sv00(new dv00(str2, str3, str4, isg.c0(arrayList), isg.c0(pz00Var6.f)), null, false, jaa.b);
                    } else {
                        qu00Var2 = qu00Var2;
                        uw00Var = uw00Var2;
                        obj2 = null;
                        if (qz00Var instanceof mz00) {
                            qv00Var = new qv00(str, bool);
                        }
                    }
                    e6xVar2.getClass();
                    e6xVar2.m(obj2, qv00Var);
                    uw00Var2 = uw00Var;
                } else {
                    obj2 = null;
                }
                k530.a();
                return obj2;
            }
            this.l = qz00Var;
            this.j = (byte) 3;
            hys hysVar2 = uw00Var2.e;
            hysVar2.getClass();
            tc00Var = new tc00(mz00Var, (byte) 4);
            e6xVar = (e6x) hysVar2.d;
            do {
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, tc00Var.invoke(value)));
            objSend = sm3Var.send(kw00.a, this);
            if (objSend != vo6Var) {
                objSend = Unit.a;
            }
            if (objSend != vo6Var) {
                qz00Var2 = qz00Var;
                qz00Var = qz00Var2;
            }
            bool2 = (Boolean) this.n;
            euwVar = uw00Var2.q;
            if (qz00Var != null) {
                if (qz00Var instanceof pz00) {
                    if (qu00Var2 != null) {
                        pz00 pz00Var7 = (pz00) qz00Var;
                        euwVar.getClass();
                        hz0 hz0Var7 = (hz0) euwVar.c;
                        qu00 qu00Var5 = qu00Var2;
                        str8 = qu00Var5.d;
                        if (str8 != null) {
                            lValueOf3 = Long.valueOf(str8.length());
                        } else {
                            lValueOf3 = null;
                        }
                        hz0Var7.b(new mx00(lValueOf3, f9j.B(qu00Var5.a), Long.valueOf(pz00Var7.e.size()), (ae0) euwVar.d, pz00Var7.g, (Long) euwVar.e, (Long) euwVar.f, Long.valueOf(f9j.K(pz00Var7)), f9j.G(qu00Var5), pz00Var7.a));
                    }
                    pz00 pz00Var8 = (pz00) qz00Var;
                    if (Intrinsics.f(bool2, Boolean.TRUE)) {
                        ws10 ws10Var3 = uw00Var2.o.a.k;
                        ws10Var3.getClass();
                        lValueOf2 = Long.valueOf(ws10Var3.p());
                    } else {
                        lValueOf2 = null;
                    }
                    euwVar.getClass();
                    List list5 = pz00Var8.e;
                    hz0 hz0Var8 = (hz0) euwVar.c;
                    Long lValueOf8 = Long.valueOf(list5.size());
                    ae0 ae0Var5 = (ae0) euwVar.d;
                    Long l5 = (Long) euwVar.e;
                    Long l6 = (Long) euwVar.f;
                    Long lValueOf9 = Long.valueOf(f9j.K(pz00Var8));
                    arrayList3 = new ArrayList();
                    it3 = list5.iterator();
                    while (it3.hasNext()) {
                        oz4.w(arrayList3, ((nz00) it3.next()).d);
                    }
                    arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                    it4 = arrayList3.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(String.valueOf(((oz00) it4.next()).a.b));
                    }
                    hz0Var8.b(new dy00(lValueOf8, ae0Var5, bool2, l5, lValueOf2, l6, lValueOf9, arrayList4, pz00Var8.a));
                } else {
                    qu00Var = qu00Var2;
                    if (qz00Var instanceof mz00) {
                        if (qu00Var != null) {
                            mz00Var2 = (mz00) qz00Var;
                            euwVar.getClass();
                            hz0 hz0Var9 = (hz0) euwVar.c;
                            str5 = qu00Var.d;
                            if (str5 != null) {
                                lValueOf = Long.valueOf(str5.length());
                            } else {
                                lValueOf = null;
                            }
                            List listB3 = f9j.B(qu00Var.a);
                            ae0 ae0Var6 = (ae0) euwVar.d;
                            if (mz00Var2.equals(lz00.a)) {
                                gx0Var = gx0.TimeOut;
                            } else if (mz00Var2.equals(iz00.a)) {
                                gx0Var = gx0.RateLimit;
                            } else if (!mz00Var2.equals(hz00.a)) {
                                gx0Var = gx0.Generic;
                            } else if (mz00Var2 instanceof jz00) {
                                str7 = ((jz00) mz00Var2).a;
                                if (str7 == null) {
                                    gx0Var = gx0.Unknown;
                                } else {
                                    iHashCode = str7.hashCode();
                                    if (iHashCode != -1093641006) {
                                        if (iHashCode != -416182837) {
                                            if (iHashCode != -224417363) {
                                                gx0Var = gx0.Unknown;
                                            } else {
                                                gx0Var = gx0.NotEnoughData;
                                            }
                                        } else if (str7.equals("not_trip_planning")) {
                                            gx0Var = gx0.NotATrip;
                                        } else {
                                            gx0Var = gx0.Unknown;
                                        }
                                    } else if (str7.equals("duration_too_long")) {
                                        gx0Var = gx0.Unknown;
                                    } else {
                                        gx0Var = gx0.DatesTooLong;
                                    }
                                }
                            } else {
                                if (!(mz00Var2 instanceof kz00)) {
                                    k530.a();
                                    return null;
                                }
                                str6 = ((kz00) mz00Var2).a;
                                if (Intrinsics.f(str6, RtspHeaders.Values.TIMEOUT)) {
                                    gx0Var = gx0.TimeOut;
                                } else if (Intrinsics.f(str6, "task_failure")) {
                                    gx0Var = gx0.Generic;
                                } else {
                                    gx0Var = gx0.Unknown;
                                }
                            }
                            hz0Var9.b(new lx00(lValueOf, listB3, ae0Var6, gx0Var, (Long) euwVar.e, (Long) euwVar.f, f9j.G(qu00Var)));
                        }
                    }
                }
                return Unit.a;
            }
            k530.a();
            return null;
        }
        return vo6Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                x61 x61Var = new x61((AndroidLifecyclePlugin) this.n, (l91) obj2, (String) this.l, (String) this.m, continuation);
                x61Var.i = obj;
                return x61Var;
            case 1:
                x61 x61Var2 = new x61(this.n, obj2, continuation, (byte) 1);
                x61Var2.m = obj;
                return x61Var2;
            case 2:
                return new x61((siv) this.n, (AreaImagePreCacheWorker) obj2, (String) this.l, continuation);
            case 3:
                x61 x61Var3 = new x61((xf2) obj2, continuation);
                x61Var3.i = obj;
                return x61Var3;
            case 4:
                return new x61((bw4) this.m, continuation, (bw4) this.n, (ListLeaveArguments) obj2);
            case 5:
                return new x61(this.n, obj2, continuation, (byte) 5);
            case 6:
                x61 x61Var4 = new x61(this.n, obj2, continuation, (byte) 6);
                x61Var4.i = obj;
                return x61Var4;
            case 7:
                return new x61((Function2) this.m, (String) this.k, (r2n) this.i, (o2n) this.n, (add) obj2, continuation);
            case 8:
                return new x61(this.m, this.i, this.n, obj2, continuation, (byte) 8);
            case 9:
                return new x61(this.m, this.i, this.n, obj2, continuation, (byte) 9);
            case 10:
                return new x61(this.i, this.n, obj2, continuation, (byte) 10);
            case 11:
                return new x61(this.m, this.i, this.n, obj2, continuation, (byte) 11);
            case 12:
                return new x61(this.i, this.n, obj2, continuation, (byte) 12);
            case 13:
                return new x61((uw00) this.m, (Function1) this.i, (String) this.k, (Boolean) this.n, (qu00) obj2, continuation);
            default:
                return new x61((b020) this.k, (l220) this.l, (j220) this.m, (e020) this.n, (sji) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
        }
        return ((x61) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0257  */
    /* JADX WARN: Code duplicated, block: B:101:0x027f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0283  */
    /* JADX WARN: Code duplicated, block: B:104:0x028a  */
    /* JADX WARN: Code duplicated, block: B:106:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:107:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:144:0x037b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0383  */
    /* JADX WARN: Code duplicated, block: B:147:0x038e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0395  */
    /* JADX WARN: Code duplicated, block: B:163:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:201:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:202:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:204:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:205:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:207:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:208:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:210:0x04df  */
    /* JADX WARN: Code duplicated, block: B:212:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:214:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:216:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:256:0x0646 A[Catch: all -> 0x0659, TryCatch #5 {all -> 0x0659, all -> 0x0532, blocks: (B:254:0x0640, B:256:0x0646, B:259:0x065b, B:253:0x0638, B:226:0x052b, B:251:0x0624, B:236:0x0560, B:240:0x0596, B:242:0x059e, B:247:0x05ab), top: B:378:0x0512 }] */
    /* JADX WARN: Code duplicated, block: B:306:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:309:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:312:0x0801  */
    /* JADX WARN: Code duplicated, block: B:316:0x08b8 A[LOOP:1: B:314:0x08b5->B:316:0x08b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:320:0x0908  */
    /* JADX WARN: Code duplicated, block: B:324:0x091d A[PHI: r2 r15 r20
  0x091d: PHI (r2v21 m7h) = (r2v18 m7h), (r2v24 m7h) binds: [B:322:0x091a, B:296:0x0713] A[DONT_GENERATE, DONT_INLINE]
  0x091d: PHI (r15v6 ??) = (r15v19 ??), (r15v16 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) binds: [B:322:0x091a, B:296:0x0713] A[DONT_GENERATE, DONT_INLINE]
  0x091d: PHI (r20v4 i6t) = (r8v1 i6t), (r20v5 i6t) binds: [B:322:0x091a, B:296:0x0713] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:327:0x0934 A[PHI: r15 r20
  0x0934: PHI (r15v7 ??) = (r15v18 ??), (r15v17 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) binds: [B:325:0x0931, B:295:0x0704] A[DONT_GENERATE, DONT_INLINE]
  0x0934: PHI (r20v6 i6t) = (r20v4 i6t), (r20v7 i6t) binds: [B:325:0x0931, B:295:0x0704] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:330:0x0964  */
    /* JADX WARN: Code duplicated, block: B:333:0x0969  */
    /* JADX WARN: Code duplicated, block: B:76:0x01be  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d4 A[PHI: r7
  0x01d4: PHI (r7v51 java.lang.Object) = (r7v57 java.lang.Object), (r7v73 java.lang.Object) binds: [B:77:0x01d0, B:74:0x01b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:81:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:84:0x0208  */
    /* JADX WARN: Code duplicated, block: B:86:0x020c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0217  */
    /* JADX WARN: Code duplicated, block: B:91:0x022c A[PHI: r7
  0x022c: PHI (r7v58 x1n) = (r7v52 x1n), (r7v52 x1n), (r7v75 x1n) binds: [B:87:0x0215, B:89:0x0228, B:73:0x01ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x0248  */
    /* JADX WARN: Code duplicated, block: B:95:0x024b  */
    /* JADX WARN: Code duplicated, block: B:96:0x024d A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r15v7, types: [java.lang.Object, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r3v25, types: [sm3] */
    /* JADX WARN: Type inference failed for: r5v22, types: [xf2] */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v11, types: [mil] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [mil] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x02c8 -> B:76:0x01be). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r34) {
        /*
            Method dump skipped, instruction units count: 2642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x61.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x61(bw4 bw4Var, Continuation continuation, bw4 bw4Var2, ListLeaveArguments listLeaveArguments) {
        super(2, continuation);
        this.h = (byte) 4;
        this.m = bw4Var;
        this.n = bw4Var2;
        this.o = listLeaveArguments;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x61(siv sivVar, AreaImagePreCacheWorker areaImagePreCacheWorker, String str, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 2;
        this.n = sivVar;
        this.o = areaImagePreCacheWorker;
        this.l = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x61(xf2 xf2Var, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 3;
        this.o = xf2Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x61(b020 b020Var, l220 l220Var, j220 j220Var, e020 e020Var, sji sjiVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 14;
        this.k = b020Var;
        this.l = l220Var;
        this.m = j220Var;
        this.n = e020Var;
        this.o = sjiVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x61(AndroidLifecyclePlugin androidLifecyclePlugin, l91 l91Var, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.n = androidLifecyclePlugin;
        this.o = l91Var;
        this.l = str;
        this.m = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x61(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.m = obj;
        this.i = obj2;
        this.n = obj3;
        this.o = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x61(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.n = obj2;
        this.o = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x61(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.n = obj;
        this.o = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x61(Function2 function2, String str, r2n r2nVar, o2n o2nVar, add addVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 7;
        this.m = function2;
        this.k = str;
        this.i = r2nVar;
        this.n = o2nVar;
        this.o = addVar;
    }
}
