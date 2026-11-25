package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class l830 {
    public static final String j = tgj.f("WorkContinuationImpl");
    public final y830 a;
    public final String b;
    public final v1b c;
    public final List d;
    public final ArrayList e;
    public final ArrayList f = new ArrayList();
    public final List g;
    public boolean h;
    public k930 i;

    public l830(y830 y830Var, String str, v1b v1bVar, List list, List list2) {
        this.a = y830Var;
        this.b = str;
        this.c = v1bVar;
        this.d = list;
        this.g = list2;
        this.e = new ArrayList(list.size());
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f.addAll(((l830) it.next()).f);
            }
        }
        for (int i = 0; i < list.size(); i++) {
            if (v1bVar == v1b.REPLACE && ((o8o) list.get(i)).b.u != Long.MAX_VALUE) {
                k530.l("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
                throw null;
            }
            String string = ((o8o) list.get(i)).a.toString();
            string.getClass();
            this.e.add(string);
            this.f.add(string);
        }
    }

    public static boolean b(l830 l830Var, HashSet hashSet) {
        hashSet.addAll(l830Var.e);
        HashSet hashSetC = c(l830Var);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (hashSetC.contains((String) it.next())) {
                return true;
            }
        }
        List list = l830Var.g;
        if (list != null && !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (b((l830) it2.next(), hashSet)) {
                    return true;
                }
            }
        }
        hashSet.removeAll(l830Var.e);
        return false;
    }

    public static HashSet c(l830 l830Var) {
        HashSet hashSet = new HashSet();
        List list = l830Var.g;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((l830) it.next()).e);
            }
        }
        return hashSet;
    }

    public final k930 a() {
        if (this.h) {
            tgj.d().g(j, "Already enqueued work ids (" + TextUtils.join(", ", this.e) + ")");
        } else {
            poa poaVar = new poa(this);
            this.a.d.a(poaVar);
            this.i = poaVar.c;
        }
        return this.i;
    }
}
