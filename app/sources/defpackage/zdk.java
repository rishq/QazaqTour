package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.util.Log;
import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.CallerData;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.model.MapIdentifier;
import com.google.firebase.sessions.SessionLifecycleService;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.InstrumentedConfig;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.chrono.ChronoZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.zip.Inflater;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zdk implements two, i9e, kox {
    public static zdk f;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;

    public zdk(mr4 mr4Var, Set set, g18 g18Var, pv5 pv5Var) {
        p9b p9bVar;
        set.getClass();
        g18Var.getClass();
        this.b = mr4Var;
        this.c = set;
        switch (g18Var.a) {
            case 0:
                p9bVar = new p9b(((e08) g18Var.b).b.c.b, set);
                break;
            default:
                p9bVar = new p9b(((e08) g18Var.b).b.c.b, set);
                break;
        }
        Set set2 = (Set) p9bVar.c;
        int iA = rjk.a(jz4.q(10, set2));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj : set2) {
            linkedHashMap.put(obj, ((Context) p9bVar.d).checkSelfPermission(((ajl) obj).a.getPermissionString()) == 0 ? pjl.Granted : pjl.NotRequested);
        }
        e6x e6xVarO = al6.O(linkedHashMap);
        this.d = e6xVarO;
        this.e = oo3.U(new s4j(e6xVarO, pv5Var, (byte) 9), (mr4) this.b, new t4x(5000L, Long.MAX_VALUE), hjl.a);
    }

    public static tp10 I(tp10 tp10Var, yi10 yi10Var) {
        tp10Var.getClass();
        return tp10Var instanceof sp10 ? s2j.Z((sp10) tp10Var, new qyj(yi10Var, HttpConstants.CR)) : tp10Var;
    }

    public static zrj O(b40 b40Var) {
        Object localPath;
        long remoteId = b40Var.getRemoteId();
        int photoCount = b40Var.getPhotoCount();
        List<a8k> mapPhotos = b40Var.getMapPhotos();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = mapPhotos.iterator();
        while (true) {
            localPath = null;
            if (!it.hasNext()) {
                break;
            }
            pd00 trailPhoto = ((a8k) it.next()).getTrailPhoto();
            localPath = trailPhoto != null ? trailPhoto.getLocalPath() : null;
            if (localPath != null) {
                arrayList.add(localPath);
            }
        }
        for (Object obj : arrayList) {
            if (!StringsKt.T((String) obj)) {
                localPath = obj;
                break;
            }
        }
        return new zrj(photoCount, remoteId, (String) localPath);
    }

    public static MapIdentifier P(b40 b40Var) {
        long remoteId = b40Var.getRemoteId();
        Long lValueOf = Long.valueOf(remoteId);
        if (remoteId <= 0) {
            lValueOf = null;
        }
        long localId = b40Var.getLocalId();
        Long lValueOf2 = Long.valueOf(localId);
        if (localId <= 0) {
            lValueOf2 = null;
        }
        long trailId = b40Var.getTrailId();
        return new MapIdentifier(lValueOf, lValueOf2, trailId > 0 ? Long.valueOf(trailId) : null, b40Var.getSlug());
    }

    public static tp10 R(tp10 tp10Var, boolean z) {
        tp10Var.getClass();
        if ((tp10Var instanceof pp10) || (tp10Var instanceof op10)) {
            return tp10Var;
        }
        if (tp10Var instanceof qp10) {
            sp10 sp10Var = (sp10) tp10Var;
            if (sp10Var instanceof qp10) {
                qp10 qp10Var = (qp10) sp10Var;
                cm10 cm10Var = qp10Var.c;
                cm10Var.getClass();
                return qp10.c(qp10Var, null, cm10.d(cm10Var, z, null, null, 126), null, 5);
            }
            if (sp10Var instanceof rp10) {
                return sp10Var;
            }
            k530.a();
            return null;
        }
        if (!(tp10Var instanceof rp10)) {
            k530.a();
            return null;
        }
        rp10 rp10Var = (rp10) tp10Var;
        bm10 bm10Var = rp10Var.c;
        cpy cpyVar = bm10Var.b;
        cpy cpyVar2 = bm10Var.c;
        ufx ufxVar = bm10Var.d;
        am10 am10Var = bm10Var.e;
        boolean z2 = bm10Var.f;
        cpyVar.getClass();
        ufxVar.getClass();
        am10Var.getClass();
        return rp10.c(rp10Var, null, new bm10(z, cpyVar, cpyVar2, ufxVar, am10Var, z2), null, 5);
    }

    public static String T(b40 b40Var) {
        wq10 user = b40Var.getUser();
        if (user == null) {
            return null;
        }
        String strB0 = CollectionsKt.b0(w52.v(new String[]{user.getFirstName(), user.getLastName()}), ServerSentEventKt.SPACE, null, null, null, 62);
        if (StringsKt.T(strB0)) {
            return null;
        }
        return strB0;
    }

    public static tp10 f(tp10 tp10Var) {
        tp10Var.getClass();
        return tp10Var instanceof sp10 ? s2j.Z((sp10) tp10Var, new bek((byte) 29)) : tp10Var;
    }

    public static zdk m() {
        zdk zdkVar = f;
        if (zdkVar != null) {
            return zdkVar;
        }
        zdk zdkVar2 = new zdk((byte) 29);
        f = zdkVar2;
        return zdkVar2;
    }

    public static Message n(int i, ArrayList arrayList) {
        Object obj;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((Message) obj2).what == i) {
                arrayList2.add(obj2);
            }
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long when = ((Message) next).getWhen();
                do {
                    Object next2 = it.next();
                    long when2 = ((Message) next2).getWhen();
                    if (when < when2) {
                        next = next2;
                        when = when2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (Message) obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object A(List list, y20 y20Var, cn10 cn10Var, yk6 yk6Var) throws Throwable {
        u9l u9lVar;
        if (yk6Var instanceof u9l) {
            u9lVar = (u9l) yk6Var;
            int i = u9lVar.l;
            if ((i & Level.ALL_INT) != 0) {
                u9lVar.l = i - Level.ALL_INT;
            } else {
                u9lVar = new u9l(this, yk6Var);
            }
        } else {
            u9lVar = new u9l(this, yk6Var);
        }
        Object objS = u9lVar.j;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = u9lVar.l;
        if (i2 == 0) {
            hzg.W(objS);
            u9lVar.h = list;
            u9lVar.i = y20Var;
            u9lVar.l = 1;
            objS = S(cn10Var, u9lVar);
            if (objS != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            List list2 = u9lVar.h;
            hzg.W(objS);
            return objS;
        }
        y20Var = u9lVar.i;
        list = u9lVar.h;
        hzg.W(objS);
        u9lVar.h = null;
        u9lVar.i = null;
        u9lVar.l = 2;
        Object objB = ((cj10) objS).b(list, y20Var, u9lVar);
        return objB == obj ? obj : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object C(tp10 tp10Var, y20 y20Var, yk6 yk6Var) {
        v9l v9lVar;
        if (yk6Var instanceof v9l) {
            v9lVar = (v9l) yk6Var;
            int i = v9lVar.k;
            if ((i & Level.ALL_INT) != 0) {
                v9lVar.k = i - Level.ALL_INT;
            } else {
                v9lVar = new v9l(this, yk6Var);
            }
        } else {
            v9lVar = new v9l(this, yk6Var);
        }
        Object objA = v9lVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = v9lVar.k;
        if (i2 == 0) {
            hzg.W(objA);
            if (tp10Var != null) {
                if ((tp10Var instanceof pp10) || (tp10Var instanceof op10)) {
                    return tp10Var;
                }
                if (tp10Var instanceof sp10) {
                    cj10 cj10Var = (cj10) this.d;
                    if (cj10Var != null) {
                        v9lVar.h = tp10Var;
                        v9lVar.k = 1;
                        objA = cj10Var.a((sp10) tp10Var, y20Var, v9lVar);
                        if (objA == vo6Var) {
                            return vo6Var;
                        }
                    }
                    return (sp10) tp10Var;
                }
            }
            k530.a();
            return null;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        tp10Var = v9lVar.h;
        hzg.W(objA);
        sp10 sp10Var = (sp10) objA;
        if (sp10Var != null) {
            return sp10Var;
        }
        return (sp10) tp10Var;
    }

    public void D(i73 i73Var) {
        synchronized (this.b) {
            try {
                if (w(i73Var)) {
                    vow vowVar = (vow) this.d;
                    if (!vowVar.c) {
                        vowVar.c = true;
                        ((Handler) this.c).removeCallbacksAndMessages(vowVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void E(Message message) {
        LinkedBlockingDeque linkedBlockingDeque = (LinkedBlockingDeque) this.d;
        if (!linkedBlockingDeque.offer(message)) {
            Log.d("SessionLifecycleClient", "Failed to enqueue message " + message.what + ". Dropping.");
            return;
        }
        Log.d("SessionLifecycleClient", "Queued message " + message.what + ". Queue size " + linkedBlockingDeque.size());
    }

    public void F(i73 i73Var) {
        synchronized (this.b) {
            try {
                if (w(i73Var)) {
                    vow vowVar = (vow) this.d;
                    if (vowVar.c) {
                        vowVar.c = false;
                        H(vowVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void H(vow vowVar) {
        Handler handler = (Handler) this.c;
        int i = vowVar.b;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            i = i == -1 ? 1500 : 2750;
        }
        handler.removeCallbacksAndMessages(vowVar);
        handler.sendMessageDelayed(Message.obtain(handler, 0, vowVar), i);
    }

    public void J() {
        vow vowVar = (vow) this.e;
        if (vowVar != null) {
            this.d = vowVar;
            this.e = null;
            i73 i73Var = (i73) vowVar.a.get();
            if (i73Var == null) {
                this.d = null;
            } else {
                Handler handler = m73.q;
                handler.sendMessage(handler.obtainMessage(0, i73Var.a));
            }
        }
    }

    public isa K(lbr lbrVar, xsv xsvVar) {
        xxg xxgVar = (xxg) this.e;
        vge vgeVar = (vge) this.b;
        int i = ftp.a[lbrVar.ordinal()];
        if (i == 1) {
            return vgeVar.b(new wgw(xsvVar, wsv.PERIODIC_CACHE, xxgVar, true, null));
        }
        if (i != 2) {
            k530.a();
            return null;
        }
        if (v()) {
            return vgeVar.b(new wgw(xsvVar, wsv.PERIODIC_CACHE, xxgVar, true, null));
        }
        return null;
    }

    public xsv L(lbr lbrVar, long j, boolean z, Function0 function0, Function0 function1) {
        vge vgeVar = (vge) this.b;
        lbrVar.getClass();
        int i = ftp.a[lbrVar.ordinal()];
        if (i == 1) {
            return vgeVar.c(new pv9(z, f7i.STATE, j, lbr.FOREGROUND, ((Number) function0.invoke()).intValue(), ((Number) function1.invoke()).intValue()));
        }
        if (i != 2) {
            k530.a();
            return null;
        }
        if (!v()) {
            return null;
        }
        if (!z) {
            j++;
        }
        return vgeVar.c(new pv9(z, f7i.BKGND_STATE, j, lbr.BACKGROUND, ((Number) function0.invoke()).intValue(), ((Number) function1.invoke()).intValue()));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public Object M(long j, long j2, yk6 yk6Var) {
        x4q x4qVar;
        if (yk6Var instanceof x4q) {
            x4qVar = (x4q) yk6Var;
            int i = x4qVar.j;
            if ((i & Level.ALL_INT) != 0) {
                x4qVar.j = i - Level.ALL_INT;
            } else {
                x4qVar = new x4q(this, yk6Var);
            }
        } else {
            x4qVar = new x4q(this, yk6Var);
        }
        x4q x4qVar2 = x4qVar;
        Object obj = x4qVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = x4qVar2.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        yza yzaVar = (yza) this.b;
        y4q y4qVar = new y4q(this, j, j2, null, (byte) 0);
        z4q z4qVar = z4q.b;
        x4qVar2.j = 1;
        Object objA = yzaVar.a(y4qVar, z4qVar, x4qVar2);
        return objA == vo6Var ? vo6Var : objA;
    }

    public g1s N(b40 b40Var, to6 to6Var) {
        om9 om9Var = (om9) this.d;
        long remoteId = b40Var.getRemoteId();
        long localId = b40Var.getLocalId();
        String dataUid = b40Var.getDataUid();
        String slug = b40Var.getSlug();
        if (slug == null) {
            slug = null;
        }
        long trailId = b40Var.getTrailId();
        Long lValueOf = Long.valueOf(trailId);
        if (trailId <= 0) {
            lValueOf = null;
        }
        return oo3.U(om9Var.b(j0k.toLegacyMapIdentifier(new h40(remoteId, localId, dataUid, slug, lValueOf != null ? new g40(lValueOf.longValue()) : null))), to6Var, i5w.b, pm9.c);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public Object Q(long j, long j2, yk6 yk6Var) {
        a5q a5qVar;
        if (yk6Var instanceof a5q) {
            a5qVar = (a5q) yk6Var;
            int i = a5qVar.j;
            if ((i & Level.ALL_INT) != 0) {
                a5qVar.j = i - Level.ALL_INT;
            } else {
                a5qVar = new a5q(this, yk6Var);
            }
        } else {
            a5qVar = new a5q(this, yk6Var);
        }
        a5q a5qVar2 = a5qVar;
        Object obj = a5qVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = a5qVar2.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        yza yzaVar = (yza) this.b;
        y4q y4qVar = new y4q(this, j, j2, null, (byte) 1);
        b5q b5qVar = b5q.b;
        a5qVar2.j = 1;
        Object objA = yzaVar.a(y4qVar, b5qVar, a5qVar2);
        return objA == vo6Var ? vo6Var : objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object S(cn10 cn10Var, yk6 yk6Var) throws Throwable {
        w9l w9lVar;
        mil milVar;
        mil milVar2;
        cj10 cj10Var;
        if (yk6Var instanceof w9l) {
            w9lVar = (w9l) yk6Var;
            int i = w9lVar.l;
            if ((i & Level.ALL_INT) != 0) {
                w9lVar.l = i - Level.ALL_INT;
            } else {
                w9lVar = new w9l(this, yk6Var);
            }
        } else {
            w9lVar = new w9l(this, yk6Var);
        }
        Object obj = w9lVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = w9lVar.l;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                milVar = (oil) this.e;
                w9lVar.h = cn10Var;
                w9lVar.i = milVar;
                w9lVar.l = 1;
                if (milVar.a(w9lVar) != vo6Var) {
                }
                return vo6Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                milVar2 = w9lVar.i;
                try {
                    hzg.W(obj);
                    this.d = (cj10) obj;
                    cj10Var = (cj10) obj;
                    milVar = milVar2;
                    milVar.c(null);
                    return cj10Var;
                } catch (Throwable th) {
                    th = th;
                    milVar2.c(null);
                    throw th;
                }
            }
            mil milVar3 = w9lVar.i;
            cn10 cn10Var2 = w9lVar.h;
            hzg.W(obj);
            milVar = milVar3;
            cn10Var = cn10Var2;
            cj10Var = (cj10) this.d;
            if (cj10Var == null) {
                y9t y9tVar = (y9t) this.b;
                UpsellTrigger upsellTrigger = (UpsellTrigger) this.c;
                w9lVar.h = null;
                w9lVar.i = milVar;
                w9lVar.l = 2;
                Object objA = y9tVar.a(upsellTrigger, cn10Var, w9lVar);
                if (objA != vo6Var) {
                    mil milVar4 = milVar;
                    obj = objA;
                    milVar2 = milVar4;
                    this.d = (cj10) obj;
                    cj10Var = (cj10) obj;
                    milVar = milVar2;
                }
                return vo6Var;
            }
            milVar.c(null);
            return cj10Var;
        } catch (Throwable th2) {
            th = th2;
            milVar2 = milVar;
            milVar2.c(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    @Override // defpackage.i9e
    public Object a(boolean z, String str, String str2, yk6 yk6Var) {
        f1p f1pVar;
        w7e w7eVar;
        zae zaeVar = (zae) this.b;
        ofy ofyVar = (ofy) ((tuc) this.c).d;
        if (yk6Var instanceof f1p) {
            f1pVar = (f1p) yk6Var;
            int i = f1pVar.k;
            if ((i & Level.ALL_INT) != 0) {
                f1pVar.k = i - Level.ALL_INT;
            } else {
                f1pVar = new f1p(this, yk6Var);
            }
        } else {
            f1pVar = new f1p(this, yk6Var);
        }
        f1p f1pVar2 = f1pVar;
        Object obj = f1pVar2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = f1pVar2.k;
        if (i2 == 0) {
            hzg.W(obj);
            String str3 = zaeVar.a;
            str3.getClass();
            w7e w7eVar2 = new w7e("gallery_highlight_" + str3 + "_fetch");
            ofyVar.f(w7eVar2);
            g8e g8eVar = (g8e) this.d;
            doj dojVar = (doj) this.e;
            f1pVar2.h = w7eVar2;
            f1pVar2.k = 1;
            Object objA = g8eVar.a(dojVar, str, 20, zaeVar, f1pVar2);
            if (objA == vo6Var) {
                return vo6Var;
            }
            obj = objA;
            w7eVar = w7eVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w7eVar = f1pVar2.h;
            hzg.W(obj);
        }
        ofyVar.c(w7eVar);
        return obj;
    }

    public void b(String str, String str2) {
        this.e = ((String) this.e) + (((String) this.e).length() == 0 ? CallerData.NA : "&") + str + '=' + str2;
    }

    public void c() {
        ArrayList arrayList = new ArrayList();
        ((LinkedBlockingDeque) this.d).drainTo(arrayList);
        Message messageObtain = Message.obtain(null, 2, 0, 0);
        messageObtain.getClass();
        arrayList.add(messageObtain);
        ln1.f0(al6.J((CoroutineContext) this.b), null, null, new g5t((Object) this, (Object) arrayList, (Continuation) null, (byte) 28), 3);
    }

    public void d(esv esvVar) {
        boolean zBindService;
        esvVar.getClass();
        Messenger messenger = new Messenger(new ox((CoroutineContext) this.b));
        csv csvVar = (csv) this.e;
        a3d a3dVar = ((fsv) esvVar).a;
        a3dVar.a();
        Context applicationContext = a3dVar.a.getApplicationContext();
        applicationContext.getClass();
        Intent intent = new Intent(applicationContext, (Class<?>) SessionLifecycleService.class);
        Log.d("LifecycleServiceBinder", "Binding service to application.");
        intent.setAction(String.valueOf(Process.myPid()));
        intent.putExtra("ClientCallbackMessenger", messenger);
        intent.setPackage(applicationContext.getPackageName());
        try {
            zBindService = applicationContext.bindService(intent, csvVar, 65);
        } catch (SecurityException e) {
            Log.w("LifecycleServiceBinder", "Failed to bind session lifecycle service to application.", e);
            zBindService = false;
        }
        if (zBindService) {
            return;
        }
        try {
            applicationContext.unbindService(csvVar);
            Unit unit = Unit.a;
        } catch (IllegalArgumentException e2) {
            Log.w("LifecycleServiceBinder", "Session lifecycle service binding failed.", e2);
        }
        Log.i("LifecycleServiceBinder", "Session lifecycle service binding failed.");
    }

    public boolean e(vow vowVar, int i) {
        i73 i73Var = (i73) vowVar.a.get();
        if (i73Var == null) {
            return false;
        }
        ((Handler) this.c).removeCallbacksAndMessages(vowVar);
        Handler handler = m73.q;
        handler.sendMessage(handler.obtainMessage(1, i, 0, i73Var.a));
        return true;
    }

    public isa g(lbr lbrVar, xsv xsvVar) {
        xxg xxgVar = (xxg) this.e;
        vge vgeVar = (vge) this.b;
        lbrVar.getClass();
        int i = ftp.a[lbrVar.ordinal()];
        if (i == 1) {
            return vgeVar.b(new wgw(xsvVar, wsv.NORMAL_END, xxgVar, v(), null));
        }
        if (i != 2) {
            k530.a();
            return null;
        }
        if (v()) {
            return vgeVar.b(new wgw(xsvVar, wsv.NORMAL_END, xxgVar, true, null));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public Object h(d6s d6sVar, yk6 yk6Var) {
        b6s b6sVar;
        Object objB;
        ?? arrayList;
        String str;
        if (yk6Var instanceof b6s) {
            b6sVar = (b6s) yk6Var;
            int i = b6sVar.j;
            if ((i & Level.ALL_INT) != 0) {
                b6sVar.j = i - Level.ALL_INT;
            } else {
                b6sVar = new b6s(this, yk6Var);
            }
        } else {
            b6sVar = new b6s(this, yk6Var);
        }
        Object obj = b6sVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = b6sVar.j;
        ?? r4 = 0;
        r4 = 0;
        r4 = 0;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.c;
            c6s c6sVar = new c6s(this, d6sVar, r4, (byte) 0);
            b6sVar.j = 1;
            objB = yzaVar.b(c6sVar, b6sVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        Throwable thB = gct.b(objB);
        if (thB != null) {
            boolean z = thB instanceof NetworkDisconnectedException;
            if (!z) {
                tfj.h((tfj) this.e, "RecommendedSuggestionsRepository", "Failed to fetch recommended suggestions", thB, null, null, 24);
            }
            return z ? y5s.a : new x5s(thB);
        }
        zia ziaVar = (zia) objB;
        tfj tfjVar = (tfj) this.e;
        ziaVar.getClass();
        tfjVar.getClass();
        wia wiaVar = ziaVar.b;
        String str2 = wiaVar != null ? wiaVar.a : null;
        if (wiaVar != null && (str = wiaVar.b) != null && !StringsKt.T(str)) {
            r4 = str;
        }
        List list = ziaVar.a;
        if (list != null) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                pwb pwbVarK = uwm.K((myb) it.next(), tfjVar);
                if (pwbVarK != null) {
                    arrayList.add(pwbVarK);
                }
            }
        } else {
            arrayList = y9a.b;
        }
        arrayList.getClass();
        return new z5s((str2 == null || StringsKt.T(str2) || arrayList.isEmpty()) ? s5s.a : new t5s(str2, r4, arrayList));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object i(long j, yk6 yk6Var) {
        v4q v4qVar;
        if (yk6Var instanceof v4q) {
            v4qVar = (v4q) yk6Var;
            int i = v4qVar.j;
            if ((i & Level.ALL_INT) != 0) {
                v4qVar.j = i - Level.ALL_INT;
            } else {
                v4qVar = new v4q(this, yk6Var);
            }
        } else {
            v4qVar = new v4q(this, yk6Var);
        }
        Object obj = v4qVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = v4qVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        yza yzaVar = (yza) this.b;
        ii1 ii1Var = new ii1(this, j, null, (byte) 24);
        w4q w4qVar = w4q.b;
        v4qVar.j = 1;
        Object objA = yzaVar.a(ii1Var, w4qVar, v4qVar);
        return objA == vo6Var ? vo6Var : objA;
    }

    public void j() {
        ArrayList arrayList = new ArrayList();
        ((LinkedBlockingDeque) this.d).drainTo(arrayList);
        Message messageObtain = Message.obtain(null, 1, 0, 0);
        messageObtain.getClass();
        arrayList.add(messageObtain);
        ln1.f0(al6.J((CoroutineContext) this.b), null, null, new g5t((Object) this, (Object) arrayList, (Continuation) null, (byte) 28), 3);
    }

    public uoy k(double d) {
        boolean zIsMetric = ((n030) this.e).k().isMetric();
        String strB = ec10.b((zIsMetric ? new xih(n3l.i(d)) : new w3l(n3l.j(d))).getValue());
        strB.getClass();
        apy apyVar = new apy(strB);
        return zIsMetric ? dpy.e(R.string.distance_kilometers_label, apyVar) : dpy.e(R.string.distance_miles_label, apyVar);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0040  */
    /* JADX WARN: Code duplicated, block: B:209:0x0379  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[PHI: r3 r32
  0x007a: PHI (r3v29 kvw) = 
  (r3v1 kvw)
  (r3v1 kvw)
  (r3v1 kvw)
  (r3v1 kvw)
  (r3v1 kvw)
  (r3v1 kvw)
  (r3v1 kvw)
  (r3v1 kvw)
  (r3v6 kvw)
  (r3v6 kvw)
  (r3v1 kvw)
 binds: [B:387:0x0668, B:400:0x0685, B:401:0x0687, B:376:0x0635, B:377:0x0637, B:378:0x0639, B:379:0x063b, B:318:0x0550, B:268:0x0472, B:269:0x0474, B:24:0x0078] A[DONT_GENERATE, DONT_INLINE]
  0x007a: PHI (r32v11 java.util.Iterator) = 
  (r32v0 java.util.Iterator)
  (r32v0 java.util.Iterator)
  (r32v0 java.util.Iterator)
  (r32v0 java.util.Iterator)
  (r32v0 java.util.Iterator)
  (r32v0 java.util.Iterator)
  (r32v0 java.util.Iterator)
  (r32v0 java.util.Iterator)
  (r32v1 java.util.Iterator)
  (r32v1 java.util.Iterator)
  (r32v12 java.util.Iterator)
 binds: [B:387:0x0668, B:400:0x0685, B:401:0x0687, B:376:0x0635, B:377:0x0637, B:378:0x0639, B:379:0x063b, B:318:0x0550, B:268:0x0472, B:269:0x0474, B:24:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    public ArrayList l(lvw lvwVar, ArrayList arrayList) {
        Iterator it;
        xuo quoVar;
        d8q d8qVar;
        Object fctVar;
        Object fctVar2;
        rd4 rd4Var;
        rd4 rd4Var2;
        String str;
        lyw lywVar;
        Object next;
        ArrayList arrayList2;
        ca4 ca4Var;
        xuo xuoVar;
        kvw kvwVar = lvwVar.d;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            rxo rxoVar = (rxo) it2.next();
            kvf kvfVar = (kvf) this.e;
            kx50 kx50Var = (kx50) this.d;
            xp30 xp30Var = (xp30) this.b;
            String strA = rxoVar.a();
            if (strA == null) {
                strA = rr4.f();
            } else {
                if (StringsKt.T(strA)) {
                    strA = null;
                }
                if (strA == null) {
                    strA = rr4.f();
                }
            }
            String str2 = strA;
            if (rxoVar instanceof hic) {
                hic hicVar = (hic) rxoVar;
                np4 np4VarO = xp30Var.o(hicVar.d);
                if (np4VarO != null) {
                    String str3 = hicVar.a;
                    String str4 = hicVar.b;
                    String str5 = hicVar.c;
                    x8v x8vVar = hicVar.f;
                    quoVar = new ouo(np4VarO, x8vVar != null ? iym.P(x8vVar) : null, str3, str4, str5, str2);
                    it = it2;
                }
                it = it2;
                quoVar = null;
            } else if (rxoVar instanceof pxo) {
                pxo pxoVar = (pxo) rxoVar;
                String str6 = pxoVar.a;
                if (str6 != null) {
                    if (StringsKt.T(str6)) {
                        str6 = null;
                    }
                    if (str6 != null) {
                        quoVar = new suo(str6, pxoVar.b, str2);
                        it = it2;
                    }
                }
                it = it2;
                quoVar = null;
            } else if (rxoVar instanceof bb00) {
                bb00 bb00Var = (bb00) rxoVar;
                List list = bb00Var.c;
                if (list == null) {
                    list = y9a.b;
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    sxo sxoVarC = us5.c((ya00) it3.next());
                    if (sxoVarC != null) {
                        arrayList5.add(sxoVarC);
                    }
                }
                two.B(lvwVar, list.size() - arrayList5.size(), list.size());
                ArrayList arrayList6 = !arrayList5.isEmpty() ? arrayList5 : null;
                if (arrayList6 != null) {
                    Boolean bool = bb00Var.a;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    Boolean bool2 = bb00Var.b;
                    boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
                    x8v x8vVar2 = bb00Var.e;
                    quoVar = new wuo(zBooleanValue, zBooleanValue2, arrayList6, str2, x8vVar2 != null ? iym.P(x8vVar2) : null);
                    it = it2;
                }
                it = it2;
                quoVar = null;
            } else if (rxoVar instanceof o94) {
                o94 o94Var = (o94) rxoVar;
                List<j94> list2 = o94Var.a;
                if (list2 == null) {
                    list2 = y9a.b;
                }
                ArrayList arrayList7 = new ArrayList();
                for (j94 j94Var : list2) {
                    String title = j94Var.getTitle();
                    np4 np4VarO2 = xp30Var.o(j94Var.getClickAction());
                    if (title == null || np4VarO2 == null) {
                        ca4Var = null;
                    } else {
                        String subtitle = j94Var.getSubtitle();
                        String imageUrl = j94Var.getImageUrl();
                        q3h eventProperties = j94Var.getEventProperties();
                        ca4Var = new ca4(title, subtitle, imageUrl, np4VarO2, eventProperties != null ? iym.I(eventProperties) : null);
                    }
                    if (ca4Var != null) {
                        arrayList7.add(ca4Var);
                    }
                }
                int size = list2.size() - arrayList7.size();
                int size2 = list2.size();
                if (size == 0) {
                    arrayList2 = arrayList7;
                } else {
                    lvwVar.g(Integer.valueOf(size), "page_ui_dropped_card_carousel_items");
                    arrayList2 = arrayList7;
                    tfj.h(kvwVar, "PageUi", "Dropped " + size + " of " + size2 + " card carousel item(s)", null, null, null, 28);
                }
                ArrayList arrayList8 = !arrayList2.isEmpty() ? arrayList2 : null;
                if (arrayList8 != null) {
                    x8v x8vVar3 = o94Var.c;
                    quoVar = new kuo(arrayList8, str2, x8vVar3 != null ? iym.P(x8vVar3) : null);
                    it = it2;
                }
                it = it2;
                quoVar = null;
            } else if (rxoVar instanceof mq4) {
                mq4 mq4Var = (mq4) rxoVar;
                bj10 bj10Var = mq4Var.a;
                muo muoVarB = bj10Var != null ? kx50Var.b(bj10Var) : null;
                bj10 bj10Var2 = mq4Var.b;
                muo muoVarB2 = bj10Var2 != null ? kx50Var.b(bj10Var2) : null;
                bj10 bj10Var3 = mq4Var.c;
                muo muoVarB3 = bj10Var3 != null ? kx50Var.b(bj10Var3) : null;
                bj10 bj10Var4 = mq4Var.d;
                muo muoVarB4 = bj10Var4 != null ? kx50Var.b(bj10Var4) : null;
                if (muoVarB != null && muoVarB2 != null && muoVarB3 != null && muoVarB4 != null) {
                    quoVar = new nuo(muoVarB, muoVarB2, muoVarB3, muoVarB4, str2);
                    it = it2;
                }
                it = it2;
                quoVar = null;
            } else if (rxoVar instanceof gvk) {
                gvk gvkVar = (gvk) rxoVar;
                String str7 = gvkVar.a;
                String str8 = (str7 == null || StringsKt.T(str7)) ? null : str7;
                String str9 = gvkVar.c;
                nnx.Companion.getClass();
                Iterator it4 = knx.a().iterator();
                do {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                } while (!((nnx) next).getSerializedName().equals(str9));
                nnx nnxVar = (nnx) next;
                if (nnxVar == null) {
                    nnxVar = mnx.INSTANCE;
                }
                nnx nnxVar2 = nnxVar;
                np4 np4VarO3 = ((xp30) kx50Var.c).o(gvkVar.d);
                if (str8 != null && nnxVar2 != null && np4VarO3 != null) {
                    String str10 = gvkVar.b;
                    x8v x8vVar4 = gvkVar.f;
                    quoVar = new puo(str2, x8vVar4 != null ? iym.P(x8vVar4) : null, str8, str10, nnxVar2, np4VarO3);
                    it = it2;
                }
                it = it2;
                quoVar = null;
            } else if (rxoVar instanceof ee4) {
                ee4 ee4Var = (ee4) rxoVar;
                List list3 = ee4Var.c;
                if (list3 == null) {
                    list3 = y9a.b;
                }
                List list4 = list3;
                lng lngVar = (lng) this.c;
                ArrayList arrayList9 = new ArrayList();
                Iterator it5 = list4.iterator();
                while (it5.hasNext()) {
                    k9h k9hVar = (k9h) it5.next();
                    xp30 xp30Var2 = (xp30) lngVar.d;
                    kvw kvwVar2 = kvwVar;
                    u8h u8hVar = (u8h) lngVar.c;
                    k9hVar.getClass();
                    try {
                        ect ectVar = gct.c;
                        u8hVar.getClass();
                        fctVar = hj30.V((ze4) u8hVar.a(ze4.Companion.serializer(), k9hVar));
                    } catch (Throwable th) {
                        ect ectVar2 = gct.c;
                        fctVar = new fct(th);
                    }
                    if (fctVar instanceof fct) {
                        fctVar = null;
                    }
                    ld4 ld4Var = (ld4) fctVar;
                    try {
                        u8hVar.getClass();
                        fctVar2 = (ae4) u8hVar.a(ae4.Companion.serializer(), k9hVar);
                    } catch (Throwable th2) {
                        ect ectVar3 = gct.c;
                        fctVar2 = new fct(th2);
                    }
                    if (fctVar2 instanceof fct) {
                        fctVar2 = null;
                    }
                    ae4 ae4Var = (ae4) fctVar2;
                    if (ld4Var == null || ae4Var == null) {
                        lngVar = lngVar;
                        it5 = it5;
                        it2 = it2;
                        rd4Var = null;
                    } else {
                        String str11 = ae4Var.a;
                        String str12 = (str11 == null || StringsKt.T(str11)) ? null : str11;
                        np4 np4VarO4 = xp30Var2.o(ae4Var.f);
                        if (str12 == null || np4VarO4 == null) {
                            lngVar = lngVar;
                            it5 = it5;
                            it2 = it2;
                            rd4Var2 = null;
                        } else {
                            String str13 = ae4Var.b;
                            String str14 = (str13 == null || StringsKt.T(str13)) ? null : str13;
                            String str15 = ae4Var.c;
                            String str16 = (str15 == null || StringsKt.T(str15)) ? null : str15;
                            String str17 = ae4Var.d;
                            String str18 = (str17 == null || StringsKt.T(str17)) ? null : str17;
                            String str19 = ae4Var.e;
                            if (str19 == null) {
                                str = null;
                            } else {
                                if (StringsKt.T(str19)) {
                                    str19 = null;
                                }
                                if (str19 != null) {
                                    str = str19;
                                } else {
                                    str = null;
                                }
                            }
                            oyw oywVar = ae4Var.h;
                            if (oywVar != null) {
                                String str20 = oywVar.b;
                                if (str20 == null || StringsKt.T(str20)) {
                                    str20 = null;
                                }
                                String str21 = oywVar.a;
                                if (str21 == null || StringsKt.T(str21)) {
                                    str21 = null;
                                }
                                String str22 = oywVar.c;
                                if (str22 == null || StringsKt.T(str22)) {
                                    str22 = null;
                                }
                                syw sywVar = oywVar.d;
                                pyw pywVar = sywVar != null ? new pyw(sywVar.a, sywVar.b) : null;
                                lyw lywVar2 = new lyw(str20, str21, str22, pywVar);
                                if (str20 == null && str21 == null && str22 == null && pywVar == null) {
                                    lywVar2 = null;
                                }
                                lywVar = lywVar2;
                            } else {
                                lngVar = lngVar;
                                it2 = it2;
                                lywVar = null;
                            }
                            np4 np4VarO5 = xp30Var2.o(ae4Var.g);
                            q3h q3hVar = ae4Var.i;
                            rd4Var2 = new rd4(ld4Var, str12, str14, str16, str18, str, lywVar, np4VarO4, np4VarO5, q3hVar != null ? iym.I(q3hVar) : null);
                        }
                        rd4Var = rd4Var2;
                    }
                    if (rd4Var != null) {
                        arrayList9.add(rd4Var);
                    }
                    kvwVar = kvwVar2;
                    list4 = list4;
                    lngVar = lngVar;
                    it5 = it5;
                    it2 = it2;
                }
                kvw kvwVar3 = kvwVar;
                List list5 = list4;
                it = it2;
                int size3 = list5.size() - arrayList9.size();
                int size4 = list5.size();
                if (size3 == 0) {
                    kvwVar = kvwVar3;
                } else {
                    lvwVar.g(Integer.valueOf(size3), "page_ui_dropped_challenge_cards");
                    kvwVar = kvwVar3;
                    tfj.h(kvwVar, "PageUi", "Dropped " + size3 + " of " + size4 + " challenge card(s)", null, null, null, 28);
                }
                String str23 = ee4Var.a;
                String str24 = (str23 == null || StringsKt.T(str23)) ? null : str23;
                ArrayList arrayList10 = !arrayList9.isEmpty() ? arrayList9 : null;
                if (str24 == null || arrayList10 == null) {
                    quoVar = null;
                } else {
                    String str25 = ee4Var.b;
                    x8v x8vVar5 = ee4Var.e;
                    quoVar = new luo(str24, str25, arrayList10, str2, x8vVar5 != null ? iym.P(x8vVar5) : null);
                }
            } else {
                it = it2;
                if (rxoVar instanceof q8q) {
                    q8q q8qVar = (q8q) rxoVar;
                    List<i8q> list6 = q8qVar.a;
                    if (list6 == null) {
                        list6 = y9a.b;
                    }
                    ArrayList arrayList11 = new ArrayList();
                    for (i8q i8qVar : list6) {
                        String str26 = i8qVar.b;
                        l8q l8qVar = i8qVar.e;
                        String str27 = (str26 == null || StringsKt.T(str26)) ? null : str26;
                        Long l = l8qVar != null ? l8qVar.a : null;
                        List list7 = list6;
                        np4 np4VarO6 = xp30Var.o(i8qVar.f);
                        if (str27 == null || l == null || np4VarO6 == null) {
                            d8qVar = null;
                        } else {
                            long jLongValue = l.longValue();
                            String str28 = i8qVar.c;
                            String str29 = l8qVar != null ? l8qVar.c : null;
                            q3h q3hVar2 = i8qVar.g;
                            d8qVar = new d8q(str27, str28, jLongValue, str29, np4VarO6, q3hVar2 != null ? iym.I(q3hVar2) : null);
                        }
                        if (d8qVar != null) {
                            arrayList11.add(d8qVar);
                        }
                        list6 = list7;
                    }
                    List list8 = list6;
                    int size5 = list8.size() - arrayList11.size();
                    int size6 = list8.size();
                    if (size5 != 0) {
                        lvwVar.g(Integer.valueOf(size5), "page_ui_dropped_photo_highlights");
                        tfj.h(kvwVar, "PageUi", "Dropped " + size5 + " of " + size6 + " photo highlight(s)", null, null, null, 28);
                    }
                    if (arrayList11.isEmpty()) {
                        arrayList11 = null;
                    }
                    if (arrayList11 != null) {
                        x8v x8vVar6 = q8qVar.c;
                        quoVar = new ruo(arrayList11, str2, x8vVar6 != null ? iym.P(x8vVar6) : null);
                    } else {
                        quoVar = null;
                    }
                } else if (rxoVar instanceof iix) {
                    iix iixVar = (iix) rxoVar;
                    List<xjx> list9 = iixVar.e;
                    if (list9 == null) {
                        list9 = y9a.b;
                    }
                    ArrayList arrayList12 = new ArrayList();
                    for (xjx xjxVar : list9) {
                        xjxVar.getClass();
                        String str30 = xjxVar.a;
                        if (str30 == null || StringsKt.T(str30)) {
                            str30 = null;
                        }
                        String str31 = xjxVar.b;
                        if (str31 == null || StringsKt.T(str31)) {
                            str31 = null;
                        }
                        tuo tuoVar = (str30 == null || str31 == null) ? null : new tuo(str30, str31);
                        if (tuoVar != null) {
                            arrayList12.add(tuoVar);
                        }
                    }
                    int size7 = list9.size() - arrayList12.size();
                    int size8 = list9.size();
                    if (size7 != 0) {
                        lvwVar.g(Integer.valueOf(size7), "page_ui_dropped_subscription_features");
                        tfj.h(kvwVar, "PageUi", "Dropped " + size7 + " of " + size8 + " subscription feature(s)", null, null, null, 28);
                    }
                    nnx nnxVarF = iyi.F(iixVar.a);
                    tix tixVar = iixVar.b;
                    uuo uuoVarZ = tixVar != null ? kvf.z(tixVar) : null;
                    tix tixVar2 = iixVar.c;
                    uuo uuoVarZ2 = tixVar2 != null ? kvf.z(tixVar2) : null;
                    tix tixVar3 = iixVar.d;
                    uuo uuoVarZ3 = tixVar3 != null ? kvf.z(tixVar3) : null;
                    tz00 tz00Var = (uuoVarZ == null || uuoVarZ2 == null || uuoVarZ3 == null) ? null : new tz00(uuoVarZ, uuoVarZ2, uuoVarZ3);
                    ArrayList arrayList13 = !arrayList12.isEmpty() ? arrayList12 : null;
                    np4 np4VarO7 = ((xp30) kvfVar.b).o(iixVar.f);
                    if (nnxVarF == null || tz00Var == null || arrayList13 == null || np4VarO7 == null) {
                        quoVar = null;
                    } else {
                        uuo uuoVar = (uuo) tz00Var.b;
                        uuo uuoVar2 = (uuo) tz00Var.c;
                        uuo uuoVar3 = (uuo) tz00Var.d;
                        x8v x8vVar7 = iixVar.h;
                        quoVar = new vuo(nnxVarF, uuoVar, uuoVar2, uuoVar3, arrayList13, np4VarO7, str2, x8vVar7 != null ? iym.P(x8vVar7) : null);
                    }
                } else if (rxoVar instanceof m8o) {
                    m8o m8oVar = (m8o) rxoVar;
                    String str32 = m8oVar.a;
                    if (str32 == null || StringsKt.T(str32)) {
                        str32 = null;
                    }
                    String str33 = m8oVar.b;
                    if (str33 == null || StringsKt.T(str33)) {
                        str33 = null;
                    }
                    if (str32 == null || str33 == null) {
                        quoVar = null;
                    } else {
                        x8v x8vVar8 = m8oVar.d;
                        quoVar = new quo(str32, str33, str2, x8vVar8 != null ? iym.P(x8vVar8) : null);
                    }
                } else {
                    quoVar = null;
                }
            }
            if (quoVar == null) {
                arrayList3.add(rxoVar);
                xuoVar = null;
            } else {
                xuoVar = quoVar;
            }
            if (xuoVar != null) {
                arrayList4.add(xuoVar);
            }
            it2 = it;
        }
        two.G(lvwVar, arrayList3);
        return arrayList4;
    }

    @Override // defpackage.kox
    public void o(byte[] bArr, int i, int i2, jox joxVar, q96 q96Var) {
        yz6 yz6Var;
        int i3;
        int i4;
        int iZ;
        int i5;
        int i6;
        int iC;
        i5q i5qVar = (i5q) this.d;
        int[] iArr = i5qVar.a;
        lop lopVar = (lop) i5qVar.i;
        lop lopVar2 = (lop) this.c;
        lop lopVar3 = (lop) this.b;
        lopVar3.K(i + i2, bArr);
        lopVar3.M(i);
        Inflater inflater = (Inflater) this.e;
        if (inflater == null) {
            inflater = new Inflater();
            this.e = inflater;
        }
        String str = va20.a;
        if (lopVar3.a() > 0 && lopVar3.j() == 120 && va20.K(lopVar3, lopVar2, inflater)) {
            lopVar3.K(lopVar2.c, lopVar2.a);
        }
        int i7 = 0;
        i5qVar.c = 0;
        i5qVar.d = 0;
        i5qVar.e = 0;
        i5qVar.f = 0;
        i5qVar.g = 0;
        i5qVar.h = 0;
        lopVar.J(0);
        i5qVar.b = false;
        ArrayList arrayList = new ArrayList();
        while (lopVar3.a() >= 3) {
            int i8 = lopVar3.c;
            int iZ2 = lopVar3.z();
            int iG = lopVar3.G();
            int i9 = lopVar3.b + iG;
            if (i9 > i8) {
                lopVar3.M(i8);
                i3 = i7;
                yz6Var = null;
            } else {
                char c = 128;
                if (iZ2 != 128) {
                    switch (iZ2) {
                        case 20:
                            if (iG % 5 == 2) {
                                lopVar3.N(2);
                                Arrays.fill(iArr, i7);
                                int i10 = iG / 5;
                                int i11 = i7;
                                while (i11 < i10) {
                                    int iZ3 = lopVar3.z();
                                    char c2 = c;
                                    double dZ = lopVar3.z();
                                    double dZ2 = lopVar3.z() - 128;
                                    double dZ3 = lopVar3.z() - 128;
                                    iArr[iZ3] = va20.j((int) ((dZ3 * 1.772d) + dZ), 0, 255) | (lopVar3.z() << 24) | (va20.j((int) ((1.402d * dZ2) + dZ), 0, 255) << 16) | (va20.j((int) ((dZ - (0.34414d * dZ3)) - (dZ2 * 0.71414d)), 0, 255) << 8);
                                    i11++;
                                    c = c2;
                                    i5qVar = i5qVar;
                                }
                                i5qVar.b = true;
                            }
                            break;
                        case 21:
                            if (iG >= 4) {
                                lopVar3.N(3);
                                int i12 = iG - 4;
                                if (((128 & lopVar3.z()) != 0 ? 1 : i7) == 0) {
                                    i5 = lopVar.b;
                                    i6 = lopVar.c;
                                    if (i5 < i6 && i12 > 0) {
                                        int iMin = Math.min(i12, i6 - i5);
                                        lopVar3.k(lopVar.a, i5, iMin);
                                        lopVar.M(i5 + iMin);
                                    }
                                } else if (i12 >= 7 && (iC = lopVar3.C()) >= 4) {
                                    i5qVar.g = lopVar3.G();
                                    i5qVar.h = lopVar3.G();
                                    lopVar.J(iC - 4);
                                    i12 = iG - 11;
                                    i5 = lopVar.b;
                                    i6 = lopVar.c;
                                    if (i5 < i6) {
                                        int iMin2 = Math.min(i12, i6 - i5);
                                        lopVar3.k(lopVar.a, i5, iMin2);
                                        lopVar.M(i5 + iMin2);
                                    }
                                }
                            }
                            break;
                        case 22:
                            if (iG >= 19) {
                                i5qVar.c = lopVar3.G();
                                i5qVar.d = lopVar3.G();
                                lopVar3.N(11);
                                i5qVar.e = lopVar3.G();
                                i5qVar.f = lopVar3.G();
                            }
                            break;
                    }
                    yz6Var = null;
                    i3 = 0;
                } else {
                    if (i5qVar.c == 0 || i5qVar.d == 0 || i5qVar.g == 0 || i5qVar.h == 0 || (i4 = lopVar.c) == 0 || lopVar.b != i4 || !i5qVar.b) {
                        yz6Var = null;
                    } else {
                        lopVar.M(0);
                        int i13 = i5qVar.g * i5qVar.h;
                        int[] iArr2 = new int[i13];
                        int i14 = 0;
                        while (i14 < i13) {
                            int iZ4 = lopVar.z();
                            if (iZ4 != 0) {
                                iZ = i14 + 1;
                                iArr2[i14] = iArr[iZ4];
                            } else {
                                int iZ5 = lopVar.z();
                                if (iZ5 != 0) {
                                    iZ = ((iZ5 & 64) == 0 ? iZ5 & 63 : ((iZ5 & 63) << 8) | lopVar.z()) + i14;
                                    Arrays.fill(iArr2, i14, iZ, (iZ5 & 128) == 0 ? iArr[0] : iArr[lopVar.z()]);
                                }
                            }
                            i14 = iZ;
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, i5qVar.g, i5qVar.h, Bitmap.Config.ARGB_8888);
                        float f2 = i5qVar.e;
                        float f3 = i5qVar.c;
                        float f4 = f2 / f3;
                        float f5 = i5qVar.f;
                        float f6 = i5qVar.d;
                        yz6Var = new yz6(null, null, null, bitmapCreateBitmap, f5 / f6, 0, 0, f4, 0, Level.ALL_INT, -3.4028235E38f, i5qVar.g / f3, i5qVar.h / f6, false, -16777216, Level.ALL_INT, 0.0f, 0);
                    }
                    i3 = 0;
                    i5qVar.c = 0;
                    i5qVar.d = 0;
                    i5qVar.e = 0;
                    i5qVar.f = 0;
                    i5qVar.g = 0;
                    i5qVar.h = 0;
                    lopVar.J(0);
                    i5qVar.b = false;
                }
                lopVar3.M(i9);
            }
            if (yz6Var != null) {
                arrayList.add(yz6Var);
            }
            i7 = i3;
        }
        q96Var.accept(new u17(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public zd5 p(long j) {
        qty qtyVar = (qty) ((ya30) this.d);
        qtyVar.getClass();
        byte b = 0;
        return new zd5(new zmk(new bnk(new hty(qtyVar, j, b)).e((q0b) this.e), new bis(new wbt(this, b), (byte) 5), b), new bis(new wbt(this, (byte) 1), (byte) 6), (byte) 2);
    }

    public ycd q(long j, Function1 function1, Function2 function2, Function1 function3) {
        return p45.G(new cgu(new xnp(this, j, function1, function3, function2, null)), (io6) this.e);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005e, code lost:
    
        if (r15 == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a6, code lost:
    
        if (r15 == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a8, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a6 -> B:30:0x00a9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object s(java.util.List r14, defpackage.yk6 r15) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zdk.s(java.util.List, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00dc A[PHI: r6
  0x00dc: PHI (r6v42 java.lang.String) = (r6v41 java.lang.String), (r6v44 java.lang.String) binds: [B:39:0x00f6, B:35:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d6  */
    public ArrayList t(ArrayList arrayList, to6 to6Var) {
        ArrayList arrayList2;
        Iterator it;
        String name;
        boolean zR;
        String strT;
        c220 a220Var;
        apy apyVar;
        boolean zR2;
        cpy cpyVar;
        cpy cpyVarE;
        bpy bpyVar;
        String strK;
        String str;
        s9 s9Var = (s9) this.b;
        to6Var.getClass();
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            oji ojiVar = (oji) it2.next();
            if (ojiVar != null) {
                if (ojiVar instanceof nji) {
                    nji njiVar = (nji) ojiVar;
                    t60 t60Var = njiVar.b;
                    g120 g120Var = njiVar.a;
                    long jA = g120Var.a();
                    long jC = g120Var.c();
                    long jB = g120Var.b();
                    m80 m80Var = t60Var.l;
                    h80 h80Var = m80Var.a.c;
                    y60 y60Var = t60Var.f;
                    long j = y60Var.b;
                    s60 s60Var = t60Var.c;
                    it = it2;
                    String str2 = s60Var.d;
                    if (StringsKt.T(str2)) {
                        str2 = s60Var.c;
                    }
                    String str3 = str2;
                    double d = m80Var.a.e;
                    uoy uoyVarK = k(m80Var.b.a);
                    if (h80Var != null) {
                        if (h80Var instanceof d80) {
                            bpyVar = new bpy(R.string.easy);
                        } else if (h80Var instanceof f80) {
                            bpyVar = new bpy(R.string.moderate);
                        } else if (h80Var instanceof e80) {
                            bpyVar = new bpy(R.string.hard);
                        } else if (h80Var instanceof g80) {
                            bpyVar = new bpy(R.string.trail_difficulty_strenuous);
                        }
                        bpy bpyVar2 = bpyVar;
                        sf9 sf9VarE = sm30.E(Integer.valueOf(h80Var.a()));
                        long j2 = y60Var.d;
                        g1s g1sVarU = oo3.U(((om9) this.d).a(y60Var.b, j2), to6Var, i5w.b, pm9.c);
                        k60 k60Var = t60Var.b;
                        if (k60Var == null || (strK = k60Var.e) == null) {
                            Resources resources = (Resources) this.c;
                            h70 h70Var = t60Var.g.a;
                            strK = bb20.K(resources, h70Var.b, h70Var.f, h70Var.d);
                            if (StringsKt.T(strK)) {
                                str = null;
                            } else {
                                str = strK;
                            }
                        } else {
                            if (StringsKt.T(strK)) {
                                strK = null;
                            }
                            if (strK != null) {
                                str = strK;
                            } else {
                                Resources resources2 = (Resources) this.c;
                                h70 h70Var2 = t60Var.g.a;
                                strK = bb20.K(resources2, h70Var2.b, h70Var2.f, h70Var2.d);
                                if (StringsKt.T(strK)) {
                                    str = strK;
                                } else {
                                    str = null;
                                }
                            }
                        }
                        yhz yhzVar = new yhz(j, Double.valueOf(d), str3, uoyVarK, bpyVar2, sf9VarE, null, true, j2, g1sVarU, false, true, str, 20480);
                        y60 y60Var2 = t60Var.f;
                        a220Var = new b220(jA, jC, jB, yhzVar, new MapIdentifier(Long.valueOf(y60Var2.d), null, Long.valueOf(y60Var2.b), null, 8, null), mf5.a);
                    }
                    k530.a();
                    return null;
                }
                it = it2;
                arrayList2 = null;
                if (ojiVar instanceof lji) {
                    lji ljiVar = (lji) ojiVar;
                    g120 g120Var2 = ljiVar.a;
                    b40 b40Var = ljiVar.b;
                    long jA2 = g120Var2.a();
                    long jC2 = g120Var2.c();
                    long jB2 = g120Var2.b();
                    long localId = b40Var.getLocalId();
                    boolean z = !b40Var.getRoutes().isEmpty();
                    long remoteId = b40Var.getRemoteId();
                    Long lValueOf = Long.valueOf(remoteId);
                    if (remoteId <= 0) {
                        lValueOf = null;
                    }
                    r30 r30Var = lValueOf != null ? new r30(lValueOf.longValue()) : null;
                    String name2 = b40Var.getName();
                    String str4 = name2 == null ? "" : name2;
                    k8j location = b40Var.getLocation();
                    if (location != null) {
                        String city = location.getCity();
                        String regionName = location.getRegionName();
                        if (regionName == null) {
                            regionName = location.getRegion();
                        }
                        String strB0 = CollectionsKt.b0(w52.v(new String[]{city, regionName}), ", ", null, null, null, 62);
                        if (StringsKt.T(strB0)) {
                            strB0 = null;
                        }
                        if (strB0 != null) {
                            apyVar = new apy(strB0);
                        } else {
                            apyVar = null;
                        }
                    } else {
                        apyVar = null;
                    }
                    wq10 user = b40Var.getUser();
                    if (user != null) {
                        long remoteId2 = user.getRemoteId();
                        ws10 ws10Var = s9Var.a.k;
                        ws10Var.getClass();
                        zR2 = ws10Var.r(remoteId2);
                    } else {
                        zR2 = false;
                    }
                    if (zR2) {
                        cpyVarE = new bpy(R.string.custom_route_details_created_by_you);
                    } else {
                        String strT2 = T(b40Var);
                        if (strT2 != null) {
                            cpyVarE = dpy.e(R.string.custom_route_details_created_by, new apy(strT2));
                        } else {
                            cpyVar = null;
                        }
                        a220Var = new z120(jA2, jC2, jB2, localId, z, new dsj(r30Var, str4, apyVar, cpyVar, null, y(b40Var), true, N(b40Var, to6Var), true), O(b40Var), P(b40Var));
                    }
                    cpyVar = cpyVarE;
                    a220Var = new z120(jA2, jC2, jB2, localId, z, new dsj(r30Var, str4, apyVar, cpyVar, null, y(b40Var), true, N(b40Var, to6Var), true), O(b40Var), P(b40Var));
                } else if (ojiVar instanceof mji) {
                    mji mjiVar = (mji) ojiVar;
                    g120 g120Var3 = mjiVar.a;
                    b40 b40Var2 = mjiVar.b;
                    long jA3 = g120Var3.a();
                    long jC3 = g120Var3.c();
                    long jB3 = g120Var3.b();
                    long localId2 = b40Var2.getLocalId();
                    long remoteId3 = b40Var2.getRemoteId();
                    Long lValueOf2 = Long.valueOf(remoteId3);
                    if (remoteId3 <= 0) {
                        lValueOf2 = null;
                    }
                    r30 r30Var2 = lValueOf2 != null ? new r30(lValueOf2.longValue()) : null;
                    String name3 = b40Var2.getName();
                    String str5 = name3 == null ? "" : name3;
                    ggz activity = b40Var2.getActivity();
                    if (activity == null || (name = activity.getName()) == null || StringsKt.T(name)) {
                        name = null;
                    }
                    wq10 user2 = b40Var2.getUser();
                    if (user2 != null) {
                        long remoteId4 = user2.getRemoteId();
                        ws10 ws10Var2 = s9Var.a.k;
                        ws10Var2.getClass();
                        zR = ws10Var2.r(remoteId4);
                    } else {
                        zR = false;
                    }
                    if (zR) {
                        String createdAt = b40Var2.getMetadata().getCreatedAt();
                        if (createdAt == null) {
                            strT = null;
                        } else {
                            try {
                                ZoneId zoneIdOf = ZoneId.getAvailableZoneIds().contains(b40Var2.getMetadata().getTimezone()) ? ZoneId.of(b40Var2.getMetadata().getTimezone()) : null;
                                ZonedDateTime zonedDateTime = ZonedDateTime.parse(createdAt);
                                ChronoZonedDateTime<LocalDate> chronoZonedDateTimeWithZoneSameInstant = (zonedDateTime == null || zoneIdOf == null) ? null : zonedDateTime.withZoneSameInstant(zoneIdOf);
                                if (chronoZonedDateTimeWithZoneSameInstant == null) {
                                    chronoZonedDateTimeWithZoneSameInstant = ZonedDateTime.parse(createdAt);
                                }
                                strT = DateTimeFormatter.ofPattern("MMM d, yyyy", Locale.getDefault()).format(chronoZonedDateTimeWithZoneSameInstant);
                            } catch (DateTimeParseException unused) {
                                strT = null;
                            }
                        }
                    } else {
                        strT = T(b40Var2);
                    }
                    String strB1 = CollectionsKt.b0(w52.v(new String[]{strT, name}), " · ", null, null, null, 62);
                    if (StringsKt.T(strB1)) {
                        strB1 = null;
                    }
                    a220Var = new a220(jA3, jC3, jB3, localId2, new eg(r30Var2, str5, strB1 != null ? new apy(strB1) : null, null, y(b40Var2), true, N(b40Var2, to6Var)), O(b40Var2), P(b40Var2));
                }
                arrayList3.add(a220Var);
                it2 = it;
            } else {
                arrayList2 = null;
            }
            k530.a();
            return arrayList2;
        }
        return arrayList3;
    }

    public void u(long j, boolean z, boolean z2, kbq kbqVar, rbo rboVar) {
        kbqVar.getClass();
        rboVar.getClass();
        ((ofy) this.e).a().l("PhotoUploadLogger", "Photo Uploaded", sjk.e(new Pair("photo_remote_id", Long.valueOf(j)), new Pair("photo_type", kbqVar.name()), new Pair("has_location", Boolean.valueOf(z)), new Pair("photo_permission_level", (szr.n((Context) this.b, (Build.VERSION.SDK_INT >= 33 ? (iwp) this.c : (hwp) this.d).b().getPermissionString()) == 0 ? o9q.Granted : o9q.Denied).name()), new Pair("origin", rboVar.name()), new Pair("is_from_sync", Boolean.valueOf(z2))), luv.b(pfj.a));
    }

    public boolean v() {
        return ((zs5) ((xs5) this.d)).i.q();
    }

    public boolean w(i73 i73Var) {
        vow vowVar = (vow) this.d;
        return (vowVar == null || i73Var == null || vowVar.a.get() != i73Var) ? false : true;
    }

    public boolean x() {
        boolean zIsNetworkSpanForwardingEnabled;
        boolean zIsTraceparentInjectionEnabled;
        Float f2 = (Float) this.e;
        if (f2 != null) {
            zIsNetworkSpanForwardingEnabled = ((xp30) this.c).C(f2.floatValue());
        } else {
            zIsNetworkSpanForwardingEnabled = ((EnabledFeatureConfig) this.d).isNetworkSpanForwardingEnabled();
        }
        if (!zIsNetworkSpanForwardingEnabled) {
            return false;
        }
        d9b d9bVar = (d9b) this.b;
        if (d9bVar.b) {
            zIsTraceparentInjectionEnabled = true;
        } else {
            Float f3 = (Float) d9bVar.f;
            zIsTraceparentInjectionEnabled = f3 == null ? ((EnabledFeatureConfig) d9bVar.d).isTraceparentInjectionEnabled() : ((xp30) d9bVar.c).C(f3.floatValue());
        }
        return zIsTraceparentInjectionEnabled;
    }

    public vei y(b40 b40Var) {
        Double elevationGain;
        Double distanceTotal;
        vei veiVarB = a.b();
        cck mapSummaryStats = b40Var.getMapSummaryStats();
        if (mapSummaryStats != null && (distanceTotal = mapSummaryStats.getDistanceTotal()) != null) {
            if (distanceTotal.doubleValue() <= 0.0d) {
                distanceTotal = null;
            }
            if (distanceTotal != null) {
                veiVarB.add(k(distanceTotal.doubleValue()));
            }
        }
        cck mapSummaryStats2 = b40Var.getMapSummaryStats();
        if (mapSummaryStats2 != null && (elevationGain = mapSummaryStats2.getElevationGain()) != null) {
            Double d = elevationGain.doubleValue() > 0.0d ? elevationGain : null;
            if (d != null) {
                double dDoubleValue = d.doubleValue();
                boolean zIsMetric = ((n030) this.e).k().isMetric();
                String strC = ec10.c((zIsMetric ? new n3l(dDoubleValue) : new lqc(n3l.h(dDoubleValue))).getValue());
                strC.getClass();
                apy apyVar = new apy(strC);
                veiVarB.add(zIsMetric ? dpy.e(R.string.distance_meters_label, apyVar) : dpy.e(R.string.distance_feet_label, apyVar));
            }
        }
        return a.a(veiVarB);
    }

    public void z(djl djlVar) {
        e6x e6xVar = (e6x) this.d;
        if (djlVar instanceof bjl) {
            bjl bjlVar = (bjl) djlVar;
            e6xVar.l(sjk.i((Map) e6xVar.getValue(), new Pair(bjlVar.a, bjlVar.b ? pjl.Granted : !bjlVar.c ? pjl.DeniedPermanently : pjl.Denied)));
            return;
        }
        if (!(djlVar instanceof cjl)) {
            k530.a();
            return;
        }
        cjl cjlVar = (cjl) djlVar;
        Map map = (Map) e6xVar.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((ajl) entry.getKey()).a == cjlVar.a.a ? pjl.RequestAgain : (pjl) entry.getValue());
        }
        e6xVar.m(null, linkedHashMap);
    }

    public zdk(d9b d9bVar, xp30 xp30Var, InstrumentedConfig instrumentedConfig, mys mysVar) {
        xp30Var.getClass();
        instrumentedConfig.getClass();
        this.b = d9bVar;
        this.c = xp30Var;
        this.d = instrumentedConfig.getEnabledFeatures();
        Float f2 = null;
        if (mysVar != null) {
            Float f3 = mysVar.q;
            if (f3 == null) {
                tym tymVar = mysVar.p;
                if (tymVar != null) {
                    f2 = tymVar.a;
                }
            } else {
                f2 = f3;
            }
        }
        this.e = f2;
    }

    public zdk(g1s g1sVar, ums umsVar, w7i w7iVar) {
        umsVar.getClass();
        this.b = oo3.U(new rwj(g1sVar, (byte) 23), w7iVar, new t4x(5000L, Long.MAX_VALUE), Integer.valueOf(((qms) g1sVar.b.getValue()).b.getTitleResId()));
        this.c = new zqi(new fms(umsVar, (byte) 0));
        this.d = new zqi(new fms(umsVar, (byte) 1));
        this.e = new zqi(new fms(umsVar, (byte) 2));
    }

    public zdk(xp30 xp30Var, InstrumentedConfig instrumentedConfig, mys mysVar) {
        instrumentedConfig.getClass();
        this.b = xp30Var;
        this.c = instrumentedConfig.getEnabledFeatures();
        this.d = mysVar != null ? mysVar.t : null;
        this.e = mysVar != null ? mysVar.j : null;
    }

    public zdk(yuf yufVar, ofy ofyVar, io6 io6Var) {
        ofyVar.getClass();
        io6Var.getClass();
        this.b = yufVar;
        this.c = ofyVar;
        this.d = io6Var;
        this.e = al6.L(u8h.d, new qhv((byte) 8));
    }

    public zdk(v1k v1kVar, k930 k930Var, ya30 ya30Var, q0b q0bVar) {
        v1kVar.getClass();
        ya30Var.getClass();
        this.b = v1kVar;
        this.c = k930Var;
        this.d = ya30Var;
        this.e = q0bVar;
    }

    public zdk(gb0 gb0Var, ur1 ur1Var, s9 s9Var, tfj tfjVar) {
        gb0Var.getClass();
        s9Var.getClass();
        tfjVar.getClass();
        this.c = gb0Var;
        this.d = ur1Var;
        this.b = s9Var;
        this.e = tfjVar;
    }

    public zdk(yza yzaVar, sda sdaVar, uma umaVar, cna cnaVar) {
        yzaVar.getClass();
        sdaVar.getClass();
        umaVar.getClass();
        cnaVar.getClass();
        this.b = yzaVar;
        this.c = sdaVar;
        this.d = umaVar;
        this.e = cnaVar;
    }

    public zdk(Context context, iwp iwpVar, hwp hwpVar, ofy ofyVar) {
        ofyVar.getClass();
        this.b = context;
        this.c = iwpVar;
        this.d = hwpVar;
        this.e = ofyVar;
    }

    public zdk(aja ajaVar, yza yzaVar, w5s w5sVar, tfj tfjVar) {
        ajaVar.getClass();
        yzaVar.getClass();
        w5sVar.getClass();
        tfjVar.getClass();
        this.b = ajaVar;
        this.c = yzaVar;
        this.d = w5sVar;
        this.e = tfjVar;
    }

    public zdk(vge vgeVar, skd skdVar, xs5 xs5Var, xxg xxgVar) {
        skdVar.getClass();
        xs5Var.getClass();
        this.b = vgeVar;
        this.c = skdVar;
        this.d = xs5Var;
        this.e = xxgVar;
    }

    public zdk(y9t y9tVar, UpsellTrigger upsellTrigger) {
        upsellTrigger.getClass();
        this.b = y9tVar;
        this.c = upsellTrigger;
        this.e = uq50.f();
    }

    public zdk(yif yifVar, kpe kpeVar, s0o s0oVar, zt9 zt9Var) {
        yifVar.getClass();
        kpeVar.getClass();
        s0oVar.getClass();
        this.b = yifVar;
        this.c = kpeVar;
        this.d = s0oVar;
        this.e = zt9Var;
    }

    public zdk(xlp xlpVar, xcj xcjVar, vi viVar) {
        this.b = xlpVar;
        this.c = xcjVar;
        this.d = viVar;
        this.e = new HashSet();
    }

    public zdk(ti00 ti00Var, eaj eajVar, io6 io6Var) {
        ti00Var.getClass();
        eajVar.getClass();
        io6Var.getClass();
        this.b = ti00Var;
        this.c = eajVar;
        this.d = io6Var;
        this.e = myh.b(new qyn(this, (byte) 0));
    }

    public zdk(g4y g4yVar) {
        g4yVar.getClass();
        this.b = g4yVar;
        this.c = jaa.b;
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
    }

    public zdk(c6j c6jVar, ha30 ha30Var, pyx pyxVar, io6 io6Var) {
        c6jVar.getClass();
        ha30Var.getClass();
        pyxVar.getClass();
        io6Var.getClass();
        this.b = c6jVar;
        this.c = ha30Var;
        this.d = pyxVar;
        this.e = io6Var;
    }

    public zdk(n030 n030Var, Context context) {
        this.b = context;
        this.c = myh.b(new p77(n030Var, (byte) 4));
        final byte b = 0;
        this.d = myh.b(new Function0(this) { // from class: bdv
            public final /* synthetic */ zdk c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i;
                int i2;
                byte b2 = b;
                zdk zdkVar = this.c;
                switch (b2) {
                    case 0:
                        Context context2 = (Context) zdkVar.b;
                        int i3 = cdv.a[((vok) ((v2y) zdkVar.c).getValue()).ordinal()];
                        if (i3 == 1) {
                            i = R.string.distance_miles_unit_only_ultra_short;
                        } else {
                            if (i3 != 2) {
                                k530.a();
                                return null;
                            }
                            i = R.string.distance_kilometers_unit_only_ultra_short;
                        }
                        return context2.getString(i);
                    default:
                        Context context3 = (Context) zdkVar.b;
                        int i4 = cdv.a[((vok) ((v2y) zdkVar.c).getValue()).ordinal()];
                        if (i4 == 1) {
                            i2 = R.string.elevation_feet_unit_only_ultra_short;
                        } else {
                            if (i4 != 2) {
                                k530.a();
                                return null;
                            }
                            i2 = R.string.elevation_meters_unit_only_ultra_short;
                        }
                        return context3.getString(i2);
                }
            }
        });
        final byte b2 = 1;
        this.e = myh.b(new Function0(this) { // from class: bdv
            public final /* synthetic */ zdk c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i;
                int i2;
                byte b3 = b2;
                zdk zdkVar = this.c;
                switch (b3) {
                    case 0:
                        Context context2 = (Context) zdkVar.b;
                        int i3 = cdv.a[((vok) ((v2y) zdkVar.c).getValue()).ordinal()];
                        if (i3 == 1) {
                            i = R.string.distance_miles_unit_only_ultra_short;
                        } else {
                            if (i3 != 2) {
                                k530.a();
                                return null;
                            }
                            i = R.string.distance_kilometers_unit_only_ultra_short;
                        }
                        return context2.getString(i);
                    default:
                        Context context3 = (Context) zdkVar.b;
                        int i4 = cdv.a[((vok) ((v2y) zdkVar.c).getValue()).ordinal()];
                        if (i4 == 1) {
                            i2 = R.string.elevation_feet_unit_only_ultra_short;
                        } else {
                            if (i4 != 2) {
                                k530.a();
                                return null;
                            }
                            i2 = R.string.elevation_meters_unit_only_ultra_short;
                        }
                        return context3.getString(i2);
                }
            }
        });
    }

    public zdk(ijc ijcVar, kdp kdpVar, ofy ofyVar, io6 io6Var) {
        kdpVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.b = ijcVar;
        this.c = kdpVar;
        this.d = ofyVar;
        this.e = io6Var;
    }

    public zdk(hx7 hx7Var, jiu jiuVar, juo juoVar, uwl uwlVar) {
        hx7Var.getClass();
        jiuVar.getClass();
        juoVar.getClass();
        uwlVar.getClass();
        this.b = hx7Var;
        this.c = jiuVar;
        this.d = juoVar;
        this.e = uwlVar;
    }

    public zdk(us5 us5Var, xp30 xp30Var, lng lngVar, kx50 kx50Var, kvf kvfVar) {
        this.b = xp30Var;
        this.c = lngVar;
        this.d = kx50Var;
        this.e = kvfVar;
    }

    public zdk(s9 s9Var, Resources resources, om9 om9Var, n030 n030Var) {
        s9Var.getClass();
        resources.getClass();
        this.b = s9Var;
        this.c = resources;
        this.d = om9Var;
        this.e = n030Var;
    }

    public zdk(egh eghVar) {
        this.d = "";
        this.e = "";
        this.b = eghVar;
        this.c = eghVar.getDescriptor().i();
    }

    public zdk(zae zaeVar, tuc tucVar, g8e g8eVar, doj dojVar) {
        this.b = zaeVar;
        this.c = tucVar;
        this.d = g8eVar;
        this.e = dojVar;
    }

    public zdk(CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        this.b = coroutineContext;
        this.d = new LinkedBlockingDeque(20);
        this.e = new csv(this, (byte) 0);
    }

    public zdk(byte b) {
        switch (b) {
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                this.b = new Object();
                this.c = new Handler(Looper.getMainLooper(), new tze(this, (byte) 1));
                break;
            default:
                this.b = new lop();
                this.c = new lop();
                this.d = new i5q((byte) 0);
                break;
        }
    }

    public zdk(d98 d98Var, j98 j98Var, gpp gppVar) {
        this.b = d98Var;
        this.c = j98Var;
        this.d = gppVar;
    }

    public zdk(cqs cqsVar, tab tabVar, ijc ijcVar, anc ancVar) {
        Object objU;
        if (cqsVar != null) {
            objU = sfg.u(cqsVar);
        } else {
            ofg ofgVar = sfg.c;
            objU = cqs.f;
        }
        this.b = objU;
        this.c = tabVar;
        this.d = ijcVar;
        this.e = ancVar;
    }

    public zdk(hbz hbzVar, boolean[] zArr) {
        this.b = hbzVar;
        this.c = zArr;
        int i = hbzVar.a;
        this.d = new boolean[i];
        this.e = new boolean[i];
    }
}
