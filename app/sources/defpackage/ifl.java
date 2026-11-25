package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ifl implements q5c {
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public final AtomicBoolean f = new AtomicBoolean(false);

    public ifl(ArrayList arrayList) {
        this.e = arrayList;
        this.b = new ArrayList(arrayList.size());
        this.d = new ArrayList(arrayList.size());
        this.c = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            dvw dvwVar = (dvw) it.next();
            if (dvwVar.l()) {
                this.b.add(dvwVar);
            }
            if (dvwVar instanceof q5c) {
                q5c q5cVar = (q5c) dvwVar;
                if (q5cVar.O()) {
                    this.c.add(q5cVar);
                }
            }
            if (dvwVar.x()) {
                this.d.add(dvwVar);
            }
        }
    }

    public static ifl a(ArrayList arrayList) {
        return new ifl(new ArrayList(arrayList));
    }

    @Override // defpackage.q5c
    public final void M(l1v l1vVar) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((q5c) it.next()).M(l1vVar);
        }
    }

    @Override // defpackage.q5c
    public final boolean O() {
        return !this.c.isEmpty();
    }

    @Override // defpackage.dvw
    public final void V0(ri6 ri6Var, l1v l1vVar) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((dvw) it.next()).V0(ri6Var, l1vVar);
        }
    }

    @Override // defpackage.dvw
    public final se5 forceFlush() {
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((dvw) it.next()).forceFlush());
        }
        return se5.c(arrayList2);
    }

    @Override // defpackage.dvw
    public final void g0(l1v l1vVar) {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((dvw) it.next()).g0(l1vVar);
        }
    }

    @Override // defpackage.dvw
    public final boolean l() {
        return !this.b.isEmpty();
    }

    @Override // defpackage.dvw
    public final se5 shutdown() {
        if (this.f.getAndSet(true)) {
            return se5.e;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((dvw) it.next()).shutdown());
        }
        return se5.c(arrayList2);
    }

    public final String toString() {
        return "MultiSpanProcessor{spanProcessorsStart=" + this.b + ", spanProcessorsEnding=" + this.c + ", spanProcessorsEnd=" + this.d + ", spanProcessorsAll=" + this.e + CoreConstants.CURLY_RIGHT;
    }

    @Override // defpackage.dvw
    public final boolean x() {
        return !this.d.isEmpty();
    }
}
