package defpackage;

import android.content.Context;
import com.braze.Braze;
import com.braze.models.outgoing.BrazeProperties;
import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xk3 implements wk3 {
    public final Context a;
    public final tfj b;
    public final List c;

    public xk3(Context context, j4d j4dVar, tfj tfjVar) {
        Iterable iterableF0;
        j4dVar.getClass();
        tfjVar.getClass();
        this.a = context;
        this.b = tfjVar;
        BrazeLogger.setLogLevel(Integer.MAX_VALUE);
        List listSplit$default = StringsKt__StringsKt.split$default(j4dVar.b("braze_event_blacklist_android"), new String[]{","}, false, 0, 6, null);
        if (!listSplit$default.isEmpty()) {
            ListIterator listIterator = listSplit$default.listIterator(listSplit$default.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iterableF0 = y9a.b;
                    break;
                } else if (((String) listIterator.previous()).length() != 0) {
                    iterableF0 = CollectionsKt.F0(listIterator.nextIndex() + 1, listSplit$default);
                    break;
                }
            }
        } else {
            iterableF0 = y9a.b;
            break;
        }
        Iterable iterable = iterableF0;
        ArrayList arrayList = new ArrayList(jz4.q(10, iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            String lowerCase = StringsKt.r0((String) it.next()).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList.add(lowerCase);
        }
        this.c = CollectionsKt.M0(arrayList);
    }

    public final void a(String str, Map map) {
        str.getClass();
        String lowerCase = StringsKt.r0(str).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (this.c.contains(lowerCase)) {
            return;
        }
        try {
            BrazeProperties brazeProperties = new BrazeProperties();
            for (Map.Entry entry : map.entrySet()) {
                brazeProperties.addProperty((String) entry.getKey(), entry.getValue().toString());
            }
            Braze.INSTANCE.getInstance(this.a).logCustomEvent(str, brazeProperties);
        } catch (Exception e) {
            tfj.k(this.b, "BrazeManager", "Error logging event to braze", e, null, null, 24);
        }
    }

    public final void b(long j) {
        tfj.b(this.b, "BrazeManager", d6e.i(j, "setUserRemoteId - "), null, 12);
        if (j != 0) {
            Braze.INSTANCE.getInstance(this.a).changeUser(String.valueOf(j));
        }
    }
}
