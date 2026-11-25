package defpackage;

import android.app.Application;
import com.userleap.EventPayload;
import com.userleap.Sprig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jzw {
    public final Application a;
    public final ki b;
    public final dzw c;
    public final tfj d;
    public final AtomicReference e;
    public WeakReference f;
    public final izw g;

    public jzw(Application application, ki kiVar, dzw dzwVar, tfj tfjVar) {
        kiVar.getClass();
        tfjVar.getClass();
        this.a = application;
        this.b = kiVar;
        this.c = dzwVar;
        this.d = tfjVar;
        this.e = new AtomicReference(null);
        this.g = new izw(this);
    }

    public final Unit a() {
        Sprig.INSTANCE.configure(this.a, this.c.a);
        ki kiVar = this.b;
        kiVar.getClass();
        LinkedHashSet linkedHashSet = kiVar.c;
        izw izwVar = this.g;
        linkedHashSet.add(izwVar);
        tfj.i(kiVar.b, "ActivityLifecycleRegistry", d6e.h(linkedHashSet.size(), "Adding listener: ", " registered to Activity lifecycle registry"), null, 12);
        WeakReference weakReference = kiVar.d;
        if (weakReference != null) {
            izwVar.a(weakReference);
        }
        tfj.i(this.d, "SprigPlatformDelegate", "Sprig initialized", null, 12);
        return Unit.a;
    }

    public final Unit b() {
        this.e.set(null);
        Sprig sprig = Sprig.INSTANCE;
        wra entries = ewx.getEntries();
        ArrayList arrayList = new ArrayList(jz4.q(10, entries));
        Iterator<E> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(((ewx) it.next()).getAttributeString());
        }
        sprig.removeVisitorAttributes(arrayList);
        Sprig.INSTANCE.logout();
        return Unit.a;
    }

    public final Unit c(fwx fwxVar) {
        Long l;
        AtomicReference atomicReference = this.e;
        if ((atomicReference.get() == null || ((l = (Long) atomicReference.get()) != null && l.longValue() == 0)) && fwxVar.b == 0) {
            tfj.i(this.d, "SprigPlatformDelegate", "Sprig::setUserEngagementInfo: user ID already zero, not overwriting", null, 12);
            return Unit.a;
        }
        long j = fwxVar.b;
        atomicReference.set(new Long(j));
        Sprig sprig = Sprig.INSTANCE;
        sprig.setUserIdentifier(String.valueOf(j));
        sprig.setEmailAddress(fwxVar.a);
        bqj bqjVar = new bqj();
        for (ewx ewxVar : ewx.getEntries()) {
            switch (mzw.a[ewxVar.ordinal()]) {
                case 1:
                    egj.W(bqjVar, ewxVar, Long.valueOf(j));
                    break;
                case 2:
                    egj.W(bqjVar, ewxVar, Boolean.valueOf(fwxVar.f));
                    break;
                case 3:
                    egj.W(bqjVar, ewxVar, Boolean.valueOf(fwxVar.d));
                    break;
                case 4:
                    egj.W(bqjVar, ewxVar, fwxVar.e);
                    break;
                case 5:
                    egj.W(bqjVar, ewxVar, Boolean.valueOf(fwxVar.c));
                    break;
                case 6:
                    egj.W(bqjVar, ewxVar, fwxVar.g);
                    break;
                case 7:
                    egj.W(bqjVar, ewxVar, fwxVar.h);
                    break;
                case 8:
                    egj.W(bqjVar, ewxVar, fwxVar.i);
                    break;
                case 9:
                    egj.W(bqjVar, ewxVar, Integer.valueOf(fwxVar.j));
                    break;
                case 10:
                    egj.W(bqjVar, ewxVar, Integer.valueOf(fwxVar.k));
                    break;
                case 11:
                    egj.W(bqjVar, ewxVar, Integer.valueOf(fwxVar.l));
                    break;
                case 12:
                    egj.W(bqjVar, ewxVar, fwxVar.n);
                    break;
                case 13:
                    egj.W(bqjVar, ewxVar, fwxVar.o);
                    break;
                case 14:
                    egj.W(bqjVar, ewxVar, Integer.valueOf(fwxVar.p));
                    break;
                case 15:
                    egj.W(bqjVar, ewxVar, Integer.valueOf(fwxVar.q));
                    break;
                case 16:
                    egj.W(bqjVar, ewxVar, Integer.valueOf(fwxVar.r));
                    break;
                case 17:
                    egj.W(bqjVar, ewxVar, Integer.valueOf(fwxVar.m));
                    break;
                case 18:
                    String attributeString = ewxVar.getAttributeString();
                    Locale locale = Locale.getDefault();
                    locale.getClass();
                    String languageTag = locale.toLanguageTag();
                    languageTag.getClass();
                    bqjVar.put(attributeString, languageTag);
                    break;
                case 19:
                    bqjVar.put(ewxVar.getAttributeString(), fwxVar.s);
                    break;
                case 20:
                    egj.W(bqjVar, ewxVar, fwxVar.t);
                    break;
                default:
                    k530.a();
                    return null;
            }
        }
        sprig.setVisitorAttributes(bqjVar.b());
        return Unit.a;
    }

    public final Unit d(String str, Map map) {
        mdw mdwVar = new mdw((Object) this, (Object) str, (byte) 3);
        Long l = (Long) this.e.get();
        Sprig.INSTANCE.track(new EventPayload(str, l != null ? String.valueOf(l.longValue()) : null, null, map, null, null, mdwVar, 52, null));
        return Unit.a;
    }
}
