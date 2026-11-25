package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class obr implements mbr {
    public final xxg b;
    public final z8i c;
    public final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    public isv e;

    public obr(xxg xxgVar, z8i z8iVar) {
        this.b = xxgVar;
        this.c = z8iVar;
    }

    public final void a(mbr mbrVar) {
        mbrVar.getClass();
        if (mbrVar instanceof isv) {
            this.e = (isv) mbrVar;
        } else {
            this.d.addIfAbsent(mbrVar);
        }
    }

    @Override // defpackage.mbr
    public final void b() {
        xxg xxgVar = this.b;
        try {
            isv isvVar = this.e;
            if (isvVar != null) {
                ((qsv) isvVar).b();
            }
        } catch (Exception e) {
            ((zxg) xxgVar).c(nwg.d, e);
        }
        Iterator it = CollectionsKt.M0(this.d).iterator();
        while (it.hasNext()) {
            try {
                ((mbr) it.next()).b();
            } catch (Exception e2) {
                ((zxg) xxgVar).c(nwg.d, e2);
            }
        }
    }

    @Override // defpackage.mbr
    public final void c() {
        Iterator it = CollectionsKt.M0(this.d).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            xxg xxgVar = this.b;
            if (!zHasNext) {
                try {
                    break;
                } catch (Exception e) {
                    ((zxg) xxgVar).c(nwg.d, e);
                    return;
                }
            }
            try {
                ((mbr) it.next()).c();
            } catch (Exception e2) {
                ((zxg) xxgVar).c(nwg.d, e2);
            }
        }
        isv isvVar = this.e;
        if (isvVar != null) {
            ((qsv) isvVar).c();
        }
    }
}
