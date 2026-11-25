package defpackage;

import com.userleap.EventListener;
import com.userleap.EventName;
import com.userleap.SprigEvent;
import io.ktor.sse.ServerSentEventKt;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Pair;
import kotlin.text.Charsets;
import kotlin.text.c;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class si30 {
    public static final si30 a = new si30();
    public static final ConcurrentHashMap b;
    public static final Set c;
    public static final dl30 d;
    public static final ConcurrentHashMap e;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        b = concurrentHashMap;
        c = concurrentHashMap.keySet();
        d = new dl30();
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        concurrentHashMap2.put(EventName.SDK_READY, Boolean.FALSE);
        e = concurrentHashMap2;
    }

    public static void b(String str, ezw ezwVar, int i) {
        String strM;
        ezwVar.getClass();
        EventName[] eventNameArr = {EventName.LOGGING_EVENT};
        if (i <= 0) {
            strM = "";
        } else {
            strM = i == 1 ? "↪︎ " : d6e.m(c.p((i - 1) * 3, ServerSentEventKt.SPACE), "↪︎ ");
        }
        JSONObject jSONObject = new JSONObject(sjk.e(new Pair("log.message", d6e.B("  Sprig: ", strM, str)), new Pair("log.level", ezwVar.getValue())));
        EventName eventName = eventNameArr[0];
        eventName.getClass();
        a.a(new SprigEvent(eventName, jSONObject));
    }

    public static /* synthetic */ void c(String str, ezw ezwVar, int i, int i2) {
        if ((i2 & 2) != 0) {
            ezwVar = ezw.INFO;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        b(str, ezwVar, i);
    }

    public static void d(si30 si30Var, String str, String str2, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        ezw ezwVar = ezw.INFO;
        boolean z = (i & 8) == 0;
        ezwVar.getClass();
        if (str == null) {
            str = "";
        }
        String str3 = z ? "====>" : "<----";
        c(u.j("[SDK]", str2 != null ? u.j("[", str2, "] ", str3) : ServerSentEventKt.SPACE.concat(str3), ServerSentEventKt.SPACE, str), ezwVar, 0, 4);
    }

    public static void e(int i, String str, String str2) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        ezw ezwVar = ezw.INFO;
        boolean z = (i & 8) != 0;
        ezwVar.getClass();
        if (str == null) {
            str = "";
        }
        String str3 = z ? "====>" : "<----";
        c(u.j("[WebSDK]", str2 != null ? u.j("[", str2, "] ", str3) : ServerSentEventKt.SPACE.concat(str3), ServerSentEventKt.SPACE, str), ezwVar, 0, 4);
    }

    public final void a(SprigEvent sprigEvent) {
        hk30 hk30Var;
        ConcurrentHashMap concurrentHashMap = e;
        Boolean bool = (Boolean) concurrentHashMap.get(sprigEvent.getName());
        if (bool != null) {
            if (bool.booleanValue()) {
                return;
            } else {
                concurrentHashMap.put(sprigEvent.getName(), Boolean.TRUE);
            }
        }
        dl30 dl30Var = d;
        String string = sprigEvent.toString();
        dl30Var.getClass();
        string.getClass();
        kz2 kz2Var = dl30.b;
        hk30 hk30Var2 = new hk30(string);
        synchronized (kz2Var) {
            try {
                byte[] bytes = hk30Var2.toString().getBytes(Charsets.UTF_8);
                bytes.getClass();
                int length = bytes.length;
                if (length <= 80000) {
                    while (!((ConcurrentLinkedQueue) kz2Var.d).isEmpty() && kz2Var.c + length > 80000) {
                        hk30 hk30Var3 = (hk30) ((ConcurrentLinkedQueue) kz2Var.d).poll();
                        if (hk30Var3 != null) {
                            int i = kz2Var.c;
                            byte[] bytes2 = hk30Var3.toString().getBytes(Charsets.UTF_8);
                            bytes2.getClass();
                            kz2Var.c = i - bytes2.length;
                        }
                    }
                    if (((ConcurrentLinkedQueue) kz2Var.d).size() >= 100 && (hk30Var = (hk30) ((ConcurrentLinkedQueue) kz2Var.d).poll()) != null) {
                        int i2 = kz2Var.c;
                        byte[] bytes3 = hk30Var.toString().getBytes(Charsets.UTF_8);
                        bytes3.getClass();
                        kz2Var.c = i2 - bytes3.length;
                    }
                    ((ConcurrentLinkedQueue) kz2Var.d).add(hk30Var2);
                    kz2Var.c += length;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!sprigEvent.getName().isLoggingEventType()) {
            d(this, String.valueOf(sprigEvent), String.valueOf(sprigEvent.getName()), 4);
        }
        Set set = (Set) b.get(sprigEvent.getName());
        if (set == null) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            try {
                ((EventListener) it.next()).onEvent(sprigEvent);
            } catch (Throwable th2) {
                c("Event listener crashed. " + th2, ezw.ERROR, 0, 4);
            }
        }
    }
}
